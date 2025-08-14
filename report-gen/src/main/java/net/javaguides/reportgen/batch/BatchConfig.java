package net.javaguides.reportgen.batch;

import org.springframework.batch.core.*;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.*;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.context.annotation.*;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.transaction.PlatformTransactionManager;
//import org.springframework.transaction.support.ResourcelessTransactionManager;

import javax.sql.DataSource;
import java.util.*;

@Configuration
@EnableBatchProcessing
public class BatchConfig {

    @Bean
    public JdbcCursorItemReader<Account> databaseReader(DataSource dataSource) {
        JdbcCursorItemReader<Account> reader = new JdbcCursorItemReader<>();
        reader.setName("accountItemReader");
        reader.setDataSource(dataSource);
        reader.setSql("SELECT id, accountId, accountName, age, balance FROM account WHERE balance > 1000 ORDER BY accountName DESC");
        reader.setRowMapper(new BeanPropertyRowMapper<>(Account.class));
        return reader;
    }

    @Bean
    public ItemProcessor<Object, Object> simpleProcessor() {
        return item -> item; // Pass-through processor
    }

    @Bean
    public ItemWriter<Object> fileWriter() {
        return items -> {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter the desired output file name (e.g., output with no extension):");
            String baseFileName = scanner.nextLine();

            ReportFileWriter.writeToAllFormats((List<Account>) items, baseFileName);
        };
    }

    @Bean
    public Step step1(JobRepository jobRepository,
                      PlatformTransactionManager transactionManager,
                      ItemReader<Account> reader,
                      ItemProcessor<Object, Object> processor,
                      ItemWriter<Object> writer) {
        return new StepBuilder("step1", jobRepository)
                .<Account, Object>chunk(1000, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public Job job(JobRepository jobRepository, Step step1) {
        return new JobBuilder("reportGenJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .start(step1)
                .build();
    }

//    @Bean
//    public PlatformTransactionManager transactionManager() {
//        return new ResourcelessTransactionManager();
//    }
}

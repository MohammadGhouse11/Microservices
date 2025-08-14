package net.javaguides.reportgen.batch;

import net.javaguides.reportgen.batch.BatchConfig;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JobTriggerController {

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job job;

    @GetMapping("/trigger-batch-job")
    public String triggerBatchJob() {
        try {
            jobLauncher.run(job, new org.springframework.batch.core.JobParameters());
            return "Batch job triggered successfully.";
        } catch (Exception e) {
            return "Batch job failed: " + e.getMessage();
        }
    }
}

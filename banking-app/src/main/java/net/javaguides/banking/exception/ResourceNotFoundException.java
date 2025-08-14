package net.javaguides.banking.exception;

public class ResourceNotFoundException  extends RuntimeException{
    private String resourceName;
    private String fieldName;
    private Long fieldValue;

    public ResourceNotFoundException(String resourceName,String fieldName, Long fieldValue){
        super(String.format("%s with %s Not Found: '%s'",resourceName,fieldName,fieldValue));
        this.resourceName=resourceName;
        this.fieldName=fieldName;
        this.fieldValue=fieldValue;
    }


}

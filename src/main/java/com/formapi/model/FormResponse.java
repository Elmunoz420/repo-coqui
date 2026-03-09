package com.formapi.model;

/**
 * FormResponse Model
 * 
 * This class represents the response sent back to the frontend
 * after processing the form submission.
 * 
 * It contains:
 * - success: indicates if the operation was successful
 * - message: a user-friendly message
 * - processedData: a summary of the processed information
 * 
 * This is a POJO used to serialize the response into JSON.
 * 
 * @author University Student
 * @version 1.0
 */
public class FormResponse {

    // Indicates whether the form submission was successful
    private boolean success;
    
    // User-friendly message describing the result
    private String message;
    
    // Summary of the processed data
    private String processedData;

    /**
     * Default constructor
     */
    public FormResponse() {
    }

    /**
     * Constructor with all fields
     * 
     * @param success whether the operation succeeded
     * @param message descriptive message
     * @param processedData summary of processed information
     */
    public FormResponse(boolean success, String message, String processedData) {
        this.success = success;
        this.message = message;
        this.processedData = processedData;
    }

    // Getters and Setters

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getProcessedData() {
        return processedData;
    }

    public void setProcessedData(String processedData) {
        this.processedData = processedData;
    }

    @Override
    public String toString() {
        return "FormResponse{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", processedData='" + processedData + '\'' +
                '}';
    }
}

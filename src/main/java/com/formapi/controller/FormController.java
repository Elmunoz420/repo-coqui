package com.formapi.controller;

import com.formapi.model.FormRequest;
import com.formapi.model.FormResponse;
import com.formapi.services.FormService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * FormController - REST API Controller
 * 
 * This controller handles HTTP requests related to form submissions.
 * It acts as the entry point for the API and delegates business logic
 * to the FormService.
 * 
 * The @RestController annotation combines @Controller and @ResponseBody,
 * making all methods return data directly as JSON instead of view names.
 * 
 * The @RequestMapping sets the base path for all endpoints in this controller.
 * 
 * This class follows the Single Responsibility Principle by only handling
 * HTTP request/response logic, while business logic resides in the service layer.
 * 
 * @author University Student
 * @version 1.0
 */
@RestController
@RequestMapping("/api/form")
public class FormController {

    // Service dependency injected via constructor
    private final FormService formService;

    /**
     * Constructor-based dependency injection.
     * 
     * Spring automatically injects the FormService when creating this controller.
     * Constructor injection is the recommended approach for mandatory dependencies.
     * 
     * @param formService the service that handles business logic
     */
    public FormController(FormService formService) {
        this.formService = formService;
    }

    /**
     * POST endpoint to submit form data
     * 
     * Endpoint: POST /api/form/submit
     * 
     * This method receives form data as JSON, validates it, processes it,
     * and returns an appropriate response.
     * 
     * @param request FormRequest object with form data from the frontend
     * @return ResponseEntity containing FormResponse and appropriate HTTP status
     * 
     * HTTP Status Codes:
     * - 200 OK: Form processed successfully
     * - 400 BAD REQUEST: Validation failed
     */
    @PostMapping("/submit")
    public ResponseEntity<FormResponse> submitForm(@RequestBody FormRequest request) {
        
        // Log the received request (useful for debugging)
        System.out.println("Received form submission: " + request);

        // Step 1: Validate the form request using the service
        boolean isValid = formService.validateFormRequest(request);

        // Step 2: If validation fails, return error response with 400 status
        if (!isValid) {
            FormResponse errorResponse = formService.createValidationErrorResponse();
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(errorResponse);
        }

        // Step 3: If validation succeeds, process the form data
        FormResponse successResponse = formService.processFormData(request);

        // Step 4: Return success response with 200 status
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(successResponse);
    }

    /**
     * GET endpoint to check if the API is running
     * 
     * Endpoint: GET /api/form/health
     * 
     * This is a simple health check endpoint to verify the API is operational.
     * 
     * @return String message confirming the API is running
     */
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Form API is running successfully on port 8080!");
    }
}

package com.formapi.services;

import com.formapi.model.FormRequest;
import com.formapi.model.FormResponse;
import org.springframework.stereotype.Service;

/**
 * FormService - Business Logic Layer
 * 
 * This service class contains all the business logic for processing form data.
 * It validates the form request and generates appropriate responses.
 * 
 * The @Service annotation marks this class as a Spring service component,
 * making it available for dependency injection.
 * 
 * Following best practices, business logic is separated from the controller.
 * 
 * @author University Student
 * @version 1.0
 */
@Service
public class FormService {

    /**
     * Validates that all required fields in the form request are present
     * and not empty.
     * 
     * This method checks each field to ensure it is not null and not blank.
     * 
     * @param request the form request to validate
     * @return true if all fields are valid, false otherwise
     */
    public boolean validateFormRequest(FormRequest request) {
        // Check if request object is null
        if (request == null) {
            return false;
        }

        // Validate nombre (name) - must not be null or empty
        if (request.getNombre() == null || request.getNombre().trim().isEmpty()) {
            return false;
        }

        // Validate email - must not be null or empty
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            return false;
        }

        // Validate telefono (phone) - must not be null or empty
        if (request.getTelefono() == null || request.getTelefono().trim().isEmpty()) {
            return false;
        }

        // Validate asunto (subject) - must not be null or empty
        if (request.getAsunto() == null || request.getAsunto().trim().isEmpty()) {
            return false;
        }

        // Validate mensaje (message) - must not be null or empty
        if (request.getMensaje() == null || request.getMensaje().trim().isEmpty()) {
            return false;
        }

        // All validations passed
        return true;
    }

    /**
     * Processes the form request and generates a response.
     * 
     * This method creates a personalized response message and a summary
     * of the processed data.
     * 
     * @param request the validated form request
     * @return FormResponse containing success status, message, and processed data
     */
    public FormResponse processFormData(FormRequest request) {
        // Create a personalized message for the user
        String message = String.format(
            "¡Gracias %s! Hemos recibido tu mensaje correctamente.",
            request.getNombre()
        );

        // Generate a summary of the processed data
        String processedData = String.format(
            "Hola %s, hemos recibido tu mensaje sobre '%s' y te contactaremos " +
            "pronto al correo %s o al teléfono %s. Tu mensaje fue: '%s'",
            request.getNombre(),
            request.getAsunto(),
            request.getEmail(),
            request.getTelefono(),
            request.getMensaje()
        );

        // Create and return the response
        return new FormResponse(true, message, processedData);
    }

    /**
     * Creates an error response when validation fails.
     * 
     * @return FormResponse indicating validation failure
     */
    public FormResponse createValidationErrorResponse() {
        return new FormResponse(
            false,
            "Error: Todos los campos son obligatorios. Por favor, completa el formulario.",
            "Validation failed: One or more required fields are missing or empty."
        );
    }
}

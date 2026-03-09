package com.formapi.model;

/**
 * FormRequest Model
 * 
 * This class represents the form data sent from the frontend.
 * It contains all the fields that the user fills in the form.
 * 
 * This is a POJO (Plain Old Java Object) used to deserialize
 * the incoming JSON request body.
 * 
 * @author University Student
 * @version 1.0
 */
public class FormRequest {

    // User's full name
    private String nombre;
    
    // User's email address
    private String email;
    
    // User's phone number
    private String telefono;
    
    // Subject or topic of the message
    private String asunto;
    
    // Detailed message content
    private String mensaje;

    /**
     * Default constructor required for JSON deserialization
     */
    public FormRequest() {
    }

    /**
     * Constructor with all fields
     * 
     * @param nombre user's name
     * @param email user's email
     * @param telefono user's phone
     * @param asunto message subject
     * @param mensaje message content
     */
    public FormRequest(String nombre, String email, String telefono, String asunto, String mensaje) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.asunto = asunto;
        this.mensaje = mensaje;
    }

    // Getters and Setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "FormRequest{" +
                "nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", asunto='" + asunto + '\'' +
                ", mensaje='" + mensaje + '\'' +
                '}';
    }
}

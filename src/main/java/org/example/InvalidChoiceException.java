package org.example.exceptions;

/**
 * Excepción lanzada cuando el usuario ingresa una opción inválida
 */
public class InvalidChoiceException extends Exception {
    private String invalidInput;
    private String validOptions;

    public InvalidChoiceException(String message) {
        super(message);
    }

    public InvalidChoiceException(String invalidInput, String validOptions) {
        super(String.format("Opción inválida: '%s'. Las opciones válidas son: %s",
                invalidInput, validOptions));
        this.invalidInput = invalidInput;
        this.validOptions = validOptions;
    }

    public String getInvalidInput() {
        return invalidInput;
    }

    public String getValidOptions() {
        return validOptions;
    }
}

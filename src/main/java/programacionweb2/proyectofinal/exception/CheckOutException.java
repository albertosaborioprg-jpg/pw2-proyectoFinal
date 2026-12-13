package programacionweb2.proyectofinal.exception;

/**
 * Excepción lanzada cuando ocurre un error durante el proceso de checkout.
 */
public class CheckOutException extends RuntimeException{

    /**
     * Crea una nueva excepción con el mensaje de error especificado.
     *
     * @param message mensaje descriptivo del error.
     */
    public CheckOutException(String message) {
        super(message);
    }
}

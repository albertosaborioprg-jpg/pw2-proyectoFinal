package programacionweb2.proyectofinal.exception;

//RuntimeException: significa crear un tipo de excepcion propia en lugar de las que trae Java por default
// Esto sirve porque asi se diferencia un error en el checkout de otro
public class CheckOutException extends RuntimeException{
    public CheckOutException(String message) {
        super(message);
    }
}

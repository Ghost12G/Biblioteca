package pe.edu.idat.gestion.app.ms.biblioteca.exception;

public class ResourceConflictException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    public ResourceConflictException(String mensaje) {
        super(mensaje);
    }
    
    public ResourceConflictException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

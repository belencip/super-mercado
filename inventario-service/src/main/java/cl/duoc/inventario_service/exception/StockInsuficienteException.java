package cl.duoc.inventario_service.exception;

public class StockInsuficienteException extends RuntimeException{

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

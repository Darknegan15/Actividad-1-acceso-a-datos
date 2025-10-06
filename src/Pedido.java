import java.io.Serializable;

public class Pedido implements Serializable {
    private int id;
    private int clienteId;
    private String producto;
    private double cantidad;
    private static final Long serialVersionUID = 123L;


    public Pedido(int id, int clienteId, String producto, double cantidad) {
        this.id = id;
        this.clienteId = clienteId;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }



    @java.lang.Override
    public java.lang.String toString() {
        return String.format("%d,%d,%s,%f",id, clienteId, producto, cantidad);
    }
}
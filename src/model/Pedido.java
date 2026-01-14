package model;

public class Pedido {
    private int idpedido;
    private String direccionentrega;
    private String tipopedido;

    /**
     * Constructor de la clase base, se le agregan excepciones
     * @param idpedido
     * @param direccionentrega
     * @param tipopedido
     */

    public Pedido(int idpedido, String direccionentrega, String tipopedido) {
        this.idpedido = idpedido;
        this.direccionentrega = direccionentrega;
        this.tipopedido = tipopedido;
    }


    public int getIdpedido() {
        return idpedido;
    }
    public String getDireccionentrega() {
        return direccionentrega;
    }
    public String getTipopedido() {
        return tipopedido;
    }

    public void asignarRepartidor(){
        System.out.println("Asignando repartidor....");
    }

    public void asignarRepartidor(String nombreRepartidor){
        System.out.println("Asignando repartidor....");
        System.out.println("REPARTIDOR ASIGNADO!");
        System.out.println("Nombre del repartidor: " + nombreRepartidor);
    }

    @Override
    public String toString() {
        return "ID Pedido: " + idpedido + "\nTipo de Pedido: " + tipopedido + "\nDireccion de entrega: " + direccionentrega;
    }
}

package model;

public class PedidoExpress extends Pedido{
    private double distanciarepartidor;

    /**
     * Constructor de la subclase PedidoExpress, al igual que la clase base se le agregan excepciones
     * @param idpedido
     * @param direccionentrega
     * @param tipopedido
     * @param distanciarepartidor
     */

    public PedidoExpress(int idpedido, String direccionentrega, String tipopedido, double distanciarepartidor) {
        super(idpedido, direccionentrega, tipopedido);
        this.distanciarepartidor = distanciarepartidor;
    }

    @Override
    public void asignarRepartidor() {
        super.asignarRepartidor();
        System.out.println("localizando repartidor...");
        if (distanciarepartidor <10){
            System.out.println(super.toString());
            System.out.println("Estado: El repartidor se encuentra dirijiendose al destino por los productos. Se le notificara cuando vaya a su direccion");
            System.out.println();
        }
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        super.asignarRepartidor(nombreRepartidor);
        if (distanciarepartidor <10){
            System.out.println(super.toString());
            System.out.println("Estado: El repartidor " + nombreRepartidor + " se encuentra dirijiendose al destino por los productos. Se le notificara cuando vaya a su direccion");
            System.out.println();
        }
    }
}

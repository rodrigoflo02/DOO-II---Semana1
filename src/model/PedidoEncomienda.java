package model;

public class PedidoEncomienda extends Pedido {
    private double capacidadpeso;

    /**
     * Constructor de la subclase PedidoEncomienda, al igual que la clase base se le agregan excepciones
     * @param idpedido
     * @param direccionentrega
     * @param tipopedido
     * @param peso
     */

    public PedidoEncomienda(int idpedido, String direccionentrega, String tipopedido, double capacidadpeso) {
        super(idpedido, direccionentrega, tipopedido);
        this.capacidadpeso = capacidadpeso;
    }

    public double getCapacidadpeso() {
        return capacidadpeso;
    }

    @Override
    public void asignarRepartidor() {
        super.asignarRepartidor();
        System.out.println("Verificando peso...");
        if (capacidadpeso <= 20){ //Valida el peso de la encomienda
            System.out.println("REPARTIDOR ENCONTRADO Y ASIGNADO!");
            System.out.println(super.toString());
            System.out.println("Peso de la encomienda: " + capacidadpeso);
            System.out.println();
        } else{
            System.out.println("Capacidad de peso excede al limite (20 KG)");
            System.out.println();
        }
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        super.asignarRepartidor(nombreRepartidor);
        System.out.println("Verificando peso...");
        if (capacidadpeso <= 20){ //Valida el peso de la encomienda
            System.out.println(super.toString());
            System.out.println("Peso de la encomienda: " + capacidadpeso);
            System.out.println("El repartidor " + nombreRepartidor + " Va en camino al retiro de la encomienda");
            System.out.println();
        } else{
            System.out.println("Capacidad de peso excede al limite (20 KG)");
            System.out.println();
        }
    }
}

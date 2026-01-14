package model;

public class PedidoComida extends Pedido{
    private String nombrerestaurante;
    private Boolean verificarmochila;

    /**
     * Constructor de la subclase PedidoComida, Al igual que la clase base se le agregan excepciones
     * @param idpedido
     * @param direccionentrega
     * @param tipopedido
     * @param nombrerestaurante
     * @param verificarmochila
     */

    public PedidoComida(int idpedido, String direccionentrega, String tipopedido, String nombrerestaurante, Boolean verificarmochila) {
        super(idpedido, direccionentrega, tipopedido);
        this.nombrerestaurante = nombrerestaurante;
        this.verificarmochila = verificarmochila;
    }
    public String getNombrerestaurante() {
        return nombrerestaurante;
    }
    public Boolean isVerificarmochila() {
        return verificarmochila;
    }

    @Override
    public void asignarRepartidor() {
        super.asignarRepartidor();
        if (verificarmochila == true){
            System.out.println(super.toString());
            System.out.println("REPARTIDOR ENCONTRADO y ASIGNADO!");
            System.out.println("Nombre del restaurante: " + nombrerestaurante);
            System.out.println();
        }
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        super.asignarRepartidor(nombreRepartidor);
        if (verificarmochila == true){
            System.out.println(super.toString());
            System.out.println("Nombre del restaurante: " + nombrerestaurante );
            System.out.println();
        } else {
            System.out.println("Repartidor no posee mochila termica, buscando repartidor...");
            System.out.println();
        }
    }
}

package resol.RossoA.ejercicio1;

public class Compra {
    private Prenda prenda;
    private MetodoPago metodoPago;
    private boolean cupon;

    public Compra(Prenda prenda, MetodoPago metodoPago, boolean cupon) {
        this.prenda = prenda;
        this.metodoPago = metodoPago;
        this.cupon = cupon;
    }

    public void mostrarDetalle() {
        double precioBase = prenda.getPrecioBase();
        double precioFinal = metodoPago.calcularPrecioFinal(precioBase, cupon);

        System.out.println("\n===== DETALLE DE COMPRA =====");
        System.out.println("Prenda elegida: " + prenda.getTipo());
        System.out.println("Talle: " + prenda.getTalle());
        System.out.println("Precio base: $" + precioBase);
        System.out.println("Metodo de pago: " + metodoPago.getDescripcion());

        if (metodoPago instanceof PagoContado) {
            System.out.println("Descuento por pago contado: 15%");
        }

        if (metodoPago instanceof PagoCuotas) {
            PagoCuotas pago = (PagoCuotas) metodoPago;
            System.out.println("Cantidad de cuotas: " + pago.getCuotas());
            System.out.println("Recargo aplicado: " + (pago.obtenerRecargo() * 100) + "%");
        }

        if (cupon) {
            System.out.println("Descuento por cupon: 10%");
        } else {
            System.out.println("No se aplico cupon.");
        }

        System.out.println("Precio final: $" + precioFinal);
    }
}
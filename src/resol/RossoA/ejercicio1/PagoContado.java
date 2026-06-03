package resol.RossoA.ejercicio1;

public class PagoContado implements MetodoPago {

    @Override
    public double calcularPrecioFinal(double precioBase, boolean cupon) {
        double precio = precioBase;

        precio -= precio * 0.15;

        if (cupon) {
            precio -= precio * 0.10;
        }

        return precio;
    }

    @Override
    public String getDescripcion() {
        return "Pago al contado";
    }
}
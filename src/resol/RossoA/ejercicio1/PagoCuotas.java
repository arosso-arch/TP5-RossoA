package resol.RossoA.ejercicio1;

public class PagoCuotas implements MetodoPago {
    private int cuotas;

    public PagoCuotas(int cuotas) {
        this.cuotas = cuotas;
    }

    public int getCuotas() {
        return cuotas;
    }

    public double obtenerRecargo() {
        if (cuotas > 12) {
            return 0.12;
        } else if (cuotas > 6) {
            return 0.08;
        } else if (cuotas > 3) {
            return 0.05;
        } else {
            return 0;
        }
    }

    @Override
    public double calcularPrecioFinal(double precioBase, boolean cupon) {
        double precio = precioBase;

        if (cupon) {
            precio -= precio * 0.10;
        }

        precio += precio * obtenerRecargo();

        return precio;
    }

    @Override
    public String getDescripcion() {
        return "Pago en cuotas";
    }
}
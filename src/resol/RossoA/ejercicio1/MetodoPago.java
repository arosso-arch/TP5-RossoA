package resol.RossoA.ejercicio1;

public interface MetodoPago {
    double calcularPrecioFinal(double precioBase, boolean cupon);
    String getDescripcion();
}
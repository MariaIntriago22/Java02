public class Paquete {
    final String destino;
    final int dias;
    final double precio; // por persona, en USD

    public Paquete(String destino, int dias, double precio) {
        this.destino = destino;
        this.dias = dias;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return String.format("%s - %d días - $%.2f", destino, dias, precio);
    }
}

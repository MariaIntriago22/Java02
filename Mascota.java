// Clase base: atributos y métodos comunes a todas las mascotas
public class Mascota {
    private String nombre;
    private int edad;
    private double precio;

    public Mascota(String nombre, int edad, double precio) {
        this.nombre = nombre;
        this.edad = edad;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " año(s)");
        System.out.printf("Precio: $%.2f%n", precio);
    }

    public void comer() {
        System.out.println(nombre + " está comiendo.");
    }

    public void hacerSonido() {
        System.out.println(nombre + " hace un sonido.");
    }

    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            precio -= precio * porcentaje / 100;
        }
    }
}

// Clase derivada
public class Gato extends Mascota {
    private String color;

    public Gato(String nombre, int edad, double precio, String color) {
        super(nombre, edad, precio);
        this.color = color;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Color: " + color);
    }

    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Miau!");
    }

    public void ronronear() {
        System.out.println(getNombre() + " está ronroneando.");
    }
}

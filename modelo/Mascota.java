package tienda.modelo;

import java.math.BigDecimal;

public class Mascota extends Articulo {
    public Mascota(int id, String nombre, String detalle, BigDecimal precio, int stock) {
        super(id, nombre, detalle, precio, stock);
    }

    @Override
    public String getTipo() { return "MASCOTA"; }
}

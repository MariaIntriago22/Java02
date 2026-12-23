package tienda.modelo;

import java.math.BigDecimal;

public class Accesorio extends Articulo {
    public Accesorio(int id, String nombre, String detalle, BigDecimal precio, int stock) {
        super(id, nombre, detalle, precio, stock);
    }

    @Override
    public String getTipo() { return "ACCESORIO"; }
}

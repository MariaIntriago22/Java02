package tienda.modelo;

import java.math.BigDecimal;

/** Clase base: encapsula los datos comunes y valida al construir. */
public abstract class Articulo {
    private final int id;
    private final String nombre;
    private final String detalle;
    private final BigDecimal precio;
    private final int stock;

    protected Articulo(int id, String nombre, String detalle, BigDecimal precio, int stock) {
        if (nombre == null || nombre.isBlank() || nombre.length() > 80)
            throw new IllegalArgumentException("El nombre es obligatorio (máx. 80 caracteres).");
        if (detalle == null || detalle.isBlank() || detalle.length() > 80)
            throw new IllegalArgumentException("El detalle es obligatorio (máx. 80 caracteres).");
        if (precio.signum() <= 0)
            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
        if (stock < 0)
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        this.id = id;
        this.nombre = nombre.trim();
        this.detalle = detalle.trim();
        this.precio = precio;
        this.stock = stock;
    }

    public abstract String getTipo();

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDetalle() { return detalle; }
    public BigDecimal getPrecio() { return precio; }
    public int getStock() { return stock; }
}

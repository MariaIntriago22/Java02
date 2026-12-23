package tienda.datos;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import tienda.modelo.*;

public class TiendaDAO {

    public List<Articulo> listar() throws SQLException {
        List<Articulo> lista = new ArrayList<>();
        try (Connection c = Conexion.abrir();
             PreparedStatement p = c.prepareStatement("SELECT * FROM articulos ORDER BY id");
             ResultSet r = p.executeQuery()) {
            while (r.next()) {
                int id = r.getInt("id"), stock = r.getInt("stock");
                String nombre = r.getString("nombre"), detalle = r.getString("detalle");
                BigDecimal precio = r.getBigDecimal("precio");
                lista.add("MASCOTA".equals(r.getString("tipo"))
                        ? new Mascota(id, nombre, detalle, precio, stock)
                        : new Accesorio(id, nombre, detalle, precio, stock));
            }
        }
        return lista;
    }

    /** Inserta si el id es 0; si no, actualiza. */
    public void guardar(Articulo a) throws SQLException {
        String sql = a.getId() == 0
                ? "INSERT INTO articulos(tipo,nombre,detalle,precio,stock) VALUES(?,?,?,?,?)"
                : "UPDATE articulos SET tipo=?,nombre=?,detalle=?,precio=?,stock=? WHERE id=?";
        try (Connection c = Conexion.abrir(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, a.getTipo());
            p.setString(2, a.getNombre());
            p.setString(3, a.getDetalle());
            p.setBigDecimal(4, a.getPrecio());
            p.setInt(5, a.getStock());
            if (a.getId() != 0) p.setInt(6, a.getId());
            p.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection c = Conexion.abrir();
             PreparedStatement p = c.prepareStatement("DELETE FROM articulos WHERE id=?")) {
            p.setInt(1, id);
            p.executeUpdate();
        }
    }

    /** Descuenta stock y registra la venta en una sola transacción. */
    public BigDecimal vender(Articulo a, String cliente, String cedula, int cantidad)
            throws SQLException {
        BigDecimal total = a.getPrecio().multiply(BigDecimal.valueOf(cantidad));
        try (Connection c = Conexion.abrir()) {
            c.setAutoCommit(false);
            try (PreparedStatement u = c.prepareStatement(
                         "UPDATE articulos SET stock=stock-? WHERE id=? AND stock>=?");
                 PreparedStatement v = c.prepareStatement(
                         "INSERT INTO ventas(articulo_id,cliente,cedula,cantidad,total) VALUES(?,?,?,?,?)")) {
                u.setInt(1, cantidad);
                u.setInt(2, a.getId());
                u.setInt(3, cantidad);
                if (u.executeUpdate() == 0)
                    throw new IllegalArgumentException("No hay stock suficiente.");
                v.setInt(1, a.getId());
                v.setString(2, cliente);
                v.setString(3, cedula);
                v.setInt(4, cantidad);
                v.setBigDecimal(5, total);
                v.executeUpdate();
                c.commit();
            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
        return total;
    }
}

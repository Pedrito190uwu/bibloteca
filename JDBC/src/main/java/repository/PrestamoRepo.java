package repository;

import db.Conexion;
import java.sql.*;
import java.util.Date;

public class PrestamoRepo {

    public boolean prestar(String isbn, String dni) {
        try (Connection c = Conexion.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery(
                "SELECT disponible FROM libro WHERE isbn='" + isbn + "'");
            if (!rs.next() || !rs.getBoolean(1)) return false;

            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO prestamo(isbn,dni,fecha,devuelto) VALUES(?,?,CURDATE(),0)");
            ps.setString(1, isbn);
            ps.setString(2, dni);
            ps.executeUpdate();

            c.createStatement().execute("UPDATE libro SET disponible=0 WHERE isbn='" + isbn + "'");
            return true;
        } catch (Exception e) { return false; }
    }

    public boolean devolver(String isbn) {
        try (Connection c = Conexion.getConnection()) {
            c.createStatement().execute(
                "UPDATE prestamo SET devuelto=1 WHERE isbn='" + isbn + "' AND devuelto=0");
            c.createStatement().execute("UPDATE libro SET disponible=1 WHERE isbn='" + isbn + "'");
            return true;
        } catch (Exception e) { return false; }
    }
}

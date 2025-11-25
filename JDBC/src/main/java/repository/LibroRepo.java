package repository;

import db.Conexion;
import model.Libro;
import java.sql.*;
import java.util.*;

public class LibroRepo {

    public void insertar(Libro l) {
        try (Connection c = Conexion.getConnection()) {
            PreparedStatement a = c.prepareStatement(
                "INSERT INTO autor(nombre) VALUES(?)", Statement.RETURN_GENERATED_KEYS);
            a.setString(1, l.titulo);
            a.executeUpdate();
            ResultSet rs = a.getGeneratedKeys();
            rs.next();
            int autorId = rs.getInt(1);

            PreparedStatement ps = c.prepareStatement("INSERT INTO libro VALUES(?,?,?,?)");
            ps.setString(1, l.isbn);
            ps.setString(2, l.titulo);
            ps.setInt(3, autorId);
            ps.setBoolean(4, true);
            ps.executeUpdate();
        } catch (Exception e) { System.out.println(e); }
    }

    public List<Libro> listar() {
        List<Libro> lista = new ArrayList<>();
        try (Connection c = Conexion.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery("SELECT * FROM libro");
            while (rs.next()) {
                Libro l = new Libro();
                l.isbn = rs.getString(1);
                l.titulo = rs.getString(2);
                l.autorId = rs.getInt(3);
                l.disponible = rs.getBoolean(4);
                lista.add(l);
            }
        } catch (Exception e) { System.out.println(e); }
        return lista;
    }

    public Libro buscar(String dato) {
        try (Connection c = Conexion.getConnection()) {
            PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM libro WHERE isbn=? OR titulo=?");
            ps.setString(1, dato);
            ps.setString(2, dato);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Libro l = new Libro();
                l.isbn = rs.getString(1);
                l.titulo = rs.getString(2);
                l.autorId = rs.getInt(3);
                l.disponible = rs.getBoolean(4);
                return l;
            }
        } catch (Exception e) { System.out.println(e); }
        return null;
    }

    public void actualizar(Libro l) {
        try (Connection c = Conexion.getConnection()) {
            PreparedStatement ps = c.prepareStatement(
                "UPDATE libro SET titulo=? WHERE isbn=?");
            ps.setString(1, l.titulo);
            ps.setString(2, l.isbn);
            ps.executeUpdate();
        } catch (Exception e) { System.out.println(e); }
    }

    public boolean eliminar(String isbn) {
        try (Connection c = Conexion.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery(
                "SELECT * FROM prestamo WHERE isbn='" + isbn + "' AND devuelto=0");
            if (rs.next()) return false;
            c.createStatement().execute("DELETE FROM libro WHERE isbn='" + isbn + "'");
            return true;
        } catch (Exception e) { return false; }
    }
}

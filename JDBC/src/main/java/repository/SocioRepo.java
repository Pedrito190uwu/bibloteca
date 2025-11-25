package repository;

import db.Conexion;
import model.Socio;
import java.sql.*;
import java.util.*;

public class SocioRepo {

    public void insertar(Socio s) {
        try (Connection c = Conexion.getConnection()) {
            PreparedStatement ps = c.prepareStatement("INSERT INTO socio VALUES()");
            ps.setString(1, s.dni);
            ps.setString(2, s.nombre);
            ps.executeUpdate();
        } catch (Exception e) { System.out.println(e); }
    }

    public Socio buscar(String dni) {
        try (Connection c = Conexion.getConnection()) {
            PreparedStatement ps = c.prepareStatement("SELECT * FROM socio WHERE dni=?");
            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Socio s = new Socio();
                s.dni = rs.getString(1);
                s.nombre = rs.getString(2);
                return s;
            }
        } catch (Exception e) { System.out.println(e); }
        return null;
    }

    public List<Socio> listar() {
        List<Socio> list = new ArrayList<>();
        try (Connection c = Conexion.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery("SELECT * FROM socio");
            while (rs.next()) {
                Socio s = new Socio();
                s.dni = rs.getString(1);
                s.nombre = rs.getString(2);
                list.add(s);
            }
        } catch (Exception e) { System.out.println(e); }
        return list;
    }

    public void actualizar(Socio s) {
        try (Connection c = Conexion.getConnection()) {
            PreparedStatement ps = c.prepareStatement(
                "UPDATE socio SET nombre=? WHERE dni=?");
            ps.setString(1, s.nombre);
            ps.setString(2, s.dni);
            ps.executeUpdate();
        } catch (Exception e) { System.out.println(e); }
    }

    public boolean eliminar(String dni) {
        try (Connection c = Conexion.getConnection()) {
            ResultSet rs = c.createStatement().executeQuery(
                "SELECT * FROM prestamo WHERE dni='" + dni + "' AND devuelto=0");
            if (rs.next()) return false;
            c.createStatement().execute("DELETE FROM socio WHERE dni='" + dni + "'");
            return true;
        } catch (Exception e) { return false; }
    }
}

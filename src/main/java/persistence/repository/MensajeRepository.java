package persistence.repository;

import domain.Conexion;
import persistence.entity.Autor;
import persistence.entity.Mensaje;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MensajeRepository {

    public boolean create(Autor autor, String mensaje) {

        String query = "INSERT INTO mensaje(id_autor, mensaje) VALUES (?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, autor.getIdAutor());
            ps.setString(2, mensaje);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar mensaje: " + e.getMessage());
            return false;
        }
    }

    public List<Mensaje> getAll(){
        String query = "SELECT * FROM mensaje";

        List<Mensaje> mensajes = new ArrayList<>();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Mensaje mensaje = new Mensaje();

                mensaje.setIdMensaje(rs.getInt("id_mensaje"));
                mensaje.setIdAutor(rs.getInt("id_autor"));
                mensaje.setMensaje(rs.getString("mensaje"));
                mensaje.setFechaMensaje(
                        rs.getTimestamp("fecha_mensaje").toLocalDateTime().toLocalDate()
                );

                mensajes.add(mensaje);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar mensajes: " + e.getMessage());
        }

        return mensajes;
    }

    public List<Mensaje> getByAutor(Autor autor){

        String query = "SELECT * FROM mensaje WHERE id_autor = ?";

        List<Mensaje> mensajes = new ArrayList<>();

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, autor.getIdAutor());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Mensaje mensaje = new Mensaje();

                mensaje.setIdMensaje(rs.getInt("id_mensaje"));
                mensaje.setIdAutor(rs.getInt("id_autor"));
                mensaje.setMensaje(rs.getString("mensaje"));
                mensaje.setFechaMensaje(
                        rs.getTimestamp("fecha_mensaje").toLocalDateTime().toLocalDate()
                );

                mensajes.add(mensaje);
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar mensajes: " + e.getMessage());
        }

        return mensajes;
    }

    public Mensaje getById(int idMensaje){
        String query = "SELECT * FROM mensaje WHERE id_mensaje = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, idMensaje);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Mensaje mensaje = new Mensaje();

                mensaje.setIdMensaje(rs.getInt("id_mensaje"));
                mensaje.setIdAutor(rs.getInt("id_autor"));
                mensaje.setMensaje(rs.getString("mensaje"));
                mensaje.setFechaMensaje(
                        rs.getTimestamp("fecha_mensaje").toLocalDateTime().toLocalDate()
                );

                return mensaje;
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar mensaje: " + e.getMessage());
        }

        return null;
    }

    public boolean update(Mensaje actual, String nuevo){
        String query = "UPDATE mensaje SET mensaje=? WHERE id_mensaje=?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, nuevo);
            ps.setInt(2, actual.getIdMensaje());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar mensaje: " + e.getMessage());
            return false;
        }
    }

    public boolean delete(Mensaje mensaje){
        String query = "DELETE * FROM mensaje WHERE id_mensaje = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, mensaje.getIdMensaje());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar mensaje: " + e.getMessage());
            return false;
        }
    }
}

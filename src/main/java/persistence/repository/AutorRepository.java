package persistence.repository;

import domain.Conexion;
import persistence.entity.Autor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AutorRepository {

    public void create(){

    }

    public Autor getAll(){
        return new Autor();
    }

    public Autor getOne(String nombre) {

        String query = "SELECT * FROM autor WHERE nombre = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, nombre);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Autor autor = new Autor();

                autor.setIdAutor(rs.getInt("id_autor"));
                autor.setNombre(rs.getString("nombre"));

                return autor;
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar autor: " + e.getMessage());
        }

        return null;
    }

    public void update(){

    }

    public void delete(){

    }
}

package dao;

import entidades.Distrito;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DistritoDAO {
    private Connection conn;

    public DistritoDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Distrito> listarTodos() {
        List<Distrito> lista = new ArrayList<>();
        String sql = "SELECT id, nome, provincia_id FROM distrito ORDER BY nome";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Distrito d = new Distrito();
                d.setId(rs.getInt("id"));
                d.setNome(rs.getString("nome"));
                d.setProvinciaId(rs.getString("provincia_id"));
                lista.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}

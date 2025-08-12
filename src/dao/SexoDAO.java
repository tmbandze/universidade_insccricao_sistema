package dao;

import entidades.Sexo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SexoDAO {
    private Connection conn;

    public SexoDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Sexo> listarTodos() {
        List<Sexo> lista = new ArrayList<>();
        String sql = "SELECT id, descricao FROM sexo ORDER BY descricao";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Sexo s = new Sexo();
                s.setId(rs.getInt("id"));
                s.setDescricao(rs.getString("descricao"));
                lista.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}

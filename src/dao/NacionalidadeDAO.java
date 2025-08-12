package dao;

import entidades.Nacionalidade;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NacionalidadeDAO {
    private Connection conn;

    public NacionalidadeDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Nacionalidade> listarTodos() {
        List<Nacionalidade> lista = new ArrayList<>();
        String sql = "SELECT id, nome FROM nacionalidade ORDER BY nome";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Nacionalidade n = new Nacionalidade();
                n.setId(rs.getInt("id"));
                n.setNome(rs.getString("nome"));
                lista.add(n);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}

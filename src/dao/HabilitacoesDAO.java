package dao;

import entidades.Habilitacoes;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HabilitacoesDAO {
    private Connection conn;

    public HabilitacoesDAO(Connection conn) {
        this.conn = conn;
    }

    public List<Habilitacoes> listarTodos() {
        List<Habilitacoes> lista = new ArrayList<>();
        String sql = "SELECT id, descricao FROM habilitacoes ORDER BY descricao";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Habilitacoes h = new Habilitacoes();
                h.setId(rs.getInt("id"));
                h.setDescricao(rs.getString("descricao"));
                lista.add(h);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}

package dao;

import entidades.TipoEscola;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipoEscolaDAO {
    private Connection conn;

    public TipoEscolaDAO(Connection conn) {
        this.conn = conn;
    }

    public List<TipoEscola> listarTodos() {
        List<TipoEscola> lista = new ArrayList<>();
        String sql = "SELECT id, descricao FROM tipo_escola ORDER BY descricao";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                TipoEscola te = new TipoEscola();
                te.setId(rs.getInt("id"));
                te.setDescricao(rs.getString("descricao"));
                lista.add(te);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}

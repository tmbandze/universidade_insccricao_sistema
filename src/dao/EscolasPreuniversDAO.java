package dao;

import entidades.EscolasPreunivers;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EscolasPreuniversDAO {
    private Connection conn;

    public EscolasPreuniversDAO(Connection conn) {
        this.conn = conn;
    }

    public List<EscolasPreunivers> listarTodos() {
        List<EscolasPreunivers> lista = new ArrayList<>();
        String sql = "SELECT cod, designacao, provincia, localidade FROM escolas_preunivers ORDER BY designacao";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                EscolasPreunivers escola = new EscolasPreunivers();
                escola.setCod(rs.getString("cod"));
                escola.setDesignacao(rs.getString("designacao"));
                escola.setProvincia(rs.getString("provincia"));
                escola.setLocalidade(rs.getString("localidade"));
                lista.add(escola);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}

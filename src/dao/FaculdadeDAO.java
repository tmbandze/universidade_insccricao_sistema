package dao;

import conexao.DBconexao;
import entidades.Faculdade;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FaculdadeDAO {

    public List<Faculdade> listarTodos() {
        List<Faculdade> lista = new ArrayList<>();
        String sql = "SELECT * FROM faculdade ORDER BY cod";

        try (Connection conn = DBconexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Faculdade f = new Faculdade();
                f.setCod(rs.getString("cod"));
                f.setDesignacao(rs.getString("designacao"));
                f.setAbrev(rs.getString("abrev"));
                lista.add(f);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Faculdade buscarPorId(String cod) {
        String sql = "SELECT * FROM faculdade WHERE cod = ?";
        try (Connection conn = DBconexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cod);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Faculdade f = new Faculdade();
                f.setCod(rs.getString("cod"));
                f.setDesignacao(rs.getString("designacao"));
                f.setAbrev(rs.getString("abrev"));
                return f;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean inserir(Faculdade f) {
        String sql = "INSERT INTO faculdade (cod, designacao, abrev) VALUES (?, ?, ?)";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, f.getCod());
            stmt.setString(2, f.getDesignacao());
            stmt.setString(3, f.getAbrev());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizar(Faculdade f) {
        String sql = "UPDATE faculdade SET designacao = ?, abrev = ? WHERE cod = ?";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, f.getDesignacao());
            stmt.setString(2, f.getAbrev());
            stmt.setString(3, f.getCod());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(String cod) {
        String sql = "DELETE FROM faculdade WHERE cod = ?";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cod);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

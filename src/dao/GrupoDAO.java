package dao;

import conexao.DBconexao;
import entidades.Grupo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GrupoDAO {

    // Listar todos os grupos
    public List<Grupo> listarTodos() {
        List<Grupo> lista = new ArrayList<>();
        String sql = "SELECT * FROM grupos ORDER BY cod";

        try (Connection conn = DBconexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Grupo g = new Grupo();
                g.setCod(rs.getString("cod"));
                g.setGr(rs.getString("gr"));
                g.setDesignacao(rs.getString("designacao"));
                lista.add(g);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Buscar grupo por código
    public Grupo buscarPorCod(String cod) {
        Grupo grupo = null;
        String sql = "SELECT * FROM grupos WHERE cod = ?";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cod);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                grupo = new Grupo();
                grupo.setCod(rs.getString("cod"));
                grupo.setGr(rs.getString("gr"));
                grupo.setDesignacao(rs.getString("designacao"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return grupo;
    }
    
    // Buscar grupo por código
    public Grupo buscarPorId(String cod) {
        String sql = "SELECT * FROM grupos WHERE cod = ?";
        try (Connection conn = DBconexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, cod);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                Grupo g = new Grupo();
                g.setCod(rs.getString("cod"));
                g.setGr(rs.getString("gr"));
                g.setDesignacao(rs.getString("designacao"));
                return g;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    

    // Inserir grupo (opcional)
    public boolean inserir(Grupo g) {
        String sql = "INSERT INTO grupos (cod, gr, designacao) VALUES (?, ?, ?)";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, g.getCod());
            ps.setString(2, g.getGr());
            ps.setString(3, g.getDesignacao());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Atualizar grupo (opcional)
    public boolean atualizar(Grupo g) {
        String sql = "UPDATE grupos SET gr = ?, designacao = ? WHERE cod = ?";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, g.getGr());
            ps.setString(2, g.getDesignacao());
            ps.setString(3, g.getCod());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Excluir grupo (opcional)
    public boolean excluir(String cod) {
        String sql = "DELETE FROM grupos WHERE cod = ?";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cod);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

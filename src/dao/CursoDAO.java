package dao;

import conexao.DBconexao;
import entidades.Curso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {

    // Método reutilizável para mapear o ResultSet para um objeto Curso
    private Curso mapearCurso(ResultSet rs) throws SQLException {
        Curso c = new Curso();
        c.setSeq(rs.getInt("seq"));
        c.setCod(rs.getInt("cod"));
        c.setAct(rs.getBoolean("act"));
        c.setDescricao(rs.getString("descricao"));
        c.setReg(rs.getString("reg").charAt(0));
        c.setFac(rs.getString("fac"));
        c.setGr(rs.getString("gr"));
        return c;
    }

    public List<Curso> listarCursosAtivos() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT * FROM curso WHERE act = true";
        try (Connection conn = DBconexao.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                cursos.add(mapearCurso(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return cursos;
    }

    public List<Curso> listarTodos() {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM curso";

        try (Connection conn = DBconexao.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapearCurso(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return lista;
    }

    public boolean excluir(int cod) {
        String sql = "DELETE FROM curso WHERE cod = ?";
        try (Connection conn = DBconexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cod);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    public boolean inserir(Curso c) {
        String sql = "INSERT INTO curso (descricao, reg, fac, gr, act) VALUES (?, ?, ?, ?, TRUE)";
        try (Connection conn = DBconexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getDescricao());
            stmt.setString(2, String.valueOf(c.getReg()));
            stmt.setString(3, c.getFac());
            stmt.setString(4, c.getGr());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Curso buscarPorId(int cod) {
        String sql = "SELECT * FROM curso WHERE cod = ?";
        try (Connection conn = DBconexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cod);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapearCurso(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean atualizar(Curso curso) {
        String sql = "UPDATE curso SET descricao = ?, reg = ?, fac = ?, gr = ?, act = ? WHERE cod = ?";
        try (Connection conn = DBconexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, curso.getDescricao());
            stmt.setString(2, String.valueOf(curso.getReg()));
            stmt.setString(3, curso.getFac());
            stmt.setString(4, curso.getGr());
            stmt.setBoolean(5, curso.isAct());
            stmt.setInt(6, curso.getCod());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

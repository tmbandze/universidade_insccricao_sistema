package dao;

import entidades.DisciplinaCurso;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaCursoDAO {
    private final Connection conn;

    public DisciplinaCursoDAO(Connection conn) {
        this.conn = conn;
    }

    // 📝 Listar todas as disciplinas para preencher o comboBox
    public List<String> listarDisciplinas() throws SQLException {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT DISTINCT designacao FROM disciplinas ORDER BY designacao";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                lista.add(rs.getString("designacao"));
            }
        }
        return lista;
    }

    // 🔎 Buscar cursos associados a uma disciplina específica
    public List<DisciplinaCurso> listarPorDisciplina(String disciplina) throws SQLException {
        List<DisciplinaCurso> lista = new ArrayList<>();
        String sql = "SELECT d.cod AS cod_disciplina, d.designacao, c.cod, c.descricao " +
                "FROM curso_disciplina dc " +
                "JOIN disciplinas d ON dc.disciplina_cod = d.cod " +
                "JOIN curso c ON dc.curso_cod = c.cod " +
                "WHERE d.designacao = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, disciplina);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    DisciplinaCurso dc = new DisciplinaCurso();
                    dc.setDisciplina(rs.getString("cod_disciplina"));
                    dc.setDesignacao(rs.getString("designacao"));
                    dc.setCursoId(rs.getInt("cod"));
                    dc.setCursoNome(rs.getString("descricao"));
                    lista.add(dc);
                }
            }
        }
        return lista;
    }

    public LocalDateTime obterDataHoraDisciplina(String disciplinaCod, int ano) throws SQLException {
        String sql = "SELECT data, hora FROM calendario_exames WHERE disciplina_cod = ? AND ano = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, disciplinaCod);
            stmt.setInt(2, ano);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    LocalDate data = rs.getDate("data").toLocalDate();
                    LocalTime hora = rs.getTime("hora").toLocalTime();
                    return LocalDateTime.of(data, hora);
                }
            }
        }
        return null; // se não encontrar
    }

    public String obterCodigoDisciplina(String disciplinaNome) throws SQLException {
        String sql = "SELECT cod FROM disciplinas WHERE designacao = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, disciplinaNome);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("cod");
                }
            }
        }
        return null;
    }

}

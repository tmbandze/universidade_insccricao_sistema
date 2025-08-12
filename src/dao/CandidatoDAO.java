package dao;

import conexao.DBconexao;
import entidades.Candidato;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CandidatoDAO {

    private Connection conexao;

    public CandidatoDAO() throws SQLException {
        this(DBconexao.getConnection());
        if (this.conexao == null) {
            throw new SQLException("Falha ao obter conexão com o banco de dados.");
        }
    }

    public CandidatoDAO(Connection conexao) {
        this.conexao = conexao;
    }

    // Inserir novo candidato
    public boolean inserir(Candidato c) {
        boolean sucesso = false;
        String sql = "INSERT INTO candidato (apelido, nome, tipo_documento, docid, data_nascimento, sexo, email, telefone, estado_civil, nacionalidade, prov_nascimento, prov_reside, prov_exame, escola_preuniversitaria, regime, curso_opcao1, curso_opcao2) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, c.getApelido());
            ps.setString(2, c.getNome());
            ps.setString(3, c.getTipoDocumento());
            ps.setString(4, c.getDocid());
            ps.setDate(5, new java.sql.Date(c.getDataNascimento().getTime()));
            ps.setString(6, String.valueOf(c.getSexo()));
            ps.setString(7, c.getEmail());
            ps.setString(8, c.getTelefone());
            ps.setString(9, c.getEstadoCivil());
            ps.setString(10, c.getNacionalidade());
            ps.setString(11, c.getProvNascimento());
            ps.setString(12, c.getProvReside());
            ps.setString(13, c.getProvExame());
            ps.setString(14, c.getEscolaPreuniversitaria());
            ps.setString(15, String.valueOf(c.getRegime()));

            // Curso opção 1
            if (c.getCursoOpcao1() != null)
                ps.setInt(16, c.getCursoOpcao1());
            else
                ps.setNull(16, Types.INTEGER);

            // Curso opção 2
            if (c.getCursoOpcao2() != null)
                ps.setInt(17, c.getCursoOpcao2());
            else
                ps.setNull(17, Types.INTEGER);

            sucesso = ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return sucesso;
    }

    // Buscar por ID
    public Candidato buscarPorId(int id) {
        String sql = "SELECT * FROM candidato WHERE candidato_id = ?";
        Candidato c = null;
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                c = new Candidato();
                c.setCandidatoId(rs.getInt("candidato_id"));
                c.setApelido(rs.getString("apelido"));
                c.setNome(rs.getString("nome"));
                c.setTipoDocumento(rs.getString("tipo_documento"));
                c.setDocid(rs.getString("docid"));
                c.setDataNascimento(rs.getDate("data_nascimento"));
                c.setSexo(rs.getString("sexo").charAt(0));
                c.setEmail(rs.getString("email"));
                c.setTelefone(rs.getString("telefone"));
                c.setEstadoCivil(rs.getString("estado_civil"));
                c.setNacionalidade(rs.getString("nacionalidade"));
                c.setProvNascimento(rs.getString("prov_nascimento"));
                c.setProvReside(rs.getString("prov_reside"));
                c.setProvExame(rs.getString("prov_exame"));
                c.setEscolaPreuniversitaria(rs.getString("escola_preuniversitaria"));
                c.setRegime(rs.getString("regime").charAt(0));
                int op1 = rs.getInt("curso_opcao1");
                if (!rs.wasNull())
                    c.setCursoOpcao1(op1);
                int op2 = rs.getInt("curso_opcao2");
                if (!rs.wasNull())
                    c.setCursoOpcao2(op2);
                c.setSala(rs.getString("sala"));

            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return c;
    }

    // Atualizar opções de curso
    public boolean atualizarOpcoesCurso(int candidatoId, Integer opcao1, Integer opcao2) {
        String sql = "UPDATE candidato SET curso_opcao1 = ?, curso_opcao2 = ? WHERE candidato_id = ?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            if (opcao1 != null)
                ps.setInt(1, opcao1);
            else
                ps.setNull(1, Types.INTEGER);
            if (opcao2 != null)
                ps.setInt(2, opcao2);
            else
                ps.setNull(2, Types.INTEGER);
            ps.setInt(3, candidatoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Atualizar dados básicos
    public boolean atualizarDados(int candidatoId, String apelido, String nome, String email, String telefone) {
        String sql = "UPDATE candidato SET apelido = ?, nome = ?, email = ?, telefone = ? WHERE candidato_id = ?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, apelido);
            ps.setString(2, nome);
            ps.setString(3, email);
            ps.setString(4, telefone);
            ps.setInt(5, candidatoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Listar todos
    public List<Candidato> listarTodos() {
        List<Candidato> lista = new ArrayList<>();
        String sql = "SELECT * FROM candidato";
        try (Statement st = conexao.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Candidato c = new Candidato();
                c.setCandidatoId(rs.getInt("candidato_id"));
                c.setApelido(rs.getString("apelido"));
                c.setNome(rs.getString("nome"));
                c.setTipoDocumento(rs.getString("tipo_documento"));
                c.setDocid(rs.getString("docid"));
                c.setDataNascimento(rs.getDate("data_nascimento"));
                c.setSexo(rs.getString("sexo").charAt(0));
                c.setEmail(rs.getString("email"));
                c.setTelefone(rs.getString("telefone"));
                c.setEstadoCivil(rs.getString("estado_civil"));
                c.setNacionalidade(rs.getString("nacionalidade"));
                c.setProvNascimento(rs.getString("prov_nascimento"));
                c.setProvReside(rs.getString("prov_reside"));
                c.setProvExame(rs.getString("prov_exame"));
                c.setEscolaPreuniversitaria(rs.getString("escola_preuniversitaria"));
                c.setRegime(rs.getString("regime").charAt(0));
                int op1 = rs.getInt("curso_opcao1");
                if (!rs.wasNull())
                    c.setCursoOpcao1(op1);
                int op2 = rs.getInt("curso_opcao2");
                if (!rs.wasNull())
                    c.setCursoOpcao2(op2);
                c.setSala(rs.getString("sala")); // ADICIONE ESTA LINHA
                lista.add(c);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    // Listar todos ordenado por nome
    public List<Candidato> listarTodosOrdenadoPorNome() {
        List<Candidato> lista = new ArrayList<>();
        String sql = "SELECT * FROM candidato ORDER BY nome ASC";
        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Candidato c = new Candidato();
                c.setCandidatoId(rs.getInt("candidato_id"));
                c.setApelido(rs.getString("apelido"));
                c.setNome(rs.getString("nome"));
                c.setProvExame(rs.getString("prov_exame")); // necessário para distribuição
                lista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // ✅ NOVO: Marcar candidato como distribuído (inserir sala)
    public void marcarCandidatoComoDistribuido(int candidatoId, String sala) {
        String sql = "UPDATE candidato SET sala = ? WHERE candidato_id = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, sala);
            stmt.setInt(2, candidatoId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Excluir
    public boolean excluir(int candidatoId) {
        String sql = "DELETE FROM candidato WHERE candidato_id = ?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, candidatoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizarSala(int candidatoId, String salaId) throws SQLException {
        String sql = "UPDATE candidato SET sala = ? WHERE candidato_id = ?";
        try (Connection conn = DBconexao.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, salaId);
            stmt.setInt(2, candidatoId);
            return stmt.executeUpdate() > 0;
        }
    }

    // Listar candidatos por disciplina e curso
    public List<Candidato> listarPorDisciplinaCurso(String disciplinaCod, int cursoId) throws SQLException {
        List<Candidato> lista = new ArrayList<>();
        String sql = """
                  SELECT c.* FROM candidato c
                  JOIN candidato_disciplina cd ON c.candidato_id = cd.candidato_id
                  WHERE cd.disciplina_cod = ? AND (c.curso_opcao1 = ? OR c.curso_opcao2 = ?)
                """;

        try (Connection conn = DBconexao.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, disciplinaCod);
            stmt.setInt(2, cursoId);
            stmt.setInt(3, cursoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Candidato c = new Candidato();
                    c.setCandidatoId(rs.getInt("candidato_id"));
                    // outros campos se necessário
                    lista.add(c);
                }
            }
        }
        return lista;
    }

    public List<Candidato> listarDistribuicao(String disciplinaNome) throws SQLException {
        List<Candidato> lista = new ArrayList<>();
        String sql = """
                    SELECT
                        c.candidato_id,
                        c.nome,
                        c.sala AS sala_id,
                        s.local,
                        s.prov AS provincia,
                        d.designacao AS nome_disciplina,
                        ce.data AS data_exame_data,
                        ce.hora AS data_exame_hora,
                        cur.descricao AS curso_nome
                    FROM candidato c
                    JOIN candidato_disciplina cd ON c.candidato_id = cd.candidato_id
                    JOIN disciplinas d ON cd.disciplina_cod = d.cod
                    JOIN curso cur ON cur.cod = c.curso_opcao1 OR cur.cod = c.curso_opcao2
                    LEFT JOIN ocupacao_salas s ON c.sala = s.salaid
                    LEFT JOIN calendario_exames ce ON d.cod = ce.disciplina_cod AND ce.curso_cod IN (c.curso_opcao1, c.curso_opcao2)
                    WHERE d.designacao = ?
                """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, disciplinaNome);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Candidato c = new Candidato();
                c.setCandidatoId(rs.getInt("candidato_id"));
                c.setNome(rs.getString("nome"));
                c.setCursoNome(rs.getString("curso_nome"));
                c.setDisciplina(rs.getString("nome_disciplina"));
                c.setSala(rs.getString("sala_id"));
                c.setLocal(rs.getString("local"));
                c.setProv(rs.getString("provincia"));

                Date data = rs.getDate("data_exame_data");
                Time hora = rs.getTime("data_exame_hora");
                if (data != null && hora != null) {
                    LocalDate localDate = data.toLocalDate();
                    LocalTime localTime = hora.toLocalTime();
                    c.setDataExame(LocalDateTime.of(localDate, localTime));
                }

                lista.add(c);
            }
        }

        return lista;
    }

}

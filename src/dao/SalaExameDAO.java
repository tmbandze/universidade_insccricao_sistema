package dao;

import entidades.SalaExame;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SalaExameDAO {
    private Connection conexao;

    public SalaExameDAO(Connection conexao) {
        this.conexao = conexao;
    }

    // LISTAR TODAS AS SALAS
    public List<SalaExame> listarTodas() throws SQLException {
        List<SalaExame> lista = new ArrayList<>();
        String sql = "SELECT * FROM ocupacao_salas ORDER BY salaid";

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                SalaExame s = new SalaExame();
                s.setSalaid(rs.getString("salaid"));
                s.setLocal(rs.getString("local"));
                s.setNumSala(rs.getString("num_sala"));
                s.setProv(rs.getString("prov"));
                s.setPri(rs.getInt("pri"));
                s.setOrd(rs.getInt("ord"));
                s.setMaxLg(rs.getInt("max_lg"));
                s.setLgUtil(rs.getInt("lg_util"));
                s.setNumVig(rs.getInt("num_vig"));
                s.setEmUso(rs.getBoolean("em_uso"));
                lista.add(s);
            }
        }

        return lista;
    }

    // INSERIR NOVA SALA
    public void inserir(SalaExame s) throws SQLException {
        String sql = "INSERT INTO ocupacao_salas (salaid, local, num_sala, prov, pri, ord, max_lg, lg_util, num_vig, em_uso) "
                +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, s.getSalaid());
            stmt.setString(2, s.getLocal());
            stmt.setString(3, s.getNumSala());
            stmt.setString(4, s.getProv());
            stmt.setObject(5, s.getPri(), Types.INTEGER);
            stmt.setObject(6, s.getOrd(), Types.INTEGER);
            stmt.setObject(7, s.getMaxLg(), Types.INTEGER);
            stmt.setObject(8, s.getLgUtil(), Types.INTEGER);
            stmt.setObject(9, s.getNumVig(), Types.INTEGER);
            stmt.setBoolean(10, s.getEmUso() != null ? s.getEmUso() : false);

            stmt.executeUpdate();
        }
    }

    // ATUALIZAR UMA SALA
    public void atualizar(SalaExame s) throws SQLException {
        String sql = "UPDATE ocupacao_salas SET local = ?, num_sala = ?, prov = ?, pri = ?, ord = ?, max_lg = ?, " +
                "lg_util = ?, num_vig = ?, em_uso = ? WHERE salaid = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, s.getLocal());
            stmt.setString(2, s.getNumSala());
            stmt.setString(3, s.getProv());
            stmt.setObject(4, s.getPri(), Types.INTEGER);
            stmt.setObject(5, s.getOrd(), Types.INTEGER);
            stmt.setObject(6, s.getMaxLg(), Types.INTEGER);
            stmt.setObject(7, s.getLgUtil(), Types.INTEGER);
            stmt.setObject(8, s.getNumVig(), Types.INTEGER);
            stmt.setBoolean(9, s.getEmUso() != null ? s.getEmUso() : false);
            stmt.setString(10, s.getSalaid());

            stmt.executeUpdate();
        }
    }

    // EXCLUIR SALA
    public void excluir(String salaid) throws SQLException {
        String sql = "DELETE FROM ocupacao_salas WHERE salaid = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, salaid);
            stmt.executeUpdate();
        }
    }

    // BUSCAR SALA POR ID
    public SalaExame buscarPorId(String salaid) throws SQLException {
        String sql = "SELECT * FROM ocupacao_salas WHERE salaid = ?";
        SalaExame s = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, salaid);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    s = new SalaExame();
                    s.setSalaid(rs.getString("salaid"));
                    s.setLocal(rs.getString("local"));
                    s.setNumSala(rs.getString("num_sala"));
                    s.setProv(rs.getString("prov"));
                    s.setPri(rs.getInt("pri"));
                    s.setOrd(rs.getInt("ord"));
                    s.setMaxLg(rs.getInt("max_lg"));
                    s.setLgUtil(rs.getInt("lg_util"));
                    s.setNumVig(rs.getInt("num_vig"));
                    s.setEmUso(rs.getBoolean("em_uso"));
                }
            }
        }

        return s;
    }

    public boolean verificarConflitoHorario(String salaid, LocalDateTime dataHora) throws SQLException {
        String sql = "SELECT COUNT(*) FROM disciplina_sala ds " +
                "JOIN calendario_exames ce ON ds.disciplina_cod = ce.disciplina_cod " +
                "WHERE ds.salaid = ? AND ce.data = ? AND ce.hora = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, salaid);
            stmt.setDate(2, Date.valueOf(dataHora.toLocalDate()));
            stmt.setTime(3, Time.valueOf(dataHora.toLocalTime()));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public void alterarEstadoUso(String salaid, boolean emUso) throws SQLException {
        String sql = "UPDATE ocupacao_salas SET em_uso = ? WHERE salaid = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setBoolean(1, emUso);
            stmt.setString(2, salaid);
            stmt.executeUpdate();
        }
    }

    public List<Object[]> obterResumoDistribuicao() throws SQLException {
        List<Object[]> listaResumo = new ArrayList<>();
        String sql = """
                SELECT
                    s.salaid,
                    s.max_lg AS capacidade,
                    c.disciplina_cod,
                    s.local,
                    s.num_sala,
                    COUNT(c.candidato_id) AS total_candidatos
                FROM ocupacao_salas s
                LEFT JOIN candidato c ON s.salaid = c.sala
                GROUP BY s.salaid, s.max_lg, c.disciplina_cod, s.local, s.num_sala
                ORDER BY s.salaid
                """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String salaId = rs.getString("salaid");
                int capacidade = rs.getInt("capacidade");
                String disciplina = rs.getString("disciplina_cod");
                String local = rs.getString("local");
                String numSala = rs.getString("num_sala");
                int total = rs.getInt("total_candidatos");

                listaResumo.add(new Object[] {
                        salaId, capacidade, disciplina, local, numSala, total
                });
            }
        }
        return listaResumo;
    }

    public List<SalaExame> listarFiltrado(String prov, String disciplina) throws SQLException {
        List<SalaExame> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM ocupacao_salas s");
        List<Object> parametros = new ArrayList<>();

        if (prov != null && !prov.isEmpty()) {
            sql.append(" WHERE s.prov = ?");
            parametros.add(prov);
        }

        // Se quiseres adicionar filtragem por disciplina, precisas de JOIN (depende da
        // estrutura).

        try (PreparedStatement stmt = conexao.prepareStatement(sql.toString())) {
            for (int i = 0; i < parametros.size(); i++) {
                stmt.setObject(i + 1, parametros.get(i));
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    SalaExame s = new SalaExame();
                    s.setSalaid(rs.getString("salaid"));
                    s.setLocal(rs.getString("local"));
                    s.setNumSala(rs.getString("num_sala"));
                    s.setProv(rs.getString("prov"));
                    s.setMaxLg(rs.getInt("max_lg"));
                    lista.add(s);
                }
            }
        }

        return lista;
    }

    public List<Object[]> listarSalasPorDisciplina(String disciplina) throws SQLException {
        List<Object[]> lista = new ArrayList<>();

        String sql = """
                    SELECT
                        c.disciplina_cod,
                        COUNT(*) AS total_candidatos,
                        s.salaid,
                        s.num_sala,
                        s.local,
                        s.prov
                    FROM
                        candidato c
                    JOIN
                        ocupacao_salas s ON c.sala = s.salaid
                    WHERE
                        c.sala IS NOT NULL AND c.disciplina_cod = ?
                    GROUP BY
                        c.disciplina_cod, s.salaid, s.num_sala, s.local, s.prov
                    ORDER BY
                        c.disciplina_cod, s.salaid
                """;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, disciplina);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Object[] {
                            rs.getString("disciplina_cod"),
                            rs.getInt("total_candidatos"),
                            rs.getString("salaid"),
                            rs.getString("num_sala"),
                            rs.getString("local"),
                            rs.getString("prov")
                    });
                }
            }
        }

        return lista;
    }

    public void excluirDistribuicao(String salaId, String disciplinaCod) throws SQLException {
        String sql = "UPDATE candidato SET sala = NULL " +
                "WHERE sala = ? AND disciplina_cod = ?";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, salaId);
            stmt.setString(2, disciplinaCod);
            stmt.executeUpdate();
        }
    }

}

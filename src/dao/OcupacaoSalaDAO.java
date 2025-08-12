package dao;

import entidades.OcupacaoSala;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OcupacaoSalaDAO {

    private Connection conexao;

    public OcupacaoSalaDAO(Connection conexao) {
        this.conexao = conexao;
    }

    // 1. Listar todas as salas
    public List<OcupacaoSala> listarTodas() {
        List<OcupacaoSala> salas = new ArrayList<>();
        String sql = "SELECT * FROM ocupacao_sala";

        try (PreparedStatement ps = conexao.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                salas.add(mapearSala(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return salas;
    }

    // 2. Listar salas por província e por ordem de prioridade
    public List<OcupacaoSala> listarPorProvinciaOrdenado(String prov) {
        List<OcupacaoSala> salas = new ArrayList<>();
        String sql = "SELECT * FROM ocupacao_sala WHERE prov = ? ORDER BY pri ASC, ord ASC";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, prov);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    salas.add(mapearSala(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return salas;
    }

    // 3. Atualizar número de lugares ocupados
    public void atualizarLugaresUtilizados(String salaid, int novoLgUtil) {
        String sql = "UPDATE ocupacao_sala SET lg_util = ?, em_uso = ? WHERE salaid = ?";
        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, novoLgUtil);
            ps.setBoolean(2, novoLgUtil > 0);
            ps.setString(3, salaid);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Buscar sala por ID
    public OcupacaoSala buscarPorId(String salaid) {
        OcupacaoSala sala = null;
        String sql = "SELECT * FROM ocupacao_sala WHERE salaid = ?";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setString(1, salaid);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                sala = mapearSala(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return sala;
    }

    // Método utilitário para converter ResultSet em objeto OcupacaoSala
    private OcupacaoSala mapearSala(ResultSet rs) throws SQLException {
        OcupacaoSala s = new OcupacaoSala();
        s.setSalaid(rs.getString("salaid"));
        s.setLocal(rs.getString("local"));
        s.setNumSala(rs.getString("numsala"));
        s.setProv(rs.getString("prov"));
        s.setPri(rs.getInt("pri"));
        s.setOrd(rs.getInt("ord"));
        s.setMaxLg(rs.getInt("maxlg"));
        s.setLgUtil(rs.getInt("lg_util"));
        s.setNumVig(rs.getInt("num_vig"));
        s.setEmUso(rs.getBoolean("em_uso"));
        return s;
    }


            public List<OcupacaoSala> listarSalasComLugarDisponivelPorProvincia(String provincia) throws SQLException {
            List<OcupacaoSala> salas = new ArrayList<>();

            String sql = "SELECT * FROM ocupacao_sala WHERE prov = ? AND lgUtil < maxLg ORDER BY pri, ord";
            try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                stmt.setString(1, provincia);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    salas.add(mapearSala(rs));
                }
            }

            return salas;
        }





    public void incrementarLugarUtilizado(String salaid) throws SQLException {
        String sql = "UPDATE ocupacao_sala SET lgUtil = lgUtil + 1 WHERE salaid = ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, salaid);
            stmt.executeUpdate();
        }
    }


}

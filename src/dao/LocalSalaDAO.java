package dao;

import entidades.LocalSala;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LocalSalaDAO {
    private Connection conn;

    public LocalSalaDAO(Connection conn) {
        this.conn = conn;
    }

    public List<LocalSala> listarTodos() throws SQLException {
        List<LocalSala> lista = new ArrayList<>();
        String sql = "SELECT cod, designacao, abrev, endereco FROM locais_salas ORDER BY cod";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                LocalSala l = new LocalSala();
                l.setCod(rs.getString("cod"));
                l.setDesignacao(rs.getString("designacao"));
                l.setAbrev(rs.getString("abrev"));
                l.setEndereco(rs.getString("endereco"));
                lista.add(l);
            }
        }
        return lista;
    }

    public void inserir(LocalSala l) throws SQLException {
        String sql = "INSERT INTO locais_salas (cod, designacao, abrev, endereco) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, l.getCod());
            stmt.setString(2, l.getDesignacao());
            stmt.setString(3, l.getAbrev());
            stmt.setString(4, l.getEndereco());
            stmt.executeUpdate();
        }
    }

    public void atualizar(LocalSala l) throws SQLException {
        String sql = "UPDATE locais_salas SET designacao = ?, abrev = ?, endereco = ? WHERE cod = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, l.getDesignacao());
            stmt.setString(2, l.getAbrev());
            stmt.setString(3, l.getEndereco());
            stmt.setString(4, l.getCod());
            stmt.executeUpdate();
        }
    }

    public void excluir(String cod) throws SQLException {
        String sql = "DELETE FROM locais_salas WHERE cod = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cod);
            stmt.executeUpdate();
        }
    }
}

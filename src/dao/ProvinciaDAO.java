package dao;

import entidades.Provincia;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProvinciaDAO {

    private Connection conn;

    public ProvinciaDAO(Connection conn) {
        this.conn = conn;
    }

    // Método para listar todas as províncias
    public List<Provincia> listarTodas() {
        List<Provincia> lista = new ArrayList<>();
        String sql = "SELECT provincia_id, nome, provincia_id_novo FROM provincias ORDER BY provincia_id_novo";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Provincia p = new Provincia();
                p.setProvinciaId(rs.getString("provincia_id"));
                p.setNome(rs.getString("nome"));
                p.setProvinciaIdNovo(rs.getInt("provincia_id_novo")); // Novo campo
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // Você pode adicionar os métodos salvar, atualizar e excluir aqui depois
}

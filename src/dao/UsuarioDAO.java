package dao;

import conexao.DBconexao;
import entidades.Usuario;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.*;

public class UsuarioDAO {

    public Usuario autenticar(String username, String senhaDigitada) {
        String sql = "SELECT * FROM usuario WHERE username = ? AND ativo = TRUE";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hashSalvo = rs.getString("senha_hash");
                //System.out.println("Hash salvo: " + hashSalvo);
                //System.out.println("Senha digitada: " + senhaDigitada);
                //System.out.println("Resultado comparação: " + BCrypt.checkpw(senhaDigitada, hashSalvo));
                
                if (BCrypt.checkpw(senhaDigitada, hashSalvo)) {
                    Usuario u = new Usuario();
                    u.setUsuarioId(rs.getInt("usuario_id"));
                    u.setUsername(rs.getString("username"));
                    u.setSenhaHash(hashSalvo);
                    u.setPerfil(rs.getString("perfil"));
                    u.setNomeCompleto(rs.getString("nome_completo"));
                    u.setAtivo(rs.getBoolean("ativo"));
                    return u;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // Usuário não encontrado ou senha incorreta
    }

    // Utilitário para criar novo usuário (ex: admin inicial)
    public boolean criarUsuario(Usuario u) {
        String sql = "INSERT INTO usuario (username, senha_hash, perfil, nome_completo) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBconexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getSenhaHash());
            ps.setString(3, u.getPerfil());
            ps.setString(4, u.getNomeCompleto());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

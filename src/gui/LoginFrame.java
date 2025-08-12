package gui;

import javax.swing.*;

import dao.UsuarioDAO;
import entidades.Usuario;

import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JCheckBox chkLembrar;
    private JButton btnEsqueciSenha;
    
    // Cores conforme especificado
    private Color corPrimaria  = Color.decode("#967BB6"); // exemplo para títulos/labels
    private Color corSecundaria = Color.decode("#D9BAD7"); // exemplo para fundo de painel
    private Color corTerciaria  = Color.decode("#FBF8F6"); // exemplo para fundo de campos
    private Color corAcento     = Color.decode("#23325A"); // exemplo para textos de destaque

    public LoginFrame() {
        setTitle("Login - Sistema de Exames");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null); // Centraliza a janela

        // Painel principal com BoxLayout para empilhar componentes verticalmente
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(corSecundaria);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título centralizado
        JLabel lblTitulo = new JLabel("Bem-vindo ao Sistema de Exames");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setForeground(corAcento);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(lblTitulo);
        
        mainPanel.add(Box.createVerticalStrut(15));  // Espaço vertical

        // Painel do formulário com GridBagLayout
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);  // Para deixar o fundo do mainPanel visível
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Linha 1: Usuário
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_END;
        JLabel lblUsername = new JLabel("Usuário:");
        lblUsername.setForeground(corAcento);
        formPanel.add(lblUsername, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.LINE_START;
        txtUsername = new JTextField(15);
        txtUsername.setBackground(corTerciaria);
        formPanel.add(txtUsername, gbc);

        // Linha 2: Senha
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_END;
        JLabel lblPassword = new JLabel("Senha:");
        lblPassword.setForeground(corAcento);
        formPanel.add(lblPassword, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        txtPassword = new JPasswordField(15);
        txtPassword.setBackground(corTerciaria);
        formPanel.add(txtPassword, gbc);

        // Linha 3: Lembrar-me (CheckBox) e Esqueci a senha (Botão)
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.LINE_END;
        chkLembrar = new JCheckBox("Lembrar-me");
        chkLembrar.setBackground(corSecundaria);
        chkLembrar.setForeground(corAcento);
        formPanel.add(chkLembrar, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.LINE_START;
        btnEsqueciSenha = new JButton("Esqueci a senha");
        btnEsqueciSenha.setFocusPainted(false);
        btnEsqueciSenha.setBackground(corPrimaria);
        btnEsqueciSenha.setForeground(Color.WHITE);
        formPanel.add(btnEsqueciSenha, gbc);

        // Você pode adicionar um ActionListener ao btnEsqueciSenha para tratar essa ação

        mainPanel.add(formPanel);
        mainPanel.add(Box.createVerticalStrut(15));  // Espaçamento

        // Botão "Entrar" centralizado
        btnLogin = new JButton("Entrar");
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setBackground(corPrimaria);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.addActionListener(e -> autenticar());
        mainPanel.add(btnLogin);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void autenticar() {
        String username = txtUsername.getText().trim();
        String senha = new String(txtPassword.getPassword());
    
        //System.out.println("Tentando login com usuário: " + username + ", senha: " + senha);
    
        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario = dao.autenticar(username, senha);
    
        if (usuario != null) {
            System.out.println("Login bem-sucedido! Perfil: " + usuario.getPerfil());
            JOptionPane.showMessageDialog(this, "Bem-vindo, " + usuario.getNomeCompleto());
    
            if ("admin".equalsIgnoreCase(usuario.getPerfil())) {
                new AdminFrame().setVisible(true);
            } else {
                new MenuPrincipalFrame(false).setVisible(true);
            }
    
            dispose();
        } else {
            System.out.println("Usuário não encontrado ou senha incorreta.");
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.");
        }
    }
    
    

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Aplica o look-and-feel do sistema
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch(Exception e) {
                e.printStackTrace();
            }
            new LoginFrame().setVisible(true);
        });
    }
}

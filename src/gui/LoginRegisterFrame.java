package gui;

import javax.swing.*;
import java.awt.*;

import dao.UsuarioDAO;
import entidades.Usuario;

public class LoginRegisterFrame extends JFrame {
    private JPanel painelFundo, painelFormulario, painelLogin, painelRegistro;
    private CardLayout layoutForm;
    private boolean modoLogin = true;
    private Timer animador;
    private int posicaoFundo = 0;

    private JButton btnTrocarParaLogin, btnTrocarParaRegistro;
    private JButton btnLogin;

    // Campos de login para acesso em outros métodos
    private JTextField txtEmail;
    private JPasswordField txtSenha;

    public LoginRegisterFrame() {
        setTitle("Login e Registro Moderno");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        painelFundo = new JPanel();
        painelFundo.setBackground(new Color(22, 160, 133));
        painelFundo.setBounds(0, 0, 400, 500);
        painelFundo.setLayout(null);

        btnTrocarParaLogin = criarBotaoBranco("SIGN IN");
        btnTrocarParaRegistro = criarBotaoBranco("SIGN UP");

        btnTrocarParaLogin.addActionListener(e -> iniciarAnimacao(true));
        btnTrocarParaRegistro.addActionListener(e -> iniciarAnimacao(false));

        atualizarPainelFundo();
        add(painelFundo);

        painelFormulario = new JPanel();
        painelFormulario.setBounds(0, 0, 800, 500);
        layoutForm = new CardLayout();
        painelFormulario.setLayout(layoutForm);

        painelLogin = criarPainelLogin();
        painelRegistro = criarPainelRegistro();

        painelFormulario.add(painelLogin, "login");
        painelFormulario.add(painelRegistro, "registro");

        add(painelFormulario);
    }

    private void atualizarPainelFundo() {
        painelFundo.removeAll();

        JLabel lblTitulo = new JLabel(modoLogin ? "Welcome Back!" : "Hello, Friend!", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBounds(50, 150, 300, 30);
        painelFundo.add(lblTitulo);

        JButton botao = modoLogin ? btnTrocarParaRegistro : btnTrocarParaLogin;
        botao.setBounds(125, 200, 150, 40);
        painelFundo.add(botao);

        painelFundo.repaint();
        painelFundo.revalidate();
    }

    private JPanel criarPainelLogin() {
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Sign In", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitulo.setBounds(500, 50, 200, 30);
        panel.add(lblTitulo);

        txtEmail = new JTextField();
        JPanel painelEmail = criarCampoComIcone("/icons/email.png", txtEmail);
        painelEmail.setBounds(500, 100, 200, 30);
        panel.add(painelEmail);

        txtSenha = new JPasswordField();
        JPanel painelSenha = criarCampoComIcone("/icons/password.png", txtSenha);
        painelSenha.setBounds(500, 150, 200, 30);
        panel.add(painelSenha);

        btnLogin = criarBotaoVerde("SIGN IN");
        btnLogin.setBounds(500, 200, 200, 35);
        btnLogin.addActionListener(e -> autenticar());
        panel.add(btnLogin);

        return panel;
    }

    private JPanel criarPainelRegistro() {
        JPanel panel = new JPanel(null);
        panel.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Create Account", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        lblTitulo.setBounds(100, 30, 200, 30);
        panel.add(lblTitulo);

        JTextField txtNome = new JTextField();
        JPanel painelNome = criarCampoComIcone("/icons/user.png", txtNome);
        painelNome.setBounds(100, 80, 200, 30);
        panel.add(painelNome);

        JTextField txtEmail = new JTextField();
        JPanel painelEmail = criarCampoComIcone("/icons/email.png", txtEmail);
        painelEmail.setBounds(100, 130, 200, 30);
        panel.add(painelEmail);

        JPasswordField txtSenha = new JPasswordField();
        JPanel painelSenha = criarCampoComIcone("/icons/password.png", txtSenha);
        painelSenha.setBounds(100, 180, 200, 30);
        panel.add(painelSenha);

        JButton btnRegistrar = criarBotaoVerde("SIGN UP");
        btnRegistrar.setBounds(100, 230, 200, 35);
        panel.add(btnRegistrar);

        return panel;
    }

    private JPanel criarCampoComIcone(String path, JTextField campo) {
        JPanel painel = new JPanel(null);
        painel.setBackground(Color.WHITE);
        painel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));
        painel.setBounds(0, 0, 200, 30);

        ImageIcon originalIcon = new ImageIcon(getClass().getResource(path));
        Image scaledImage = originalIcon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
        JLabel lblIcone = new JLabel(new ImageIcon(scaledImage));
        lblIcone.setBounds(5, 3, 24, 24);

        campo.setBorder(null);
        campo.setBounds(35, 3, 160, 24);

        painel.add(lblIcone);
        painel.add(campo);

        return painel;
    }

    private JButton criarBotaoVerde(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(22, 160, 133));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }

    private JButton criarBotaoBranco(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(22, 160, 133));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        return btn;
    }

    private void iniciarAnimacao(boolean paraLogin) {
        if (modoLogin == paraLogin) return;

        int passo = paraLogin ? -10 : 10;

        animador = new Timer(5, e -> {
            posicaoFundo += passo;
            painelFundo.setLocation(posicaoFundo, 0);
            repaint();

            if ((paraLogin && posicaoFundo <= 0) || (!paraLogin && posicaoFundo >= getWidth() / 2)) {
                ((Timer) e.getSource()).stop();
                posicaoFundo = paraLogin ? 0 : getWidth() / 2;
                painelFundo.setLocation(posicaoFundo, 0);
                modoLogin = paraLogin;

                layoutForm.show(painelFormulario, modoLogin ? "login" : "registro");
                atualizarPainelFundo();
            }
        });
        animador.start();
    }

    private void autenticar() {
        String email = txtEmail.getText().trim();
        String senha = new String(txtSenha.getPassword());

        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario = dao.autenticar(email, senha);

        if (usuario != null) {
            JOptionPane.showMessageDialog(this, "Bem-vindo, " + usuario.getNomeCompleto());

            if ("admin".equalsIgnoreCase(usuario.getPerfil())) {
                new AdminFrame().setVisible(true);
            } else {
                new MenuPrincipalFrame(false).setVisible(true);
            }
            dispose();
            
        } else {
            JOptionPane.showMessageDialog(this, "Usuário ou senha inválidos.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginRegisterFrame().setVisible(true));
    }
}

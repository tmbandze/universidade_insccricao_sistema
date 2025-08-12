package gui;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipalFrame extends JFrame {

    // Definindo uma paleta de cores:
    private Color corFundo     = Color.decode("#E3E1F8"); // Fundo do painel principal
    private Color corAcento    = Color.decode("#23325A"); // Cor acentuada (títulos, bordas)
    private Color corBotao     = Color.decode("#9B84EE"); // Fundo dos botões
    private Color corTextoBotao= Color.WHITE;             // Cor do texto em botões

    public MenuPrincipalFrame(boolean isAdmin) {
        setTitle("Menu Principal - Sistema de Exames");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel principal (BoxLayout no eixo Y para empilhar verticalmente)
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(corFundo);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel lblTitulo = new JLabel("Menu Principal - Sistema de Exames");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setForeground(corAcento);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Espaço entre o título e os botões
        mainPanel.add(lblTitulo);
        mainPanel.add(Box.createVerticalStrut(20));

        // Painel para os botões (também BoxLayout vertical)
        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        btnPanel.setLayout(new BoxLayout(btnPanel, BoxLayout.Y_AXIS));

        if(isAdmin) {
            // Botão para admin
            JButton btnAdmin = criarBotao("Gerenciar Cadastros (Admin)");
            btnAdmin.addActionListener(e -> new AdminFrame().setVisible(true));
            btnPanel.add(btnAdmin);

        } else {
            // Para o usuário comum: 3 botões
            JButton btnCadastro = criarBotao("Cadastro de Candidato");
            btnCadastro.addActionListener(e -> new CadastroCandidatoFrame().setVisible(true));
            btnPanel.add(btnCadastro);

           

            JButton btnVisualizar = criarBotao("Visualizar / Editar Dados");
            btnVisualizar.addActionListener(e -> new VisualizarDadosFrame().setVisible(true));
            btnPanel.add(btnVisualizar);
        }

        // Espaços entre botões
        for (int i = 0; i < btnPanel.getComponentCount(); i++) {
            if (btnPanel.getComponent(i) instanceof JButton) {
                ((JComponent) btnPanel.getComponent(i)).setAlignmentX(Component.CENTER_ALIGNMENT);
                // Adiciona um espaçamento vertical após cada botão (menos o último)
                if (i < btnPanel.getComponentCount() - 1) {
                    btnPanel.add(Box.createVerticalStrut(10), i + 1);
                }
            }
        }

        mainPanel.add(btnPanel);
        mainPanel.add(Box.createVerticalGlue()); // Empurra os botões para cima se houver espaço

        add(mainPanel, BorderLayout.CENTER);
    }

    /**
     * Método auxiliar para criar botões padronizados
     */
    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setBackground(corBotao);
        botao.setForeground(corTextoBotao);
        botao.setFocusPainted(false);
        botao.setFont(new Font("SansSerif", Font.PLAIN, 14));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setMaximumSize(new Dimension(250, 40)); 
        return botao;
    }
}

package gui;

import dao.FaculdadeDAO;
import entidades.Faculdade;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class CadastroFaculdadeFrame extends JFrame {

    private JTextField txtCod, txtDesignacao, txtAbrev;
    private JButton btnSalvar;

    private final Color corPrimaria = new Color(60, 141, 188);
    private final Color corCampo = new Color(249, 249, 249);
    private final Font fonteGeral = new Font("SansSerif", Font.PLAIN, 14);

    private boolean modoEdicao = false;
    // private String codOriginal;

    public CadastroFaculdadeFrame() {
        inicializarComponentes();
    }

    public CadastroFaculdadeFrame(String cod) {
        this();
        modoEdicao = true;
        // codOriginal = cod;
        carregarFaculdade(cod);
    }

    private void inicializarComponentes() {
        setTitle("Cadastro de Faculdade");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int linha = 0;

        // Código
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(novaLabel("Código:"), gbc);
        txtCod = novoCampoTexto();
        gbc.gridx = 1;
        painel.add(txtCod, gbc);

        // Designação
        linha++;
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(novaLabel("Designação:"), gbc);
        txtDesignacao = novoCampoTexto();
        gbc.gridx = 1;
        painel.add(txtDesignacao, gbc);

        // Abreviação
        linha++;
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(novaLabel("Abreviação:"), gbc);
        txtAbrev = novoCampoTexto();
        gbc.gridx = 1;
        painel.add(txtAbrev, gbc);

        // Botão Salvar
        linha++;
        btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(corPrimaria);
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSalvar.setFocusPainted(false);
        btnSalvar.addActionListener(e -> salvarFaculdade());

        gbc.gridx = 0;
        gbc.gridy = linha;
        gbc.gridwidth = 2;
        painel.add(btnSalvar, gbc);

        add(painel, BorderLayout.CENTER);
    }

    private JLabel novaLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(fonteGeral);
        return lbl;
    }

    private JTextField novoCampoTexto() {
        JTextField campo = new JTextField();
        campo.setFont(fonteGeral);
        campo.setBackground(corCampo);
        campo.setBorder(new LineBorder(corPrimaria, 1, true));
        return campo;
    }

    private void salvarFaculdade() {
        try {
            String cod = txtCod.getText().trim();
            String designacao = txtDesignacao.getText().trim();
            String abrev = txtAbrev.getText().trim();

            if (cod.isEmpty() || designacao.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Código e Designação são obrigatórios.");
                return;
            }

            Faculdade f = new Faculdade();
            f.setCod(cod);
            f.setDesignacao(designacao);
            f.setAbrev(abrev);

            FaculdadeDAO dao = new FaculdadeDAO();
            boolean sucesso;

            if (modoEdicao) {
                sucesso = dao.atualizar(f);
            } else {
                sucesso = dao.inserir(f);
            }

            if (sucesso) {
                JOptionPane.showMessageDialog(this,
                        "Faculdade " + (modoEdicao ? "atualizada" : "cadastrada") + " com sucesso!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar a faculdade.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }

    private void carregarFaculdade(String cod) {
        FaculdadeDAO dao = new FaculdadeDAO();
        Faculdade f = dao.buscarPorId(cod);

        if (f != null) {
            txtCod.setText(f.getCod());
            txtCod.setEditable(false); // Código não deve ser editável
            txtDesignacao.setText(f.getDesignacao());
            txtAbrev.setText(f.getAbrev());
        } else {
            JOptionPane.showMessageDialog(this, "Faculdade não encontrada.");
            dispose();
        }
    }
}

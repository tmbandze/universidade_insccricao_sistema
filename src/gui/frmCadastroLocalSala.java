package gui;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.sql.Connection;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import conexao.DBconexao;
import dao.LocalSalaDAO;
import entidades.LocalSala;

public class frmCadastroLocalSala extends JDialog {

    private JTextField txtCodigo, txtDesignacao, txtAbreviatura, txtEndereco;
    private JButton btnSalvar, btnCancelar;

    private boolean modoEdicao = false;
    

    public frmCadastroLocalSala(JFrame parent) {
        super(parent, "Cadastrar Local de Sala", true);
        inicializarComponentes();
    }

    public frmCadastroLocalSala(JFrame parent, LocalSala localExistente) {
        super(parent, "Editar Local de Sala", true);
        this.modoEdicao = true;
        inicializarComponentes();
        preencherCampos(localExistente);
    }

    private void inicializarComponentes() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        setSize(400, 300);
        setLocationRelativeTo(getParent());

        JLabel lblCodigo = new JLabel("Código:");
        JLabel lblDesignacao = new JLabel("Designação:");
        JLabel lblAbreviatura = new JLabel("Abrev.:");
        JLabel lblEndereco = new JLabel("Endereço:");

        txtCodigo = new JTextField(15);
        txtDesignacao = new JTextField(20);
        txtAbreviatura = new JTextField(15);
        txtEndereco = new JTextField(20);

        btnSalvar = new JButton("Salvar");
        btnCancelar = new JButton("Cancelar");

        // Layout
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0; gbc.gridy = 0; add(lblCodigo, gbc);
        gbc.gridx = 1; add(txtCodigo, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(lblDesignacao, gbc);
        gbc.gridx = 1; add(txtDesignacao, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(lblAbreviatura, gbc);
        gbc.gridx = 1; add(txtAbreviatura, gbc);

        gbc.gridx = 0; gbc.gridy = 3; add(lblEndereco, gbc);
        gbc.gridx = 1; add(txtEndereco, gbc);

        gbc.gridx = 0; gbc.gridy = 4; add(btnCancelar, gbc);
        gbc.gridx = 1; add(btnSalvar, gbc);

        // Ação do botão
        btnSalvar.addActionListener(this::salvar);
        btnCancelar.addActionListener(e -> dispose());

        // Desativa o campo código em modo de edição
        if (modoEdicao) {
            txtCodigo.setEditable(false);
        }
    }

    private void preencherCampos(LocalSala l) {
        txtCodigo.setText(l.getCod());
        txtDesignacao.setText(l.getDesignacao());
        txtAbreviatura.setText(l.getAbrev());
        txtEndereco.setText(l.getEndereco());
    }

    private void salvar(ActionEvent e) {
        try (Connection conn = DBconexao.getConnection()) {
            LocalSalaDAO dao = new LocalSalaDAO(conn);
            LocalSala l = new LocalSala();

            l.setCod(txtCodigo.getText().trim());
            l.setDesignacao(txtDesignacao.getText().trim());
            l.setAbrev(txtAbreviatura.getText().trim());
            l.setEndereco(txtEndereco.getText().trim());

            if (modoEdicao) {
                dao.atualizar(l);
                JOptionPane.showMessageDialog(this, "Local atualizado com sucesso!");
            } else {
                dao.inserir(l);
                JOptionPane.showMessageDialog(this, "Local inserido com sucesso!");
            }

            dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
        }
    }
}

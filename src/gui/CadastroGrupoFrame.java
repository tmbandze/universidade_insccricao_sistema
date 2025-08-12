package gui;

import dao.GrupoDAO;
import entidades.Grupo;

import javax.swing.*;
import java.awt.*;

public class CadastroGrupoFrame extends JFrame {
    private JTextField txtCod, txtGr, txtDesignacao;
    private JButton btnSalvar;
    private boolean modoEdicao = false;
    // private String codigoEdicao;

    public CadastroGrupoFrame() {
        this(null);
    }

    public CadastroGrupoFrame(String codGrupo) {
        setTitle(codGrupo == null ? "Novo Grupo" : "Editar Grupo");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));
        setResizable(false);

        add(new JLabel("Código:"));
        txtCod = new JTextField();
        add(txtCod);

        add(new JLabel("Grupo (ex: 1., 2., 3.):"));
        txtGr = new JTextField();
        add(txtGr);

        add(new JLabel("Designação:"));
        txtDesignacao = new JTextField();
        add(txtDesignacao);

        btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvar());
        add(new JLabel()); // espaço vazio
        add(btnSalvar);

        if (codGrupo != null) {
            modoEdicao = true;
            carregarDados(codGrupo);
            txtCod.setEditable(false);
        }
    }

    private void carregarDados(String cod) {
        GrupoDAO dao = new GrupoDAO();
        Grupo grupo = dao.buscarPorId(cod);
        if (grupo != null) {
            txtCod.setText(grupo.getCod());
            txtGr.setText(grupo.getGr());
            txtDesignacao.setText(grupo.getDesignacao());
            // codigoEdicao = grupo.getCod();
        }
    }

    private void salvar() {
        String cod = txtCod.getText().trim();
        String gr = txtGr.getText().trim();
        String desig = txtDesignacao.getText().trim();

        if (cod.isEmpty() || gr.isEmpty() || desig.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            return;
        }

        Grupo grupo = new Grupo();
        grupo.setCod(cod);
        grupo.setGr(gr);
        grupo.setDesignacao(desig);

        GrupoDAO dao = new GrupoDAO();
        boolean sucesso = modoEdicao ? dao.atualizar(grupo) : dao.inserir(grupo);

        if (sucesso) {
            JOptionPane.showMessageDialog(this, "Grupo salvo com sucesso!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Erro ao salvar grupo.");
        }
    }

}

package gui;

import dao.SalaExameDAO;
import entidades.SalaExame;
import conexao.DBconexao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;

public class frmCadastroSala extends JDialog {

    private JTextField txtSalaid = new JTextField(10);
    private JTextField txtNumSala = new JTextField(10);
    private JTextField txtLocal = new JTextField(20);
    private JTextField txtProv = new JTextField(10);
    private JTextField txtPri = new JTextField(5);
    private JTextField txtOrd = new JTextField(5);
    private JTextField txtMaxLg = new JTextField(5);
    private JTextField txtLgUtil = new JTextField(5);
    private JTextField txtNumVig = new JTextField(5);
    private JCheckBox chkEmUso = new JCheckBox("Em uso");

    private JButton btnSalvar = new JButton("Salvar");

    public frmCadastroSala(JFrame parent) {
        super(parent, "Cadastrar Sala de Exame", true);
        setLayout(new GridBagLayout());
        setSize(450, 400);
        setLocationRelativeTo(parent);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        int y = 0;
        adicionarCampo("ID Sala:", txtSalaid, gbc, y++);
        adicionarCampo("Número da Sala:", txtNumSala, gbc, y++);
        adicionarCampo("Local:", txtLocal, gbc, y++);
        adicionarCampo("Província:", txtProv, gbc, y++);
        adicionarCampo("Prioridade:", txtPri, gbc, y++);
        adicionarCampo("Ordem:", txtOrd, gbc, y++);
        adicionarCampo("Capacidade Máxima:", txtMaxLg, gbc, y++);
        adicionarCampo("Lugares Utilizados:", txtLgUtil, gbc, y++);
        adicionarCampo("Número de Vigilantes:", txtNumVig, gbc, y++);

        gbc.gridx = 1;
        gbc.gridy = y++;
        add(chkEmUso, gbc);

        gbc.gridx = 1;
        gbc.gridy = y;
        gbc.anchor = GridBagConstraints.CENTER;
        add(btnSalvar, gbc);

        btnSalvar.addActionListener(this::salvarSala);
    }

    private void adicionarCampo(String label, JTextField field, GridBagConstraints gbc, int y) {
        gbc.gridx = 0;
        gbc.gridy = y;
        add(new JLabel(label), gbc);
        gbc.gridx = 1;
        add(field, gbc);
    }

    private void salvarSala(ActionEvent e) {
        try {
            SalaExame s = new SalaExame();
            s.setSalaid(txtSalaid.getText());
            s.setNumSala(txtNumSala.getText());
            s.setLocal(txtLocal.getText());
            s.setProv(txtProv.getText());
            s.setPri(parseInt(txtPri.getText()));
            s.setOrd(parseInt(txtOrd.getText()));
            s.setMaxLg(parseInt(txtMaxLg.getText()));
            s.setLgUtil(parseInt(txtLgUtil.getText()));
            s.setNumVig(parseInt(txtNumVig.getText()));
            s.setEmUso(chkEmUso.isSelected());

            Connection conn = DBconexao.getConnection();
            SalaExameDAO dao = new SalaExameDAO(conn);
            dao.inserir(s);

            JOptionPane.showMessageDialog(this, "Sala cadastrada com sucesso!");
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar sala: " + ex.getMessage());
        }
    }

    private Integer parseInt(String txt) {
        try {
            return Integer.parseInt(txt);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

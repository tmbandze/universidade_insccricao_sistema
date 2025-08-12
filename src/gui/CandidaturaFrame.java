package gui;

import dao.CandidatoDAO;
import dao.CursoDAO;
import entidades.Curso;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class CandidaturaFrame extends JFrame {
    private JTextField txtCandidatoId;
    private JComboBox<Curso> cbCursoOpcao1, cbCursoOpcao2;
    private JButton btnSalvar;

    public CandidaturaFrame() {
        setTitle("Candidatura - Escolha de Curso");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));

        panel.add(new JLabel("Candidato ID:"));
        txtCandidatoId = new JTextField();
        panel.add(txtCandidatoId);

        try {
            panel.add(new JLabel("Curso Opção 1:"));
            cbCursoOpcao1 = new JComboBox<>(obterCursos());
            panel.add(cbCursoOpcao1);

            panel.add(new JLabel("Curso Opção 2:"));
            cbCursoOpcao2 = new JComboBox<>(obterCursosComOpcaoNenhum());
            panel.add(cbCursoOpcao2);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar cursos: " + ex.getMessage());
            return;
        }

        btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvarCandidatura());
        panel.add(new JLabel()); // espaço vazio
        panel.add(btnSalvar);

        add(panel, BorderLayout.CENTER);
    }

    private Curso[] obterCursos() throws SQLException {
        CursoDAO cursoDAO = new CursoDAO();
        List<Curso> lista = cursoDAO.listarCursosAtivos();
        return lista.toArray(new Curso[0]);
    }

    private Curso[] obterCursosComOpcaoNenhum() throws SQLException {
        List<Curso> lista = new CursoDAO().listarCursosAtivos();
        Curso nenhum = new Curso();
        nenhum.setCod(-1);
        nenhum.setDescricao("(Nenhum)");
        lista.add(0, nenhum);
        return lista.toArray(new Curso[0]);
    }

    private void salvarCandidatura() {
        String idTexto = txtCandidatoId.getText().trim();
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, insira o ID do candidato.");
            return;
        }

        int candidatoId;
        try {
            candidatoId = Integer.parseInt(idTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID do candidato inválido!");
            return;
        }

        Curso curso1 = (Curso) cbCursoOpcao1.getSelectedItem();
        Curso curso2 = (Curso) cbCursoOpcao2.getSelectedItem();

        Integer cod1 = curso1 != null ? curso1.getCod() : null;
        Integer cod2 = (curso2 != null && curso2.getCod() != -1) ? curso2.getCod() : null;

        try {
            CandidatoDAO dao = new CandidatoDAO();
            boolean sucesso = dao.atualizarOpcoesCurso(candidatoId, cod1, cod2);
            if (sucesso) {
                JOptionPane.showMessageDialog(this, "Candidatura atualizada com sucesso!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar candidatura!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao acessar banco de dados: " + e.getMessage());
        }
    }
}

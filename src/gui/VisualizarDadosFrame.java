package gui;

import dao.CandidatoDAO;
import dao.CursoDAO;
import entidades.Curso;
import entidades.Candidato;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
//import java.awt.event.*;
import java.util.List;

public class VisualizarDadosFrame extends JFrame {
    private JTextField txtCandidatoId, txtApelido, txtNome, txtEmail, txtTelefone;
    private JComboBox<Curso> cbCursoOpcao1, cbCursoOpcao2;
    private JButton btnBuscar, btnSalvar;

    private final Color corPrimaria = new Color(60, 141, 188);
    private final Color corCampo = new Color(249, 249, 249);
    private final Font fonteGeral = new Font("SansSerif", Font.PLAIN, 14);

    public VisualizarDadosFrame() {
        setTitle("Visualizar/Editar Dados do Candidato");
        setSize(600, 350);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int linha = 0;

        // Campo ID e botão buscar
        gbc.gridx = 0; gbc.gridy = linha;
        painel.add(novaLabel("Candidato ID:"), gbc);

        txtCandidatoId = novoCampoTexto();
        txtCandidatoId.addActionListener(e -> buscarDados());
        gbc.gridx = 1; gbc.gridwidth = 2;
        painel.add(txtCandidatoId, gbc);

        btnBuscar = novoBotao("Buscar", "src/resources/icon/Lupa.png");
        btnBuscar.addActionListener(e -> buscarDados());
        gbc.gridx = 3; gbc.gridwidth = 1;
        painel.add(btnBuscar, gbc);

        // Apelido
        linha++;
        gbc.gridx = 0; gbc.gridy = linha;
        painel.add(novaLabel("Apelido:"), gbc);
        txtApelido = novoCampoTexto();
        gbc.gridx = 1; gbc.gridwidth = 3;
        painel.add(txtApelido, gbc);

        // Nome
        linha++;
        gbc.gridx = 0; gbc.gridy = linha;
        painel.add(novaLabel("Nome:"), gbc);
        txtNome = novoCampoTexto();
        gbc.gridx = 1; gbc.gridwidth = 3;
        painel.add(txtNome, gbc);

        // Email
        linha++;
        gbc.gridx = 0; gbc.gridy = linha;
        painel.add(novaLabel("Email:"), gbc);
        txtEmail = novoCampoTexto();
        gbc.gridx = 1; gbc.gridwidth = 3;
        painel.add(txtEmail, gbc);

        // Telefone
        linha++;
        gbc.gridx = 0; gbc.gridy = linha;
        painel.add(novaLabel("Telefone:"), gbc);
        txtTelefone = novoCampoTexto();
        gbc.gridx = 1; gbc.gridwidth = 3;
        painel.add(txtTelefone, gbc);

        // Curso Opção 1
        linha++;
        gbc.gridx = 0; gbc.gridy = linha;
        painel.add(novaLabel("Curso (Opção 1):"), gbc);
        cbCursoOpcao1 = carregarCursos();
        gbc.gridx = 1; gbc.gridwidth = 3;
        painel.add(cbCursoOpcao1, gbc);

        // Curso Opção 2
        linha++;
        gbc.gridx = 0; gbc.gridy = linha;
        painel.add(novaLabel("Curso (Opção 2):"), gbc);
        cbCursoOpcao2 = carregarCursos();
        gbc.gridx = 1; gbc.gridwidth = 3;
        painel.add(cbCursoOpcao2, gbc);

        // Botão salvar
        linha++;
        btnSalvar = novoBotao("Salvar Alterações", "src/resources/icon/Disquete.png");
        btnSalvar.addActionListener(e -> salvarAlteracoes());
        gbc.gridx = 1; gbc.gridy = linha;
        gbc.gridwidth = 2;
        painel.add(btnSalvar, gbc);

        add(painel, BorderLayout.CENTER);
    }

    public VisualizarDadosFrame(int candidatoId) {
        this(); // chama o construtor padrão para montar a interface
        txtCandidatoId.setText(String.valueOf(candidatoId));
        txtCandidatoId.setEditable(false); // não permitir editar o ID
        buscarDados(); // busca os dados automaticamente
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

    private JButton novoBotao(String texto, String caminhoIcone) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 14));
        btn.setBackground(corPrimaria);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setIcon(new ImageIcon(caminhoIcone));
        btn.setHorizontalTextPosition(SwingConstants.RIGHT);
        return btn;
    }

    private JComboBox<Curso> carregarCursos() {
        CursoDAO dao = new CursoDAO();
        List<Curso> cursos = dao.listarCursosAtivos();
        JComboBox<Curso> combo = new JComboBox<>();
        for (Curso c : cursos) {
            combo.addItem(c);
        }
        combo.setFont(fonteGeral);
        combo.setBackground(corCampo);
        combo.setBorder(new LineBorder(corPrimaria, 1, true));
        return combo;
    }

    private void buscarDados() {
    int id;
    try {
        id = Integer.parseInt(txtCandidatoId.getText());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "ID inválido!");
        return;
    }

    try {
        CandidatoDAO dao = new CandidatoDAO();
        Candidato c = dao.buscarPorId(id);
        if (c != null) {
            txtApelido.setText(c.getApelido());
            txtNome.setText(c.getNome());
            txtEmail.setText(c.getEmail());
            txtTelefone.setText(c.getTelefone());

            // Selecionar cursos no combo
            for (int i = 0; i < cbCursoOpcao1.getItemCount(); i++) {
                if (cbCursoOpcao1.getItemAt(i).getCod() == c.getCursoOpcao1()) {
                    cbCursoOpcao1.setSelectedIndex(i);
                }
            }
            for (int i = 0; i < cbCursoOpcao2.getItemCount(); i++) {
                if (cbCursoOpcao2.getItemAt(i).getCod() == c.getCursoOpcao2()) {
                    cbCursoOpcao2.setSelectedIndex(i);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Candidato não encontrado!");
        }
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Erro ao buscar dados: " + e.getMessage());
    }
}


    private void salvarAlteracoes() {
        try {
            int id = Integer.parseInt(txtCandidatoId.getText());
            String apelido = txtApelido.getText();
            String nome = txtNome.getText();
            String email = txtEmail.getText();
            String telefone = txtTelefone.getText();

            Curso opcao1 = (Curso) cbCursoOpcao1.getSelectedItem();
            Curso opcao2 = (Curso) cbCursoOpcao2.getSelectedItem();

            CandidatoDAO dao = new CandidatoDAO();

            boolean sucesso1 = dao.atualizarDados(id, apelido, nome, email, telefone);
            boolean sucesso2 = dao.atualizarOpcoesCurso(id,
                    opcao1 != null ? opcao1.getCod() : null,
                    opcao2 != null ? opcao2.getCod() : null
            );

            if (sucesso1 || sucesso2) {
                JOptionPane.showMessageDialog(this, "Dados atualizados com sucesso!");
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar os dados.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }
}

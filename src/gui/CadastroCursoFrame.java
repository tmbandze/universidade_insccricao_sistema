package gui;

import dao.CursoDAO;
import dao.FaculdadeDAO;
import dao.GrupoDAO;
import entidades.Curso;
import entidades.Faculdade;
import entidades.Grupo;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
//import java.util.List;

public class CadastroCursoFrame extends JFrame {

    private JTextField txtCod, txtDescricao;
    private JComboBox<String> cbRegime;
    private JComboBox<Faculdade> cbFaculdade;
    private JComboBox<Grupo> cbGrupo;
    private JCheckBox chkAtivo;
    private JButton btnSalvar;

    private final Color corPrimaria = new Color(60, 141, 188);
    private final Color corCampo = new Color(249, 249, 249);
    private final Font fonteGeral = new Font("SansSerif", Font.PLAIN, 14);

    private boolean modoEdicao = false;
    private int cursoCodEdicao = -1;

    public CadastroCursoFrame(int codCurso) {
        this();
        modoEdicao = true;
        cursoCodEdicao = codCurso;
        carregarDados(codCurso);
    }

    public CadastroCursoFrame() {
        setTitle("Cadastro/Edição de Curso");
        setSize(450, 400);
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
        txtCod.setEditable(false);
        gbc.gridx = 1;
        painel.add(txtCod, gbc);

        // Descrição
        linha++;
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(novaLabel("Descrição:"), gbc);
        txtDescricao = novoCampoTexto();
        gbc.gridx = 1;
        painel.add(txtDescricao, gbc);

        // Regime
        linha++;
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(novaLabel("Regime (D/E/P):"), gbc);
        cbRegime = new JComboBox<>(new String[] { "D", "E", "P" });
        cbRegime.setFont(fonteGeral);
        cbRegime.setBackground(corCampo);
        cbRegime.setBorder(new LineBorder(corPrimaria, 1, true));
        gbc.gridx = 1;
        painel.add(cbRegime, gbc);

        // Faculdade
        linha++;
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(novaLabel("Faculdade:"), gbc);
        cbFaculdade = new JComboBox<>();
        carregarFaculdades(); // ← preenche combo
        cbFaculdade.setFont(fonteGeral);
        cbFaculdade.setBackground(corCampo);
        cbFaculdade.setBorder(new LineBorder(corPrimaria, 1, true));
        gbc.gridx = 1;
        painel.add(cbFaculdade, gbc);

        // Grupo
        linha++;
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(novaLabel("Grupo:"), gbc);
        cbGrupo = new JComboBox<>();
        carregarGrupos();
        cbGrupo.setFont(fonteGeral);
        cbGrupo.setBackground(corCampo);
        cbGrupo.setBorder(new LineBorder(corPrimaria, 1, true));
        gbc.gridx = 1;
        painel.add(cbGrupo, gbc);

        // Ativo
        linha++;
        gbc.gridx = 0;
        gbc.gridy = linha;
        painel.add(novaLabel("Ativo:"), gbc);
        chkAtivo = new JCheckBox("Ativo");
        chkAtivo.setBackground(Color.WHITE);
        gbc.gridx = 1;
        painel.add(chkAtivo, gbc);

        // Botão salvar
        linha++;
        btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(corPrimaria);
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnSalvar.setFocusPainted(false);
        btnSalvar.addActionListener(e -> salvarCurso());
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

    private void carregarFaculdades() {
        FaculdadeDAO dao = new FaculdadeDAO();
        for (Faculdade f : dao.listarTodos()) {
            cbFaculdade.addItem(f);
        }
    }

    private void carregarGrupos() {
        GrupoDAO dao = new GrupoDAO();
        for (Grupo g : dao.listarTodos()) {
            cbGrupo.addItem(g);
        }
    }

    private void salvarCurso() {
        try {
            String descricao = txtDescricao.getText().trim();
            Faculdade faculdade = (Faculdade) cbFaculdade.getSelectedItem();
            Grupo grupo = (Grupo) cbGrupo.getSelectedItem();
            Object itemSelecionado = cbRegime.getSelectedItem();

            if (descricao.isEmpty() || faculdade == null || grupo == null || itemSelecionado == null) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos obrigatórios.");
                return;
            }

            char regime = itemSelecionado.toString().charAt(0);
            boolean ativo = chkAtivo.isSelected();

            Curso c = new Curso();
            c.setDescricao(descricao);
            c.setFac(faculdade.getCod());
            c.setGr(grupo.getGr());
            c.setReg(regime);
            c.setAct(ativo);

            CursoDAO dao = new CursoDAO();
            boolean sucesso;

            if (modoEdicao) {
                c.setCod(cursoCodEdicao);
                sucesso = dao.atualizar(c);
            } else {
                sucesso = dao.inserir(c);
            }

            if (sucesso) {
                JOptionPane.showMessageDialog(this,
                        "Curso " + (modoEdicao ? "atualizado" : "cadastrado") + " com sucesso!");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar curso.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }

    private void carregarDados(int codCurso) {
        CursoDAO dao = new CursoDAO();
        Curso curso = dao.buscarPorId(codCurso);

        if (curso != null) {
            txtCod.setText(String.valueOf(curso.getCod()));
            txtDescricao.setText(curso.getDescricao());
            cbRegime.setSelectedItem(String.valueOf(curso.getReg()));
            chkAtivo.setSelected(curso.isAct());

            for (int i = 0; i < cbFaculdade.getItemCount(); i++) {
                if (cbFaculdade.getItemAt(i).getCod().equals(curso.getFac())) {
                    cbFaculdade.setSelectedIndex(i);
                    break;
                }
            }

            for (int i = 0; i < cbGrupo.getItemCount(); i++) {
                if (cbGrupo.getItemAt(i).getGr().equals(curso.getGr())) {
                    cbGrupo.setSelectedIndex(i);
                    break;
                }
            }

        } else {
            JOptionPane.showMessageDialog(this, "Curso não encontrado!");
            dispose();
        }
    }
}

package gui;

import dao.CandidatoDAO;
import dao.CursoDAO;
import entidades.Curso;
import entidades.Candidato;
import util.GeradorPDF;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;
import com.toedter.calendar.JDateChooser;

public class CadastroCandidatoFrame extends JFrame {

    private JTextField txtApelido, txtNome, txtDocId, txtEmail, txtTelefone;
    private JComboBox<String> cbSexo, cbProvNascimento, cbProvReside, cbProvExame, cbTipoDocumento, cbRegime;
    private JComboBox<Curso> cbCursoOpcao1, cbCursoOpcao2;
    // private JSpinner spinnerDataNascimento;
    private JButton btnSalvar, btnCancelar;
    private JDateChooser dateChooser;

    // Paleta de cores estilo AdminLTE
    private final Color corPrimaria = new Color(60, 141, 188); // Azul
    private final Color corFundo = Color.WHITE;
    private final Color corCampo = new Color(249, 249, 249); // Cinza campo
    // private final Color corTexto = new Color(34, 45, 50); // Preto escuro

    public CadastroCandidatoFrame() {
        setTitle("Cadastro de Candidato");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(corFundo);

        JLabel lblTitulo = new JLabel("Cadastro de Candidato", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 26));
        lblTitulo.setForeground(corPrimaria);
        lblTitulo.setBorder(new EmptyBorder(20, 10, 20, 10));
        mainPanel.add(lblTitulo, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(corFundo);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int linha = 0;

        // Apelido e Nome lado a lado
        linha = adicionarLinhaDupla("Apelido:", txtApelido = criarCampoTexto(), "Nome:", txtNome = criarCampoTexto(),
                formPanel, gbc, linha);

        // Tipo de Documento e Número
        linha = adicionarLinhaDupla("Tipo Documento:",
                cbTipoDocumento = criarComboBox(new String[] { "BI", "Carta de Condução", "Passaporte" }),
                "Nº Documento:", txtDocId = criarCampoTexto(), formPanel, gbc, linha);

        // Data de nascimento com spinner
        linha = adicionarLinhaUnica("Data de Nascimento:", dateChooser = new JDateChooser(), formPanel, gbc, linha);

        dateChooser.setDateFormatString("dd/MM/yyyy");

        // Sexo e Email
        linha = adicionarLinhaDupla("Sexo:", cbSexo = criarComboBox(new String[] { "M", "F" }), "Email:",
                txtEmail = criarCampoTexto(), formPanel, gbc, linha);

        // Telefone
        linha = adicionarLinhaUnica("Telefone:", txtTelefone = criarCampoTexto(), formPanel, gbc, linha);

        // Provincia Nascimento e Residencia
        linha = adicionarLinhaDupla("Prov. Nascimento:", cbProvNascimento = criarComboProvincia(), "Prov. Residencia:",
                cbProvReside = criarComboProvincia(), formPanel, gbc, linha);

        // Provincia Exame
        linha = adicionarLinhaUnica("Prov. Exame:", cbProvExame = criarComboProvincia(), formPanel, gbc, linha);

        // Cursos Opcao 1 e Opcao 2
        cbCursoOpcao1 = carregarCursos();
        cbCursoOpcao2 = carregarCursos();
        linha = adicionarLinhaDupla("Curso (Opção 1):", cbCursoOpcao1, "Curso (Opção 2):", cbCursoOpcao2, formPanel,
                gbc, linha);

        // Regime
        linha = adicionarLinhaUnica("Regime:",
                cbRegime = criarComboBox(new String[] { "Diurno", "Pós-Laboral", "Ensino à Distância" }), formPanel,
                gbc, linha);

        JPanel botoesPanel = new JPanel();
        botoesPanel.setBackground(corFundo);
        btnSalvar = criarBotao("Salvar", corPrimaria);
        btnCancelar = criarBotao("Cancelar", Color.GRAY);
        botoesPanel.add(btnSalvar);
        botoesPanel.add(btnCancelar);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(botoesPanel, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> salvarCandidato());
        btnCancelar.addActionListener(e -> dispose());

        add(mainPanel);
    }

    private JTextField criarCampoTexto() {
        JTextField campo = new JTextField(15);
        campo.setBackground(corCampo);
        campo.setBorder(new LineBorder(corPrimaria, 1, true));
        return campo;
    }

    private JComboBox<String> criarComboBox(String[] opcoes) {
        JComboBox<String> combo = new JComboBox<>(opcoes);
        combo.setBackground(corCampo);
        combo.setBorder(new LineBorder(corPrimaria, 1, true));
        return combo;
    }

    private JComboBox<String> criarComboProvincia() {
        return criarComboBox(new String[] { "Maputo", "Gaza", "Inhambane", "Manica", "Sofala", "Tete", "Zambezia",
                "Nampula", "Niassa", "Cabo Delgado" });
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(cor, 1, true));
        btn.setPreferredSize(new Dimension(140, 40));
        return btn;
    }

    private int adicionarLinhaUnica(String label, JComponent campo, JPanel painel, GridBagConstraints gbc,
            int linhaAtual) {
        gbc.gridx = 0;
        gbc.gridy = linhaAtual;
        painel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        painel.add(campo, gbc);
        gbc.gridwidth = 1;
        return linhaAtual + 1;
    }

    private int adicionarLinhaDupla(String label1, JComponent campo1, String label2, JComponent campo2, JPanel painel,
            GridBagConstraints gbc, int linhaAtual) {
        gbc.gridx = 0;
        gbc.gridy = linhaAtual;
        painel.add(new JLabel(label1), gbc);
        gbc.gridx = 1;
        painel.add(campo1, gbc);
        gbc.gridx = 2;
        painel.add(new JLabel(label2), gbc);
        gbc.gridx = 3;
        painel.add(campo2, gbc);
        return linhaAtual + 1;
    }

    private JComboBox<Curso> carregarCursos() {
        CursoDAO dao = new CursoDAO();
        List<Curso> cursos = dao.listarCursosAtivos();
        JComboBox<Curso> combo = new JComboBox<>();
        for (Curso c : cursos) {
            combo.addItem(c);
        }
        combo.setBackground(corCampo);
        combo.setBorder(new LineBorder(corPrimaria, 1, true));
        return combo;
    }

    private boolean validarDocumento(String tipo, String doc) {
        if (tipo.equals("BI")) {
            return Pattern.matches("^[0-9]{12}[A-Z]$", doc);
        } else if (tipo.equals("Carta de Condução")) {
            return Pattern.matches("^[0-9]{10}$", doc);
        } else if (tipo.equals("Passaporte")) {
            return Pattern.matches("^[A-Z0-9]{5,15}$", doc);
        }
        return false;
    }

    private void salvarCandidato() {
        btnSalvar.setEnabled(false); // Desabilita para evitar cliques múltiplos

        SwingWorker<Boolean, Void> worker = new SwingWorker<>() {
            private String mensagemErro = null;

            @Override
            protected Boolean doInBackground() {
                try {
                    Candidato c = new Candidato();
                    c.setApelido(txtApelido.getText());
                    c.setNome(txtNome.getText());
                    String tipoDoc = (String) cbTipoDocumento.getSelectedItem();
                    c.setTipoDocumento(tipoDoc);
                    String docText = txtDocId.getText();

                    if (!validarDocumento(tipoDoc, docText)) {
                        mensagemErro = "O número do documento não está no formato esperado para " + tipoDoc;
                        return false;
                    }
                    c.setDocid(docText);

                    Date dt = dateChooser.getDate();
                    if (dt == null) {
                        mensagemErro = "Por favor, selecione a data de nascimento.";
                        return false;
                    }
                    c.setDataNascimento(dt);

                    c.setSexo(cbSexo.getSelectedItem().toString().charAt(0));
                    c.setEmail(txtEmail.getText());
                    c.setTelefone(txtTelefone.getText());
                    c.setEstadoCivil("");
                    c.setNacionalidade("Moçambique");
                    c.setProvNascimento(cbProvNascimento.getSelectedItem().toString());
                    c.setProvReside(cbProvReside.getSelectedItem().toString());
                    c.setProvExame(cbProvExame.getSelectedItem().toString());

                    Curso opcao1 = (Curso) cbCursoOpcao1.getSelectedItem();
                    Curso opcao2 = (Curso) cbCursoOpcao2.getSelectedItem();
                    c.setCursoOpcao1(opcao1 != null ? opcao1.getCod() : null);
                    c.setCursoOpcao2(opcao2 != null ? opcao2.getCod() : null);

                    String reg = cbRegime.getSelectedItem().toString();
                    if (reg.equals("Diurno"))
                        c.setRegime('D');
                    else if (reg.equals("Pós-Laboral"))
                        c.setRegime('P');
                    else if (reg.equals("Ensino à Distância"))
                        c.setRegime('E');

                    c.setEscolaPreuniversitaria("MP01");

                    CandidatoDAO dao = new CandidatoDAO();
                    boolean sucesso = dao.inserir(c);

                    if (sucesso) {
                        new java.io.File("pdfs").mkdirs();
                        String caminho = "pdfs/" + c.getApelido() + "_" + c.getNome() + ".pdf";
                        String curso = c.getCursoOpcao1() != null ? String.valueOf(c.getCursoOpcao1()) : "N/A";

                        GeradorPDF.gerarFichaCandidato(
                                caminho,
                                c.getNome(),
                                c.getApelido(),
                                c.getEmail(),
                                c.getTelefone(),
                                curso,
                                "N/A",
                                "N/A");
                    }

                    return sucesso;
                } catch (Exception ex) {
                    mensagemErro = "Erro inesperado: " + ex.getMessage();
                    return false;
                }
            }

            @Override
            protected void done() {
                btnSalvar.setEnabled(true);
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(CadastroCandidatoFrame.this, "Candidato cadastrado com sucesso!");
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(CadastroCandidatoFrame.this,
                                mensagemErro != null ? mensagemErro : "Erro ao cadastrar candidato.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(CadastroCandidatoFrame.this, "Erro: " + ex.getMessage());
                }
            }
        };

        worker.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CadastroCandidatoFrame().setVisible(true));
    }
}

package gui;

import dao.CandidatoDAO;
import dao.DisciplinaCursoDAO;
import dao.ProvinciaDAO;
import dao.SalaExameDAO;
import entidades.Candidato;
import entidades.DisciplinaCurso;
import entidades.Provincia;
import entidades.SalaExame;
import util.ExportadorPDF;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import conexao.DBconexao;

public class DistribuirCandidatosFrame extends JFrame {

    private JComboBox<String> comboDisciplina;
    private JComboBox<String> comboProvincia;
    private DefaultTableModel modeloTabela;
    private JTable tabelaDistribSalas;
    private DefaultTableModel modeloDistribSalas;
    private JTable tabelaSalasDisc;
    private DefaultTableModel modeloSalasDisc;
    private JTable tabelaCursos;
    private JTable tabelaResumo;
    private JTable tabelaSalas;
    private DefaultTableModel modeloResumo;
    private static int anoSelecionado;
    private final Color corFundo = Color.decode("#FBF8F6");
    // private final Color corPrimaria = Color.decode("#967BB6");
    private final Color corAcento = Color.decode("#23325A");
    private final Font fonteTitulo = new Font("SansSerif", Font.BOLD, 18);

    public DistribuirCandidatosFrame() {
        setTitle("Distribuir Candidatos por Salas de Exame");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(corFundo);
        setLayout(new BorderLayout());

        // Painel com abas
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(fonteTitulo);

        // Painel superior
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(corFundo);

        JLabel lblDisciplina = new JLabel("Selecione a Disciplina:");
        lblDisciplina.setFont(fonteTitulo);
        lblDisciplina.setForeground(corAcento);

        comboProvincia = new JComboBox<>();
        comboProvincia.setPreferredSize(new Dimension(300, 30));
        carregarProvincias();

        comboDisciplina = new JComboBox<>();
        comboDisciplina.setPreferredSize(new Dimension(300, 30));
        // Carrega as disciplinas no combo
        carregarDisciplinas();

        topPanel.add(new JLabel("Província:"));
        topPanel.add(comboProvincia);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(lblDisciplina);
        topPanel.add(comboDisciplina);

        add(topPanel, BorderLayout.NORTH);

        // Modelo e Tabela de Resumo
        modeloResumo = new DefaultTableModel(
                new Object[] { "Sala", "Capacidade", "Disciplina", "Local", "Nº da Sala", "Total de Candidatos" },
                0);
        tabelaResumo = new JTable(modeloResumo);
        JScrollPane scrollResumo = new JScrollPane(tabelaResumo);
        tabbedPane.addTab("Resumo", scrollResumo); // Adiciona o scrollResumo ao tabbedPane

        // Modelo e Tabela de Cursos (outro componente independente)
        modeloTabela = new DefaultTableModel(
                new Object[] { "Disc.", "Disciplina", "CursoID", "Curso" },
                0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabelaCursos = new JTable(modeloTabela);
        // JScrollPane scrollCursos = new JScrollPane(tabelaCursos);
        // Aqui você pode adicionar `scrollCursos` a outro painel, se necessário

        modeloSalasDisc = new DefaultTableModel(
                new Object[] { "Disciplina", "Código", "Sala", "Nº da Sala", "Local", "Data/Hora" }, 0);
        tabelaSalasDisc = new JTable(modeloSalasDisc);
        tabbedPane.addTab("Salas Ex./Disc.", new JScrollPane(tabelaSalasDisc));

        tabbedPane.addTab("Disc./Curso", new JScrollPane(tabelaCursos));
        modeloDistribSalas = new DefaultTableModel(
                new Object[] { "Candidato ID", "Nome", "Curso", "Disciplina", "Sala", "Local", "Província",
                        "Data Exame" },
                0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        tabelaDistribSalas = new JTable(modeloDistribSalas);
        tabbedPane.addTab("Distrib.p/Salas", new JScrollPane(tabelaDistribSalas));

        tabelaSalas = new JTable(new DefaultTableModel(
                new Object[] { "SalaID", "Nº da Sala", "Local", "Província", "Capacidade", "Util.", "Em Uso" },
                0));

        tabbedPane.addTab("Salas Ex.", new JScrollPane(tabelaSalas));

        tabbedPane.addChangeListener(e -> {
            int abaSelecionada = tabbedPane.getSelectedIndex();
            String titulo = tabbedPane.getTitleAt(abaSelecionada);
            if ("Salas Ex./Disc.".equals(titulo)) {
                carregarSalasPorDisciplina();
            } else if ("Salas Ex.".equals(titulo)) {
                carregarSalas();
            }
        });

        add(tabbedPane, BorderLayout.CENTER);
        // Painel de botões
        JPanel btnPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        btnPanel.setBackground(corFundo);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnDistribuir = criarBotao("Distribuir Candidatos p/Salas Ex.");
        JButton btnResumo = criarBotao("Resumo de Distribuição p/Salas Ex.");
        JButton btnExcluir = criarBotao("Eliminar Distribuição p/Salas Ex.");
        JButton btnExportar = criarBotao("Exportar Distribuição p/Salas Ex.");
        JButton btnAtivarDesativarSala = criarBotao("Ativar/Desativar Sala");
        JButton btnPesquisar = criarBotao("Pesquisar");
        JButton btnLimpar = criarBotao("Limpar Filtro");

        btnDistribuir.addActionListener(e -> distribuirCandidatosAutomaticamente());
        btnResumo.addActionListener(e -> carregarResumoDistribuicao());

        btnExcluir.addActionListener(e -> excluirDistribuicao());
        btnExportar.addActionListener(e -> exportarDistribuicaoParaPDF());
        btnAtivarDesativarSala.addActionListener(e -> ativarDesativarSala());
        btnPesquisar.addActionListener(e -> filtrarSalas());
        btnLimpar.addActionListener(e -> limparFiltros());

        btnPanel.add(btnDistribuir);
        btnPanel.add(btnResumo);
        btnPanel.add(btnExcluir);
        btnPanel.add(btnExportar);
        btnPanel.add(btnAtivarDesativarSala);
        btnPanel.add(btnPesquisar);
        btnPanel.add(btnLimpar);

        add(btnPanel, BorderLayout.EAST);

        carregarCursosDaDisciplina(); // Popula a tabela ao abrir

        // Evento: Atualizar tabela ao trocar disciplina
        comboDisciplina.addActionListener(e -> {
            carregarCursosDaDisciplina();
            carregarSalasPorDisciplina(); // ✅ necessário para atualizar a aba "Salas Ex./Disc."
        });

    }

    private void carregarDisciplinas() {
        comboDisciplina.removeAllItems();
        try (Connection conn = DBconexao.getConnection()) {
            DisciplinaCursoDAO dao = new DisciplinaCursoDAO(conn);
            List<String> disciplinas = dao.listarDisciplinas();
            for (String d : disciplinas) {
                comboDisciplina.addItem(d);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar disciplinas: " + ex.getMessage());
        }
    }

    private void carregarCursosDaDisciplina() {
        modeloTabela.setRowCount(0);
        String disciplinaSelecionada = (String) comboDisciplina.getSelectedItem();
        if (disciplinaSelecionada == null)
            return;

        try (Connection conn = DBconexao.getConnection()) {
            DisciplinaCursoDAO dao = new DisciplinaCursoDAO(conn);
            List<DisciplinaCurso> lista = dao.listarPorDisciplina(disciplinaSelecionada);
            for (DisciplinaCurso dc : lista) {
                modeloTabela.addRow(new Object[] {
                        dc.getDisciplina(),
                        dc.getDesignacao(),
                        dc.getCursoId(),
                        dc.getCursoNome()
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar cursos: " + ex.getMessage());
        }
    }

    private void carregarSalasPorDisciplina() {
        modeloSalasDisc.setRowCount(0);
        String disciplinaSelecionada = (String) comboDisciplina.getSelectedItem();

        if (disciplinaSelecionada == null)
            return;

        try (Connection conn = DBconexao.getConnection()) {
            SalaExameDAO dao = new SalaExameDAO(conn);
            List<Object[]> linhas = dao.listarSalasPorDisciplina(disciplinaSelecionada);
            for (Object[] linha : linhas) {
                modeloSalasDisc.addRow(linha);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar salas por disciplina: " + ex.getMessage());
        }
    }

    private void carregarDistribuicao() {
        modeloDistribSalas.setRowCount(0); // limpa a tabela
        String disciplinaSelecionada = (String) comboDisciplina.getSelectedItem();
        if (disciplinaSelecionada == null)
            return;

        try (Connection conn = DBconexao.getConnection()) {
            CandidatoDAO candidatoDAO = new CandidatoDAO(conn);
            List<Candidato> lista = candidatoDAO.listarDistribuicao(disciplinaSelecionada);

            for (Candidato c : lista) {
                modeloDistribSalas.addRow(new Object[] {
                        c.getCandidatoId(),
                        c.getNome(),
                        c.getCursoNome(),
                        c.getDisciplina(),
                        c.getSala(),
                        c.getLocal(),
                        c.getProv(),
                        c.getDataExame() != null ? c.getDataExame().toString() : ""
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar distribuição: " + ex.getMessage());
        }
    }

    private void exportarDistribuicaoParaPDF() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Salvar Relatório em PDF");
        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            String caminho = fileChooser.getSelectedFile().getAbsolutePath();
            if (!caminho.endsWith(".pdf")) {
                caminho += ".pdf";
            }

            try (Connection conn = DBconexao.getConnection()) {
                SalaExameDAO salaDAO = new SalaExameDAO(conn);
                List<Object[]> resumo = salaDAO.obterResumoDistribuicao();

                ExportadorPDF.gerarRelatorioDistribuicao(resumo, caminho);

                JOptionPane.showMessageDialog(this, "Exportação concluída: " + caminho);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao exportar: " + ex.getMessage());
            }
        }
    }

    private void carregarResumoDistribuicao() {
        modeloResumo.setRowCount(0); // limpa a tabela
        try (Connection conn = DBconexao.getConnection()) {
            SalaExameDAO salaDAO = new SalaExameDAO(conn);
            List<Object[]> resumo = salaDAO.obterResumoDistribuicao();
            System.out.println("Carregando resumo...");
            System.out.println("Total linhas: " + resumo.size());
            for (Object[] linha : resumo) {
                modeloResumo.addRow(linha);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar resumo: " + ex.getMessage());
        }
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(22, 160, 133));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(100, 50));
        btn.setFont(new Font("SansSerif", Font.PLAIN, 9));
        return btn;
    }

    private void carregarProvincias() {
        comboProvincia.removeAllItems();
        try (Connection conn = DBconexao.getConnection()) {
            ProvinciaDAO dao = new ProvinciaDAO(conn);
            List<Provincia> provincias = dao.listarTodas(); // Corrigido: List<Provincia>
            for (Provincia p : provincias) {
                comboProvincia.addItem(p.getNome());
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar províncias: " + ex.getMessage());
        }
    }

    private void ativarDesativarSala() {
        int rowIndex = tabelaSalas.getSelectedRow();
        if (rowIndex == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma sala na tabela para ativar/desativar.");
            return;
        }

        String salaid = tabelaSalas.getValueAt(rowIndex, 0).toString(); // coluna SalaID
        boolean emUsoAtual = (boolean) tabelaSalas.getValueAt(rowIndex,
                tabelaSalas.getColumn("Em Uso").getModelIndex());

        try (Connection conn = DBconexao.getConnection()) {
            SalaExameDAO salaDAO = new SalaExameDAO(conn);
            salaDAO.alterarEstadoUso(salaid, !emUsoAtual); // método novo que vamos criar no DAO
            tabelaSalas.setValueAt(!emUsoAtual, rowIndex, tabelaSalas.getColumn("Em Uso").getModelIndex());
            JOptionPane.showMessageDialog(this, "Estado da sala atualizado com sucesso.");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao atualizar estado da sala: " + ex.getMessage());
        }
    }

    private void filtrarSalas() {
        String provSelecionada = (String) comboProvincia.getSelectedItem();
        String disciplinaSelecionada = (String) comboDisciplina.getSelectedItem();

        try (Connection conn = DBconexao.getConnection()) {
            SalaExameDAO salaDAO = new SalaExameDAO(conn);
            List<SalaExame> salasFiltradas = salaDAO.listarFiltrado(provSelecionada, disciplinaSelecionada);

            atualizarTabelaSalas(salasFiltradas);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao filtrar salas: " + ex.getMessage());
        }
    }

    private void limparFiltros() {
        comboProvincia.setSelectedIndex(-1);
        comboDisciplina.setSelectedIndex(-1);

        try (Connection conn = DBconexao.getConnection()) {
            SalaExameDAO salaDAO = new SalaExameDAO(conn);
            List<SalaExame> todasSalas = salaDAO.listarTodas();

            atualizarTabelaSalas(todasSalas);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao limpar filtros: " + ex.getMessage());
        }
    }

    private void atualizarTabelaSalas(List<SalaExame> salas) {
        DefaultTableModel modelo = (DefaultTableModel) tabelaSalas.getModel();
        modelo.setRowCount(0);
        for (SalaExame sala : salas) {
            modelo.addRow(new Object[] {
                    sala.getSalaid(),
                    sala.getNumSala(), // ordem correta do cabeçalho
                    sala.getLocal(),
                    sala.getProv(),
                    sala.getMaxLg(),
                    sala.getLgUtil(),
                    sala.getEmUso() ? "Sim" : "Não"
            });

        }
    }

    public static void setAnoSelecionado(int ano) {
        anoSelecionado = ano;
    }

    public static int getAnoSelecionado() {
        return anoSelecionado;
    }

    private void excluirDistribuicao() {
        int row = tabelaSalas.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma sala na tabela para excluir a distribuição.");
            return;
        }

        String salaId = (String) tabelaSalas.getValueAt(row, 0); // Ajusta conforme a coluna
        String disciplinaCod = (String) comboDisciplina.getSelectedItem(); // Ajusta conforme a lógica

        int confirm = JOptionPane.showConfirmDialog(this,
                "Tem certeza que deseja excluir a distribuição da sala " + salaId + "?",
                "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DBconexao.getConnection()) {
                SalaExameDAO salaDAO = new SalaExameDAO(conn);
                salaDAO.excluirDistribuicao(salaId, disciplinaCod); // Precisa implementar este método

                JOptionPane.showMessageDialog(this, "Distribuição excluída com sucesso!");
                carregarSalas(); // Atualiza a tabela
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao excluir distribuição: " + ex.getMessage());
            }
        }
    }

    private void carregarSalas() {
        try (Connection conn = DBconexao.getConnection()) {
            SalaExameDAO salaDAO = new SalaExameDAO(conn);
            List<SalaExame> salas = salaDAO.listarTodas(); // Você já tem esse método

            // Limpar tabela antes de preencher
            DefaultTableModel model = (DefaultTableModel) tabelaSalas.getModel();
            model.setRowCount(0);

            // Adicionar linhas à tabela
            for (SalaExame sala : salas) {
                model.addRow(new Object[] {
                        sala.getSalaid(),
                        sala.getNumSala(),
                        sala.getLocal(),
                        sala.getProv(),
                        sala.getMaxLg(),
                        sala.getLgUtil(),
                        sala.getEmUso() ? "Sim" : "Não"
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar salas: " + ex.getMessage());
        }
    }

    private void distribuirCandidatosAutomaticamente() {
        String disciplinaSelecionada = (String) comboDisciplina.getSelectedItem();
        if (disciplinaSelecionada == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma disciplina para continuar.");
            return;
        }

        int ano = anoSelecionado; // pega o ano selecionado na classe

        try (Connection conn = DBconexao.getConnection()) {
            DisciplinaCursoDAO disciplinaDAO = new DisciplinaCursoDAO(conn);

            // Passo 1: Obter o código da disciplina
            String disciplinaCod = disciplinaDAO.obterCodigoDisciplina(disciplinaSelecionada);

            // Passo 2: Obter a data e hora da disciplina
            LocalDateTime dataHoraExame = disciplinaDAO.obterDataHoraDisciplina(disciplinaCod, ano);
            if (dataHoraExame == null) {
                JOptionPane.showMessageDialog(this, "Data e hora não definidas para esta disciplina no ano " + ano);
                return;
            }

            // Passo 3: Buscar todas as salas disponíveis
            SalaExameDAO salaDAO = new SalaExameDAO(conn);
            List<SalaExame> salasDisponiveis = salaDAO.listarTodas();

            // Passo 4: Buscar os cursos relacionados à disciplina
            List<DisciplinaCurso> cursos = disciplinaDAO.listarPorDisciplina(disciplinaSelecionada);

            // Passo 5: Para cada curso da disciplina
            for (DisciplinaCurso curso : cursos) {
                // Buscar candidatos por disciplina e curso (aqui você precisa implementar no
                // CandidatoDAO)
                CandidatoDAO candidatoDAO = new CandidatoDAO();
                List<Candidato> candidatos = candidatoDAO.listarPorDisciplinaCurso(disciplinaCod, curso.getCursoId());

                // Passo 6: Distribuir candidatos para as salas
                int candidatoIndex = 0;
                for (SalaExame sala : salasDisponiveis) {
                    // Verificar conflito de horário
                    boolean conflito = salaDAO.verificarConflitoHorario(sala.getSalaid(), dataHoraExame);
                    if (!conflito && sala.getMaxLg() > 0) {
                        int capacidade = sala.getMaxLg();

                        for (int i = 0; i < capacidade && candidatoIndex < candidatos.size(); i++) {
                            Candidato c = candidatos.get(candidatoIndex);

                            // Atualizar a sala do candidato (ex: UPDATE candidato SET sala = ?)
                            candidatoDAO.atualizarSala(c.getCandidatoId(), sala.getSalaid());

                            candidatoIndex++;
                        }

                        // Se todos os candidatos foram distribuídos, sai do laço
                        if (candidatoIndex >= candidatos.size()) {
                            break;
                        }
                    }
                }
            }

            JOptionPane.showMessageDialog(this, "Distribuição automática concluída com sucesso!");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro na distribuição: " + ex.getMessage());
        }
        carregarDistribuicao();

    }

}

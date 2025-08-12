package gui;

import dao.CandidatoDAO;
import dao.CursoDAO;
import dao.FaculdadeDAO;
import dao.GrupoDAO;
//import dao.OcupacaoSalaDAO;
import entidades.Candidato;
import entidades.Curso;
import entidades.Faculdade;
import entidades.Grupo;
//import entidades.OcupacaoSala;
//import util.DistribuidorDeCandidatos;
//import conexao.DBconexao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
//import java.sql.Connection;
//import java.sql.SQLException;
import java.util.List;

public class AdminFrame extends JFrame {

    private JTabbedPane tabbedPane;
    //private JButton btnDistribuir;

    private Color corFundo = Color.decode("#FBF8F6");
    private Color corAcento = Color.decode("#23325A");
    private Color corPrimaria = Color.decode("#967BB6");
    private Font fonteTitulo = new Font("SansSerif", Font.BOLD, 18);

    private DefaultTableModel modeloCandidatos;
    private DefaultTableModel modeloCursos;
    private DefaultTableModel modeloGrupos;

    public AdminFrame() {
        setTitle("Admin - Gerenciamento Geral");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.PLAIN, 14));

        // Menu suspenso
        JButton btnMenuTabelas = criarBotao("Tabelas Básicas ▼");
        JButton btnMenuCandidatos = criarBotao("Candidatos ▼");
        btnMenuTabelas.setFocusPainted(false);
        btnMenuCandidatos.setFocusPainted(false);

        // Menu Tabelas
        JPopupMenu menuTabelas = new JPopupMenu();

        JMenuItem itemAno = new JMenuItem("Seleção do Ano Pretendido",
                new ImageIcon(getClass().getResource("/icons/ano.png")));
        JMenuItem itemT1 = new JMenuItem("T1 - Tabelas Básicas",
                new ImageIcon(getClass().getResource("/icons/tabela.png")));
        JMenuItem itemT2 = new JMenuItem("T2 - Operadores e Acessos",
                new ImageIcon(getClass().getResource("/icons/usuarios.png")));
        JMenuItem itemInfoApp = new JMenuItem("Informação s/Aplicação",
                new ImageIcon(getClass().getResource("/icons/info_app.png")));
        JMenuItem itemInfoDB = new JMenuItem("Informação s/B.Dados",
                new ImageIcon(getClass().getResource("/icons/info_db.png")));

        // Menu Candidatos
        JPopupMenu menuCandidatos = new JPopupMenu();

        JMenuItem itemD1 = new JMenuItem("D1 - Importar e Validar Candidatos",
                new ImageIcon(getClass().getResource("/icons/importar.png")));
        JMenuItem itemD2 = new JMenuItem("D2 - Fichas de Candidatos",
                new ImageIcon(getClass().getResource("/icons/fichas.png")));
        JMenuItem itemD3 = new JMenuItem("D3 - Lista de Candidatos",
                new ImageIcon(getClass().getResource("/icons/lista.png")));
        JMenuItem itemD4 = new JMenuItem("D4 - Distribuir p/Salas",
                new ImageIcon(getClass().getResource("/icons/distribuir.png")));
        JMenuItem itemD5 = new JMenuItem("D5 - Registar Opções e Disciplinas",
                new ImageIcon(getClass().getResource("/icons/registar.png")));

        // Adicionando itens ao menu Tabelas
        menuTabelas.add(itemAno);
        menuTabelas.add(itemT1);
        menuTabelas.add(itemT2);
        menuTabelas.addSeparator();
        menuTabelas.add(itemInfoApp);
        menuTabelas.add(itemInfoDB);

        // Adicionando itens ao menu Candidatos
        menuCandidatos.add(itemD1);
        menuCandidatos.add(itemD2);
        menuCandidatos.add(itemD3);
        menuCandidatos.add(itemD4);
        menuCandidatos.add(itemD5);

        // Ações dos itens
        itemT1.addActionListener(e -> {
            PainelTabelasBasicas painel = new PainelTabelasBasicas();
            JFrame frame = new JFrame("Tabelas Básicas");
            frame.setContentPane(painel);
            frame.setSize(900, 500);
            frame.setLocationRelativeTo(this);
            frame.setVisible(true);
        });

        itemD4.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(null, "Digite o ano pretendido:");

            if (input != null && !input.trim().isEmpty()) {
                try {
                    int ano = Integer.parseInt(input.trim());
                    DistribuirCandidatosFrame.setAnoSelecionado(ano);
                    System.out.println("-> Antes de criar a tela");

                    DistribuirCandidatosFrame tela = new DistribuirCandidatosFrame();

                    System.out.println("-> Depois de criar a tela");
                    tela.setVisible(true);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Por favor, digite um ano válido (somente números).", "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Botões para mostrar o menu
        btnMenuTabelas.addActionListener(e -> menuTabelas.show(btnMenuTabelas, 0, btnMenuTabelas.getHeight()));
        btnMenuCandidatos
                .addActionListener(e -> menuCandidatos.show(btnMenuCandidatos, 0, btnMenuCandidatos.getHeight()));

        // Painel Topo
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(corFundo);
        topPanel.add(btnMenuTabelas);
        topPanel.add(btnMenuCandidatos);
        add(topPanel, BorderLayout.NORTH);

        // Abas
        tabbedPane.addTab("Candidatos", criarAbaCandidatos());
        tabbedPane.addTab("Cursos", criarAbaCursos());
        tabbedPane.addTab("Faculdades", criarAbaFaculdades());
        tabbedPane.addTab("Grupos", criarAbaGrupos());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel criarAbaCandidatos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        JLabel lblTitulo = new JLabel("Gerenciamento de Candidatos");
        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(corAcento);

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(corFundo);
        titlePanel.add(lblTitulo);
        panel.add(titlePanel, BorderLayout.NORTH);

        modeloCandidatos = new DefaultTableModel(
                new Object[] { "ID", "Apelido", "Nome", "Email", "Telefone", "Sala" }, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable table = new JTable(modeloCandidatos);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(corFundo);

       
        panel.add(btnPanel, BorderLayout.SOUTH);

        carregarCandidatos();
        return panel;
    }

    private void carregarCandidatos() {
        modeloCandidatos.setRowCount(0);
        new SwingWorker<Void, Candidato>() {
            @Override
            protected Void doInBackground() {
                try {
                    CandidatoDAO dao = new CandidatoDAO();
                    for (Candidato c : dao.listarTodos()) {
                        publish(c);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(AdminFrame.this,
                            "Erro ao carregar candidatos: " + ex.getMessage());
                }
                return null;
            }

            @Override
            protected void process(List<Candidato> lista) {
                for (Candidato c : lista) {
                    modeloCandidatos.addRow(new Object[] {
                            c.getCandidatoId(), c.getApelido(), c.getNome(), c.getEmail(),
                            c.getTelefone(), c.getSala() != null ? c.getSala() : "Não atribuída"
                    });
                }
            }
        }.execute();
    }

    private JPanel criarAbaCursos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        JLabel lblTitulo = new JLabel("Gerenciamento de Cursos");
        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(corAcento);

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(corFundo);
        titlePanel.add(lblTitulo);
        panel.add(titlePanel, BorderLayout.NORTH);

        modeloCursos = new DefaultTableModel(
                new Object[] { "Cod", "Descrição", "Regime", "Fac", "Grupo" }, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable table = new JTable(modeloCursos);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(corFundo);

        JButton btnAdd = criarBotao("Adicionar");
        JButton btnEdit = criarBotao("Editar");
        JButton btnDelete = criarBotao("Excluir");
        JButton btnRefresh = criarBotao("Atualizar");

        CursoDAO cursoDAO = new CursoDAO();

        btnAdd.addActionListener(e -> {
            CadastroCursoFrame frame = new CadastroCursoFrame();
            frame.setVisible(true);
            frame.addWindowListener(new java.awt.event.WindowAdapter() {
                public void windowClosed(java.awt.event.WindowEvent e) {
                    carregarCursos();
                }
            });
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int cod = (int) modeloCursos.getValueAt(row, 0);
                CadastroCursoFrame frame = new CadastroCursoFrame(cod);
                frame.setVisible(true);
                frame.addWindowListener(new java.awt.event.WindowAdapter() {
                    public void windowClosed(java.awt.event.WindowEvent e) {
                        carregarCursos();
                    }
                });
            } else {
                JOptionPane.showMessageDialog(panel, "Selecione um curso para editar.");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int cod = (int) modeloCursos.getValueAt(row, 0);
                int confirm = JOptionPane.showConfirmDialog(panel, "Deseja excluir o curso selecionado?");
                if (confirm == JOptionPane.YES_OPTION) {
                    if (cursoDAO.excluir(cod)) {
                        JOptionPane.showMessageDialog(panel, "Curso excluído com sucesso.");
                        carregarCursos();
                    } else {
                        JOptionPane.showMessageDialog(panel, "Erro ao excluir o curso.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Selecione um curso para excluir.");
            }
        });

        btnRefresh.addActionListener(e -> carregarCursos());
        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnRefresh);

        panel.add(btnPanel, BorderLayout.SOUTH);
        carregarCursos();
        return panel;
    }

    private void carregarCursos() {
        modeloCursos.setRowCount(0);
        new SwingWorker<Void, Curso>() {
            protected Void doInBackground() {
                CursoDAO dao = new CursoDAO();
                for (Curso c : dao.listarTodos()) {
                    publish(c);
                }
                return null;
            }

            protected void process(List<Curso> lista) {
                for (Curso c : lista) {
                    modeloCursos.addRow(new Object[] {
                            c.getCod(), c.getDescricao(), c.getReg(), c.getFac(), c.getGr()
                    });
                }
            }
        }.execute();
    }

    private JPanel criarAbaFaculdades() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        JLabel lblTitulo = new JLabel("Gerenciamento de Faculdades");
        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(corAcento);

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(corFundo);
        titlePanel.add(lblTitulo);
        panel.add(titlePanel, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel(new Object[] { "Código", "Designação", "Abrev." }, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(corFundo);

        JButton btnAdd = criarBotao("Adicionar");
        JButton btnEdit = criarBotao("Editar");
        JButton btnDelete = criarBotao("Excluir");
        JButton btnRefresh = criarBotao("Atualizar");

        FaculdadeDAO dao = new FaculdadeDAO();

        btnAdd.addActionListener(e -> {
            CadastroFaculdadeFrame frm = new CadastroFaculdadeFrame();
            frm.setVisible(true);
            frm.addWindowListener(new java.awt.event.WindowAdapter() {
                public void windowClosed(java.awt.event.WindowEvent e) {
                    carregarFaculdades(model);
                }
            });
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String cod = (String) model.getValueAt(row, 0);
                CadastroFaculdadeFrame frm = new CadastroFaculdadeFrame(cod);
                frm.setVisible(true);
                frm.addWindowListener(new java.awt.event.WindowAdapter() {
                    public void windowClosed(java.awt.event.WindowEvent e) {
                        carregarFaculdades(model);
                    }
                });
            } else {
                JOptionPane.showMessageDialog(panel, "Selecione uma faculdade para editar.");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String cod = (String) model.getValueAt(row, 0);
                int confirm = JOptionPane.showConfirmDialog(panel, "Deseja excluir a faculdade selecionada?");
                if (confirm == JOptionPane.YES_OPTION) {
                    if (dao.excluir(cod)) {
                        JOptionPane.showMessageDialog(panel, "Faculdade excluída com sucesso.");
                        carregarFaculdades(model);
                    } else {
                        JOptionPane.showMessageDialog(panel, "Erro ao excluir a faculdade.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Selecione uma faculdade para excluir.");
            }
        });

        btnRefresh.addActionListener(e -> carregarFaculdades(model));
        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnRefresh);

        panel.add(btnPanel, BorderLayout.SOUTH);
        carregarFaculdades(model);
        return panel;
    }

    private void carregarFaculdades(DefaultTableModel model) {
        model.setRowCount(0);
        new SwingWorker<Void, Faculdade>() {
            protected Void doInBackground() {
                FaculdadeDAO dao = new FaculdadeDAO();
                for (Faculdade f : dao.listarTodos()) {
                    publish(f);
                }
                return null;
            }

            protected void process(List<Faculdade> lista) {
                for (Faculdade f : lista) {
                    model.addRow(new Object[] { f.getCod(), f.getDesignacao(), f.getAbrev() });
                }
            }
        }.execute();
    }

    private JPanel criarAbaGrupos() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        JLabel lblTitulo = new JLabel("Gerenciamento de Grupos");
        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(corAcento);

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(corFundo);
        titlePanel.add(lblTitulo);
        panel.add(titlePanel, BorderLayout.NORTH);

        modeloGrupos = new DefaultTableModel(new Object[] { "Código", "Grupo", "Designação" }, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable table = new JTable(modeloGrupos);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(corFundo);

        JButton btnAdd = criarBotao("Adicionar");
        JButton btnEdit = criarBotao("Editar");
        JButton btnDelete = criarBotao("Excluir");
        JButton btnRefresh = criarBotao("Atualizar");

        GrupoDAO dao = new GrupoDAO();

        btnAdd.addActionListener(e -> {
            CadastroGrupoFrame frm = new CadastroGrupoFrame();
            frm.setVisible(true);
            frm.addWindowListener(new java.awt.event.WindowAdapter() {
                public void windowClosed(java.awt.event.WindowEvent e) {
                    carregarGrupos();
                }
            });
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String cod = (String) modeloGrupos.getValueAt(row, 0);
                CadastroGrupoFrame frm = new CadastroGrupoFrame(cod);
                frm.setVisible(true);
                frm.addWindowListener(new java.awt.event.WindowAdapter() {
                    public void windowClosed(java.awt.event.WindowEvent e) {
                        carregarGrupos();
                    }
                });
            } else {
                JOptionPane.showMessageDialog(panel, "Selecione um grupo para editar.");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String cod = (String) modeloGrupos.getValueAt(row, 0);
                int confirm = JOptionPane.showConfirmDialog(panel, "Deseja excluir o grupo selecionado?");
                if (confirm == JOptionPane.YES_OPTION) {
                    if (dao.excluir(cod)) {
                        JOptionPane.showMessageDialog(panel, "Grupo excluído com sucesso.");
                        carregarGrupos();
                    } else {
                        JOptionPane.showMessageDialog(panel, "Erro ao excluir o grupo.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Selecione um grupo para excluir.");
            }
        });

        btnRefresh.addActionListener(e -> carregarGrupos());
        btnPanel.add(btnAdd);
        btnPanel.add(btnEdit);
        btnPanel.add(btnDelete);
        btnPanel.add(btnRefresh);

        panel.add(btnPanel, BorderLayout.SOUTH);
        carregarGrupos();
        return panel;
    }

    private void carregarGrupos() {
        modeloGrupos.setRowCount(0);
        new SwingWorker<Void, Grupo>() {
            protected Void doInBackground() {
                GrupoDAO dao = new GrupoDAO();
                for (Grupo g : dao.listarTodos()) {
                    publish(g);
                }
                return null;
            }

            protected void process(List<Grupo> grupos) {
                for (Grupo g : grupos) {
                    modeloGrupos.addRow(new Object[] { g.getCod(), g.getGr(), g.getDesignacao() });
                }
            }
        }.execute();
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(corPrimaria);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 35));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminFrame().setVisible(true));
    }
}

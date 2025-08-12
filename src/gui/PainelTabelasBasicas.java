package gui;

//import conexao.DBconexao;
import dao.*;
import entidades.LocalSala;
import entidades.Provincia;
//import entidades.*;
import entidades.SalaExame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import conexao.DBconexao;
import java.awt.*;

public class PainelTabelasBasicas extends JPanel {

    private JTabbedPane abas;

    private Font fonteTitulo = new Font("SansSerif", Font.BOLD, 16);
    private Color corFundo = Color.decode("#FBF8F6");
    private Color corAcento = Color.decode("#23325A");
    private Color corPrimaria = Color.decode("#967BB6");

    public PainelTabelasBasicas() {
        setLayout(new BorderLayout());
        setBackground(corFundo);

        abas = new JTabbedPane();
        abas.setFont(new Font("SansSerif", Font.PLAIN, 14));

        abas.addTab("Províncias", criarAbaProvincias());
        abas.addTab("Esc. PUni", criarAbaEscolasPreunivers()); // já feito
        abas.addTab("Esc. Cand", criarAbaSimples("Código", "Designação", "Província", "Localidade"));
        abas.addTab("Disciplinas/Formação", criarAbaSimples("Código", "Nome da Disciplina", "Grupo", "Área"));
        abas.addTab("Delegações", criarAbaSimples("Código", "Designação", "Província"));
        abas.addTab("Cursos", criarAbaSimples("Código", "Curso", "Grupo"));
        abas.addTab("Cursos p/Delegações", criarAbaSimples("Curso", "Delegação", "Turno"));
        abas.addTab("Loc. Sal. Ex.", criarAbaLocaisSala());
        abas.addTab("Salas Ex.", criarAbaSalasEx());
        add(abas, BorderLayout.CENTER);
    }

    private JPanel criarAbaSimples(String... colunas) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        // Título
        JLabel titulo = new JLabel("Tabela: " + String.join(", ", colunas));
        titulo.setFont(fonteTitulo);
        titulo.setForeground(corAcento);

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.setBackground(corFundo);
        topo.add(titulo);

        panel.add(topo, BorderLayout.NORTH);

        // Tabela
        DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        panel.add(scroll, BorderLayout.CENTER);

        // Botões
        JPanel botoes = new JPanel();
        botoes.setBackground(corFundo);

        JButton btnAdd = criarBotao("Adicionar");
        JButton btnEdit = criarBotao("Editar");
        JButton btnDelete = criarBotao("Excluir");
        JButton btnRefresh = criarBotao("Atualizar");

        botoes.add(btnAdd);
        botoes.add(btnEdit);
        botoes.add(btnDelete);
        botoes.add(btnRefresh);

        panel.add(botoes, BorderLayout.SOUTH);

        return panel;
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(corPrimaria);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 35));
        return btn;
    }

    private JPanel criarAbaEscolasPreunivers() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        JLabel titulo = new JLabel("Gerenciar Escolas Preuniversitárias");
        titulo.setFont(fonteTitulo);
        titulo.setForeground(corAcento);

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.setBackground(corFundo);
        topo.add(titulo);

        panel.add(topo, BorderLayout.NORTH);

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[] { "Código", "Designação", "Província", "Localidade" }, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.setBackground(corFundo);

        JButton btnAdd = criarBotao("Adicionar");
        JButton btnEdit = criarBotao("Editar");
        JButton btnDelete = criarBotao("Excluir");
        JButton btnRefresh = criarBotao("Atualizar");

        // ⚙️ Evento do botão Atualizar
        btnRefresh.addActionListener(e -> carregarEscolasPreuniversitarias(modelo));

        botoes.add(btnAdd);
        botoes.add(btnEdit);
        botoes.add(btnDelete);
        botoes.add(btnRefresh);

        panel.add(botoes, BorderLayout.SOUTH);

        // Carregar dados ao iniciar
        carregarEscolasPreuniversitarias(modelo);

        return panel;
    }

    private void carregarEscolasPreuniversitarias(DefaultTableModel modelo) {
        modelo.setRowCount(0); // Limpa a tabela

        try {
            EscolasPreuniversDAO dao = new EscolasPreuniversDAO(conexao.DBconexao.getConnection());
            for (entidades.EscolasPreunivers e : dao.listarTodos()) {
                modelo.addRow(new Object[] {
                        e.getCod(),
                        e.getDesignacao(),
                        e.getProvincia(),
                        e.getLocalidade()
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao carregar escolas preuniversitárias.");
        }
    }

    private JPanel criarAbaSalasEx() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        JLabel titulo = new JLabel("Tabela: Código, Designação, Província, Capacidade, Localização");
        titulo.setFont(fonteTitulo);
        titulo.setForeground(corAcento);

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.setBackground(corFundo);
        topo.add(titulo);
        panel.add(topo, BorderLayout.NORTH);

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[] {
                        "SalaID", "Local", "Nº Sala", "Província",
                        "Pri", "Ord", "Máx. Lg", "Lg. Util", "Nº Vig", "Em Uso"
                }, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        panel.add(scroll, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.setBackground(corFundo);

        JButton btnAdd = criarBotao("Adicionar");
        JButton btnEdit = criarBotao("Editar");
        JButton btnDelete = criarBotao("Excluir");
        JButton btnRefresh = criarBotao("Atualizar");

        // ✅ Ação do botão "Adicionar"
        btnAdd.addActionListener(e -> {
            frmCadastroSala frm = new frmCadastroSala(
                    SwingUtilities.getWindowAncestor(panel) instanceof JFrame
                            ? (JFrame) SwingUtilities.getWindowAncestor(panel)
                            : null);
            frm.setVisible(true);
            carregarSalasExame(modelo); // Atualiza a tabela após fechar
        });

        btnRefresh.addActionListener(e -> carregarSalasExame(modelo));

        botoes.add(btnAdd);
        botoes.add(btnEdit);
        botoes.add(btnDelete);
        botoes.add(btnRefresh);
        panel.add(botoes, BorderLayout.SOUTH);

        // Carrega dados ao iniciar
        carregarSalasExame(modelo);

        return panel;
    }

    private void carregarSalasExame(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        try {
            SalaExameDAO dao = new SalaExameDAO(DBconexao.getConnection());
            for (SalaExame s : dao.listarTodas()) {
                modelo.addRow(new Object[] {
                        s.getSalaid(),
                        s.getLocal(),
                        s.getNumSala(),
                        s.getProv(),
                        s.getPri(),
                        s.getOrd(),
                        s.getMaxLg(),
                        s.getLgUtil(),
                        s.getNumVig(),
                        s.getEmUso() != null && s.getEmUso() ? "✔" : "✘"
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao carregar salas de exame.");
        }
    }

    private JPanel criarAbaProvincias() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        JLabel titulo = new JLabel("Tabela de Províncias: ID, Nome e Código Numérico");
        titulo.setFont(fonteTitulo);
        titulo.setForeground(corAcento);

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.setBackground(corFundo);
        topo.add(titulo);
        panel.add(topo, BorderLayout.NORTH);

        // Modelo da tabela com 3 colunas
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[] { "ID", "Nome", "Código Numérico" }, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        panel.add(scroll, BorderLayout.CENTER);

        // Botão Atualizar
        JButton btnAtualizar = criarBotao("Atualizar");
        btnAtualizar.addActionListener(e -> carregarProvincias(modelo));

        JPanel botoes = new JPanel();
        botoes.setBackground(corFundo);
        botoes.add(btnAtualizar);
        panel.add(botoes, BorderLayout.SOUTH);

        // Carregar ao abrir
        carregarProvincias(modelo);

        return panel;
    }

    private void carregarProvincias(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        try {
            ProvinciaDAO dao = new ProvinciaDAO(DBconexao.getConnection());
            for (Provincia p : dao.listarTodas()) {
                modelo.addRow(new Object[] {
                        p.getProvinciaId(),
                        p.getNome(),
                        p.getProvinciaIdNovo()
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao carregar províncias.");
        }
    }

    private JPanel criarAbaLocaisSala() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(corFundo);

        JLabel titulo = new JLabel("Tabela de Locais de Sala: Código, Designação, Abrev., Endereço");
        titulo.setFont(fonteTitulo);
        titulo.setForeground(corAcento);

        JPanel topo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topo.setBackground(corFundo);
        topo.add(titulo);
        panel.add(topo, BorderLayout.NORTH);

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[] { "Código", "Designação", "Abrev.", "Endereço" }, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        panel.add(scroll, BorderLayout.CENTER);

        JButton btnAdd = criarBotao("Adicionar");
        JButton btnEdit = criarBotao("Editar");
        JButton btnDelete = criarBotao("Excluir");
        JButton btnRefresh = criarBotao("Atualizar");

        btnAdd.addActionListener(e -> {
            frmCadastroLocalSala form = new frmCadastroLocalSala(null);
            form.setVisible(true);
            carregarLocaisSalas(modelo);
        });

        btnEdit.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row >= 0) {
                LocalSala l = new LocalSala();
                l.setCod(modelo.getValueAt(row, 0).toString());
                l.setDesignacao(modelo.getValueAt(row, 1).toString());
                l.setAbrev(modelo.getValueAt(row, 2).toString());
                l.setEndereco(modelo.getValueAt(row, 3).toString());

                frmCadastroLocalSala form = new frmCadastroLocalSala(null, l);
                form.setVisible(true);
                carregarLocaisSalas(modelo);
            } else {
                JOptionPane.showMessageDialog(panel, "Selecione uma linha para editar.");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row >= 0) {
                String cod = modelo.getValueAt(row, 0).toString();
                int opcao = JOptionPane.showConfirmDialog(panel, "Deseja remover o local " + cod + "?",
                        "Confirmação", JOptionPane.YES_NO_OPTION);
                if (opcao == JOptionPane.YES_OPTION) {
                    try {
                        LocalSalaDAO dao = new LocalSalaDAO(DBconexao.getConnection());
                        dao.excluir(cod);
                        carregarLocaisSalas(modelo);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(panel, "Erro ao excluir local.");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(panel, "Selecione uma linha para excluir.");
            }
        });

        btnRefresh.addActionListener(e -> carregarLocaisSalas(modelo));

        JPanel botoes = new JPanel();
        botoes.setBackground(corFundo);
        botoes.add(btnAdd);
        botoes.add(btnEdit);
        botoes.add(btnDelete);
        botoes.add(btnRefresh);
        panel.add(botoes, BorderLayout.SOUTH);

        // Carregar ao iniciar
        carregarLocaisSalas(modelo);

        return panel;
    }

    private void carregarLocaisSalas(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        try {
            LocalSalaDAO dao = new LocalSalaDAO(DBconexao.getConnection());
            for (LocalSala l : dao.listarTodos()) {
                modelo.addRow(new Object[] {
                        l.getCod(),
                        l.getDesignacao(),
                        l.getAbrev(),
                        l.getEndereco()
                });
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao carregar locais de sala.");
        }
    }

}

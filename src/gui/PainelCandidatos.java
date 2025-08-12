package gui;

import dao.CandidatoDAO;
import dao.OcupacaoSalaDAO;
import entidades.Candidato;
import entidades.OcupacaoSala;
import util.DistribuidorDeCandidatos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.util.List;
import conexao.DBconexao;

public class PainelCandidatos extends JPanel {

    private final Color corFundo = Color.decode("#FBF8F6");
    private final Color corAcento = Color.decode("#23325A");
    private final Font fonteTitulo = new Font("SansSerif", Font.BOLD, 18);
    private DefaultTableModel modeloCandidatos;
    private JTable tabela;

    public PainelCandidatos() {
        setLayout(new BorderLayout());
        setBackground(corFundo);

        JLabel lblTitulo = new JLabel("Distribuição de Candidatos");
        lblTitulo.setFont(fonteTitulo);
        lblTitulo.setForeground(corAcento);

        JPanel tituloPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tituloPanel.setBackground(corFundo);
        tituloPanel.add(lblTitulo);

        add(tituloPanel, BorderLayout.NORTH);

        modeloCandidatos = new DefaultTableModel(
                new Object[]{"ID", "Apelido", "Nome", "Sala"}, 0
        ) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        tabela = new JTable(modeloCandidatos);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(corFundo);

        JButton btnDistribuir = criarBotao("Distribuir Candidatos");
        JButton btnAtualizar = criarBotao("Atualizar Lista");

        btnDistribuir.addActionListener(e -> distribuirCandidatos());
        btnAtualizar.addActionListener(e -> carregarCandidatos());

        btnPanel.add(btnDistribuir);
        btnPanel.add(btnAtualizar);

        add(btnPanel, BorderLayout.SOUTH);

        carregarCandidatos();
    }

    private void carregarCandidatos() {
        modeloCandidatos.setRowCount(0);
        SwingWorker<Void, Candidato> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                CandidatoDAO dao = new CandidatoDAO();
                for (Candidato c : dao.listarTodos()) {
                    publish(c);
                }
                return null;
            }

            @Override
            protected void process(List<Candidato> candidatos) {
                for (Candidato c : candidatos) {
                    modeloCandidatos.addRow(new Object[]{
                            c.getCandidatoId(),
                            c.getApelido(),
                            c.getNome(),
                            c.getSala() != null ? c.getSala() : "Não atribuída"
                    });
                }
            }
        };
        worker.execute();
    }

    private void distribuirCandidatos() {
        try {
            List<Candidato> listaCandidatos = new CandidatoDAO().listarTodos();
            List<OcupacaoSala> listaSalas;

            try (Connection conn = DBconexao.getConnection()) {
                OcupacaoSalaDAO daoSala = new OcupacaoSalaDAO(conn);
                listaSalas = daoSala.listarTodas();
            }

            if (listaSalas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nenhuma sala disponível.");
                return;
            }

            DistribuidorDeCandidatos distribuidor = new DistribuidorDeCandidatos(listaSalas, listaCandidatos);
            distribuidor.distribuir();

            CandidatoDAO dao = new CandidatoDAO();
            for (Candidato c : listaCandidatos) {
                if (c.getSala() != null) {
                    dao.atualizarSala(c.getCandidatoId(), c.getSala());
                }
            }

            carregarCandidatos();
            JOptionPane.showMessageDialog(this, "Distribuição concluída!");

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao distribuir candidatos: " + ex.getMessage());
        }
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setBackground(new Color(0x967BB6));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(150, 35));
        return btn;
    }
}

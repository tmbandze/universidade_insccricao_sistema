package util;

import dao.CandidatoDAO;
import entidades.Candidato;
import entidades.OcupacaoSala;

import javax.swing.*;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class DistribuidorDeCandidatos {

    private List<OcupacaoSala> salasDisponiveis;
    private List<Candidato> candidatos;
    private CandidatoDAO candidatoDAO;

    public DistribuidorDeCandidatos(List<OcupacaoSala> salasDisponiveis, List<Candidato> candidatos) {
        this.salasDisponiveis = salasDisponiveis;
        this.candidatos = candidatos;
        try {
            this.candidatoDAO = new CandidatoDAO();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao conectar ao banco de dados: " + e.getMessage());
        }

    }

    public void distribuir() {
        if (salasDisponiveis == null || candidatos == null) {
            JOptionPane.showMessageDialog(null, "Listas de salas ou candidatos não foram fornecidas.");
            return;
        }

        for (Candidato candidato : candidatos) {
            // Tenta encontrar sala com mesma província
            List<OcupacaoSala> salasCompatíveis = salasDisponiveis.stream()
                    .filter(s -> s.getProv().equalsIgnoreCase(candidato.getProv())
                            && s.getLgUtil() < s.getMaxLg())
                    .sorted((s1, s2) -> {
                        int p = Integer.compare(s1.getPri(), s2.getPri());
                        return (p != 0) ? p : Integer.compare(s1.getOrd(), s2.getOrd());
                    })
                    .collect(Collectors.toList());

            boolean alocado = false;

            for (OcupacaoSala sala : salasCompatíveis) {
                if (sala.getLgUtil() < sala.getMaxLg()) {
                    sala.setLgUtil(sala.getLgUtil() + 1);
                    candidato.setSala(sala.getSalaid());
                    try {
                        candidatoDAO.atualizarSala(candidato.getCandidatoId(), sala.getSalaid());
                    } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(null,
                                "Erro ao atualizar sala para candidato ID " + candidato.getCandidatoId());
                    }

                    alocado = true;
                    break;
                }
            }

            // Se não encontrou por província, tenta em qualquer sala com vagas
            if (!alocado) {
                for (OcupacaoSala sala : salasDisponiveis) {
                    if (sala.getLgUtil() < sala.getMaxLg()) {
                        sala.setLgUtil(sala.getLgUtil() + 1);
                        candidato.setSala(sala.getSalaid());
                        try {
                            candidatoDAO.atualizarSala(candidato.getCandidatoId(), sala.getSalaid());
                        } catch (SQLException e) {
                            e.printStackTrace();
                            JOptionPane.showMessageDialog(null,
                                    "Erro ao atualizar sala para candidato ID " + candidato.getCandidatoId());
                        }

                        break;
                    }
                }
            }
        }

        JOptionPane.showMessageDialog(null, "Distribuição concluída com sucesso!");
    }
}

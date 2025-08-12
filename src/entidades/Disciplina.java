package entidades;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Disciplina implements Serializable {
    private static final long serialVersionUID = 1L;

    private String cod;
    private String designacao;
    private LocalDate data;
    private LocalTime horaInicio;
    private LocalTime horaEntrada;
    private short ordem;
    private String subj;

    // Getters e Setters
    public String getCod() { return cod; }
    public void setCod(String cod) { this.cod = cod; }

    public String getDesignacao() { return designacao; }
    public void setDesignacao(String designacao) { this.designacao = designacao; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    public LocalTime getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(LocalTime horaEntrada) { this.horaEntrada = horaEntrada; }

    public short getOrdem() { return ordem; }
    public void setOrdem(short ordem) { this.ordem = ordem; }

    public String getSubj() { return subj; }
    public void setSubj(String subj) { this.subj = subj; }

    @Override
    public String toString() {
        return designacao + " (" + cod + ")";
    }
}

package entidades;

import java.io.Serializable;

public class OcupacaoSala implements Serializable {
    private static final long serialVersionUID = 1L;

    private String salaid;
    private String local;
    private String numSala;
    private String prov;
    private int pri;         // Prioridade
    private int ord;         // Ordem
    private int maxLg;       // Lotação máxima
    private int lgUtil;      // Lugares já ocupados
    private int numVig;      // Número de vigilantes
    private boolean emUso;   // Se já está sendo usada

    // Getters e Setters
    public String getSalaid() {
        return salaid;
    }

    public void setSalaid(String salaid) {
        this.salaid = salaid;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getNumSala() {
        return numSala;
    }

    public void setNumSala(String numSala) {
        this.numSala = numSala;
    }

    public String getProv() {
        return prov;
    }

    public void setProv(String prov) {
        this.prov = prov;
    }

    public int getPri() {
        return pri;
    }

    public void setPri(int pri) {
        this.pri = pri;
    }

    public int getOrd() {
        return ord;
    }

    public void setOrd(int ord) {
        this.ord = ord;
    }

    public int getMaxLg() {
        return maxLg;
    }

    public void setMaxLg(int maxLg) {
        this.maxLg = maxLg;
    }

    public int getLgUtil() {
        return lgUtil;
    }

    public void setLgUtil(int lgUtil) {
        this.lgUtil = lgUtil;
    }

    public int getNumVig() {
        return numVig;
    }

    public void setNumVig(int numVig) {
        this.numVig = numVig;
    }

    public boolean isEmUso() {
        return emUso;
    }

    public void setEmUso(boolean emUso) {
        this.emUso = emUso;
    }

    @Override
    public String toString() {
        return local + " - Sala " + numSala + " (Capacidade: " + maxLg + ")";
    }
}

package entidades;

public class Curso {
    private int seq;
    private int cod;
    private boolean act;
    private String descricao;
    private char reg; // 'D', 'E' ou 'P'
    private String fac; // Código da faculdade
    private String gr;  // Código do grupo

    public int getSeq() {
        return seq;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public boolean isAct() {
        return act;
    }

    public void setAct(boolean act) {
        this.act = act;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public char getReg() {
        return reg;
    }

    public void setReg(char reg) {
        this.reg = reg;
    }

    public String getFac() {
        return fac;
    }

    public void setFac(String fac) {
        this.fac = fac;
    }

    public String getGr() {
        return gr;
    }

    public void setGr(String gr) {
        this.gr = gr;
    }

    @Override
    public String toString() {
        return descricao + " (" + cod + ")"; // Assim o ComboBox mostra o nome bonito!
    }
}


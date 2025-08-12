package entidades;

public class DelegacaoCurso {
    private String delegid;
    private String ordem;
    private int cursoid;
    private String delegacao;
    private String nomeCurso;
    private String local;
    private char regime;
    private int vagast;

    public String getDelegid() {
        return delegid;
    }

    public void setDelegid(String delegid) {
        this.delegid = delegid;
    }

    public String getOrdem() {
        return ordem;
    }

    public void setOrdem(String ordem) {
        this.ordem = ordem;
    }

    public int getCursoid() {
        return cursoid;
    }

    public void setCursoid(int cursoid) {
        this.cursoid = cursoid;
    }

    public String getDelegacao() {
        return delegacao;
    }

    public void setDelegacao(String delegacao) {
        this.delegacao = delegacao;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public char getRegime() {
        return regime;
    }

    public void setRegime(char regime) {
        this.regime = regime;
    }

    public int getVagast() {
        return vagast;
    }

    public void setVagast(int vagast) {
        this.vagast = vagast;
    }
}

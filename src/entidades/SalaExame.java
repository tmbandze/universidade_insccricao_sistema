package entidades;

public class SalaExame {
    private String salaid;
    private String local;
    private String numSala;
    private String prov;
    private Integer pri;
    private Integer ord;
    private Integer maxLg;
    private Integer lgUtil;
    private Integer numVig;
    private Boolean emUso;

    // Getters e Setters
    public String getSalaid() { return salaid; }
    public void setSalaid(String salaid) { this.salaid = salaid; }

    public String getLocal() { return local; }
    public void setLocal(String local) { this.local = local; }

    public String getNumSala() { return numSala; }
    public void setNumSala(String numSala) { this.numSala = numSala; }

    public String getProv() { return prov; }
    public void setProv(String prov) { this.prov = prov; }

    public Integer getPri() { return pri; }
    public void setPri(Integer pri) { this.pri = pri; }

    public Integer getOrd() { return ord; }
    public void setOrd(Integer ord) { this.ord = ord; }

    public Integer getMaxLg() { return maxLg; }
    public void setMaxLg(Integer maxLg) { this.maxLg = maxLg; }

    public Integer getLgUtil() { return lgUtil; }
    public void setLgUtil(Integer lgUtil) { this.lgUtil = lgUtil; }

    public Integer getNumVig() { return numVig; }
    public void setNumVig(Integer numVig) { this.numVig = numVig; }

    public Boolean getEmUso() { return emUso; }
    public void setEmUso(Boolean emUso) { this.emUso = emUso; }

    @Override
    public String toString() {
        return numSala + " - " + local;
    }
}

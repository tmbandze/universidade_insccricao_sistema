package entidades;

public class Provincia {
    private String provinciaId;
    private String nome;
    private int provinciaIdNovo; // Novo campo

    public String getProvinciaId() {
        return provinciaId;
    }

    public void setProvinciaId(String provinciaId) {
        this.provinciaId = provinciaId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getProvinciaIdNovo() {
        return provinciaIdNovo;
    }

    public void setProvinciaIdNovo(int provinciaIdNovo) {
        this.provinciaIdNovo = provinciaIdNovo;
    }
}

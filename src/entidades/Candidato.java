package entidades;

import java.io.Serializable;
import java.util.Date;

public class Candidato implements Serializable {
    private static final long serialVersionUID = 1L;

    private int candidatoId;
    private String apelido;
    private String nome;
    private String tipoDocumento;
    private String docid;
    private Date dataNascimento;
    private char sexo; // 'M' ou 'F'
    private String email;
    private String telefone;
    private String estadoCivil;
    private String nacionalidade;
    private String provNascimento;
    private String provReside;
    private String provExame;
    private String escolaPreuniversitaria;
    private char regime; // 'D', 'E' ou 'P'
    private Integer cursoOpcao1;
    private Integer cursoOpcao2;
    private String prov;
    private String sala;
    private String disciplinaCod;
    private Integer cursoId;
    private String cursoNome;
    private String disciplina;
    private String local;
    private java.time.LocalDateTime dataExame;

    // Getters e Setters
    public int getCandidatoId() {
        return candidatoId;
    }

    public void setCandidatoId(int candidatoId) {
        this.candidatoId = candidatoId;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocid() {
        return docid;
    }

    public void setDocid(String docid) {
        this.docid = docid;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getProvNascimento() {
        return provNascimento;
    }

    public void setProvNascimento(String provNascimento) {
        this.provNascimento = provNascimento;
    }

    public String getProvReside() {
        return provReside;
    }

    public void setProvReside(String provReside) {
        this.provReside = provReside;
    }

    public String getProvExame() {
        return provExame;
    }

    public void setProvExame(String provExame) {
        this.provExame = provExame;
    }

    public String getEscolaPreuniversitaria() {
        return escolaPreuniversitaria;
    }

    public void setEscolaPreuniversitaria(String escolaPreuniversitaria) {
        this.escolaPreuniversitaria = escolaPreuniversitaria;
    }

    public char getRegime() {
        return regime;
    }

    public void setRegime(char regime) {
        this.regime = regime;
    }

    public Integer getCursoOpcao1() {
        return cursoOpcao1;
    }

    public void setCursoOpcao1(Integer cursoOpcao1) {
        this.cursoOpcao1 = cursoOpcao1;
    }

    public Integer getCursoOpcao2() {
        return cursoOpcao2;
    }

    public void setCursoOpcao2(Integer cursoOpcao2) {
        this.cursoOpcao2 = cursoOpcao2;
    }

    public String getProv() {
        return prov;
    }

    public void setProv(String prov) {
        this.prov = prov;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public String getDisciplinaCod() {
        return disciplinaCod;
    }

    public void setDisciplinaCod(String disciplinaCod) {
        this.disciplinaCod = disciplinaCod;
    }

    public Integer getCursoId() {
        return cursoId;
    }

    public void setCursoId(Integer cursoId) {
        this.cursoId = cursoId;
    }

    public String getCursoNome() {
        return cursoNome;
    }

    public void setCursoNome(String cursoNome) {
        this.cursoNome = cursoNome;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public java.time.LocalDateTime getDataExame() {
        return dataExame;
    }

    public void setDataExame(java.time.LocalDateTime dataExame) {
        this.dataExame = dataExame;
    }

    @Override
    public String toString() {
        return nome + " " + apelido + " (" + candidatoId + ")";
    }
}

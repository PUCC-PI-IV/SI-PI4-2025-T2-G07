public class ContatoEmergencia {
    private Integer contatoID;
    private Integer pacienteID;
    private String nome;
    private String email;
    private String telefone;
    private String parentesco;

    public Integer getContatoID() {
        return contatoID;
    }

    public void setContatoID(Integer contatoID) {
        this.contatoID = contatoID;
    }

    public Integer getPacienteID() {
        return pacienteID;
    }

    public void setPacienteID(Integer pacienteID) {
        this.pacienteID = pacienteID;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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

    public String getParentesco() {
        return parentesco;
    }

    public void setParentesco(String parentesco) {
        this.parentesco = parentesco;
    }
}
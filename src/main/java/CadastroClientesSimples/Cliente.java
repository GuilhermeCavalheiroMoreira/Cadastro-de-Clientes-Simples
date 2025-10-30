package CadastroClientesSimples;

public class Cliente {

    String nome;
    String email;
    String telefone;

    public Cliente(String nome, String email, String telefone){

        this.nome = nome;
        this.email = email;
        this.telefone = telefone;

    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    @Override
    public String toString(){
        return "Nome " + nome + "| email " + email + "|Telefone " + telefone;
    }

}

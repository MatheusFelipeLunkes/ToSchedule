package Models;

public class Operador {
    private int Id;
    private String NomeOperador;
    private String Email;
    private String Telefone;
    private String Senha;
    
    public Operador(int id, String nomeOperador, String email, String telefone, String senha) {
        Id = id;
        NomeOperador = nomeOperador;
        Email = email;
        Telefone = telefone;
        Senha = senha;
    }

    public int getId() {
        return Id;
    }

    public String getNomeOperador() {
        return NomeOperador;
    }

    public String getEmail() {
        return Email;
    }

    public String getTelefone() {
        return Telefone;
    }

    public String getSenha() {
        return Senha;
    }

    public void setNomeOperador(String nomeOperador) {
        NomeOperador = nomeOperador;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public void setTelefone(String telefone) {
        Telefone = telefone;
    }

    public void setSenha(String senha) {
        Senha = senha;
    }
    
}

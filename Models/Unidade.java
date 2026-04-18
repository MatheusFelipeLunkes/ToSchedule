package Models;

public class Unidade {
    private int Id;
    private String Nome_Unidade;
    
    public Unidade(String nome_Unidade) {
        Nome_Unidade = nome_Unidade;
    }

    public int getId() {
        return Id;
    }

    public String getNome_Unidade() {
        return Nome_Unidade;
    }

    public void setNome_Unidade(String nome_Unidade) {
        Nome_Unidade = nome_Unidade;
    }

    @Override
    public String toString() {
        return "Unidade [Id=" + Id + ", Nome_Unidade=" + Nome_Unidade + "]";
    }
    
   
    
}

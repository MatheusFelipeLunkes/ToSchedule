package Models;

import java.util.List;

public class Modulo {
    private int Id;
    private String Nome_Modulo;
    public List<Funcionalidade> Funcionalidades;
    
    public Modulo(String nome_Modulo, List<Funcionalidade> funcionalidades) {
        
        Nome_Modulo = nome_Modulo;
        Funcionalidades = funcionalidades;
    }

    public int getId() {
        return Id;
    }

    public String getNome_Modulo() {
        return Nome_Modulo;
    }

    public List<Funcionalidade> getFuncionalidades() {
        return Funcionalidades;
    }

    public void setNome_Modulo(String nome_Modulo) {
        Nome_Modulo = nome_Modulo;
    }

    public void setFuncionalidades(List<Funcionalidade> funcionalidades) {
        Funcionalidades = funcionalidades;
    }

    @Override
    public String toString() {
        return "Modulo [Id=" + Id + ", Nome_Modulo=" + Nome_Modulo + ", Funcionalidades=" + Funcionalidades + "]";
    }
    
    
    
}

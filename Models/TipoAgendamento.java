package Models;

public class TipoAgendamento {
    private int Id;
    private String NomeTipoAgendamento;
    
    public TipoAgendamento(String nomeTipoAgendamento) {
        NomeTipoAgendamento = nomeTipoAgendamento;
    }

    public int getId() {
        return Id;
    }

    public String getNomeTipoAgendamento() {
        return NomeTipoAgendamento;
    }

    public void setNomeTipoAgendamento(String nomeTipoAgendamento) {
        NomeTipoAgendamento = nomeTipoAgendamento;
    }

  
    
}

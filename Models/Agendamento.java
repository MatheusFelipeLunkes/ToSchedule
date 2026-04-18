package Models;

import java.util.Date;

public class Agendamento {
    private int Id;
    private TipoAgendamento TipoAgendamento;
    private Date Data_Hora_Incial_Agendamento;
    private Date Data_Hora_Final_Agendamento;
    private Operador Operador_Solicitante;
    private Unidade Unidade_Atendimento;
    private Modulo Modulo;
    private Funcionalidade Funcionalidade;

    public Agendamento(Models.TipoAgendamento tipoAgendamento, Date data_Hora_Incial_Agendamento,
            Date data_Hora_Final_Agendamento, Operador operador_Solicitante, Unidade unidade_Atendimento,
            Models.Modulo modulo, Models.Funcionalidade funcionalidade) {

        TipoAgendamento = tipoAgendamento;
        Data_Hora_Incial_Agendamento = data_Hora_Incial_Agendamento;
        Data_Hora_Final_Agendamento = data_Hora_Final_Agendamento;
        Operador_Solicitante = operador_Solicitante;
        Unidade_Atendimento = unidade_Atendimento;
        Modulo = modulo;
        Funcionalidade = funcionalidade;

    }

    public int getId() {
        return Id;
    }

    public TipoAgendamento getTipoAgendamento() {
        return TipoAgendamento;
    }

    public Date getData_Hora_Incial_Agendamento() {
        return Data_Hora_Incial_Agendamento;
    }

    public Date getData_Hora_Final_Agendamento() {
        return Data_Hora_Final_Agendamento;
    }

    public Operador getOperador_Solicitante() {
        return Operador_Solicitante;
    }

    public Unidade getUnidade_Atendimento() {
        return Unidade_Atendimento;
    }

    public Modulo getModulo() {
        return Modulo;
    }

    public Funcionalidade getFuncionalidade() {
        return Funcionalidade;
    }

    public void setTipoAgendamento(TipoAgendamento tipoAgendamento) {
        TipoAgendamento = tipoAgendamento;
    }

    public void setData_Hora_Incial_Agendamento(Date data_Hora_Incial_Agendamento) {
        Data_Hora_Incial_Agendamento = data_Hora_Incial_Agendamento;
    }

    public void setData_Hora_Final_Agendamento(Date data_Hora_Final_Agendamento) {
        Data_Hora_Final_Agendamento = data_Hora_Final_Agendamento;
    }

    public void setOperador_Solicitante(Operador operador_Solicitante) {
        Operador_Solicitante = operador_Solicitante;
    }

    public void setUnidade_Atendimento(Unidade unidade_Atendimento) {
        Unidade_Atendimento = unidade_Atendimento;
    }

    public void setModulo(Modulo modulo) {
        Modulo = modulo;
    }

    public void setFuncionalidade(Funcionalidade funcionalidade) {
        Funcionalidade = funcionalidade;
    }

    @Override
    public String toString() {
        return "Agendamento [Id=" + Id + ", TipoAgendamento=" + TipoAgendamento + ", Data_Hora_Incial_Agendamento="
                + Data_Hora_Incial_Agendamento + ", Data_Hora_Final_Agendamento=" + Data_Hora_Final_Agendamento
                + ", Operador_Solicitante=" + Operador_Solicitante + ", Unidade_Atendimento=" + Unidade_Atendimento
                + ", Modulo=" + Modulo + ", Funcionalidade=" + Funcionalidade + "]";
    }

    
}

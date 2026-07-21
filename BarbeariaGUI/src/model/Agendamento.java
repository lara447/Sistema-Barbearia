/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author chris
 */
public class Agendamento {

    private String data;
    private String horario;

    private Cliente cliente;
    private Barbeiro barbeiro;
    private Servico servico;

    //construtor
    public Agendamento() {
        super();
    }

    public Agendamento(String data, String horario, Cliente cliente, Barbeiro barbeiro, Servico servico) {
        super();
        this.data = data;
        this.horario = horario;
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.servico = servico;
    }

    // setts
    public String getData() {
        return data;
    }

    public String getHorario() {
        return horario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Barbeiro getBarbeiro() {
        return barbeiro;
    }

    public Servico getServico() {
        return servico;
    }

    //getts
    public void setData(String data) {
        this.data = data;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setBarbeiro(Barbeiro barbeiro) {
        this.barbeiro = barbeiro;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public void exibirAgendamento() {

        System.out.println("AGENDAMENTO");
        System.out.println("Data: " + data);
        System.out.println("Horário: " + horario);

        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Barbeiro: " + barbeiro.getNome());
        System.out.println("Serviço: " + servico.getNome());
        System.out.println("Valor: " + servico.getValor());
        System.out.println("");

    }

}

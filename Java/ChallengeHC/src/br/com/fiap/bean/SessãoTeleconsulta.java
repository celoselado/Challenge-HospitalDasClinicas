package br.com.fiap.bean;

import java.util.Date;
import java.util.Scanner;

public class SessãoTeleconsulta {

    //Precisa de herança para puxar idPaciente / idProfissional
    //Atributos
    private String idSessao;
    private Date dtDisponivel;
    private Date dtHoraAgendado;
    private  String dsLinkVideoConferencia;
    private char stStatus;

    // Getters e Setters
    public Date getDtHoraAgendado() {
        return dtHoraAgendado;
    }

    public void setDtHoraAgendado(Date dtHoraAgendado) {
        this.dtHoraAgendado = dtHoraAgendado;
    }

    public Date getDtDisponivel() {
        return dtDisponivel;
    }

    public void setDtDisponivel(Date dtDisponivel) {
        this.dtDisponivel = dtDisponivel;
    }

    public String getIdSessao() {
        return idSessao;
    }

    public void setIdSessao(String idSessao) {
        this.idSessao = idSessao;
    }

    public String getDsLinkVideoConferencia() {
        return dsLinkVideoConferencia;
    }

    public void setDsLinkVideoConferencia(String dsLinkVideoConferencia) {
        this.dsLinkVideoConferencia = dsLinkVideoConferencia;
    }

    public char getStStatus() {
        return stStatus;
    }

    public void setStStatus(char stStatus) {
        this.stStatus = stStatus;
    }

    //Metodos
    public void cadastrarConsulta(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("-------------------------------------");
        System.out.println("        DATAS DISPONÍVEIS:");
        System.out.println("DIGITE A DATA ESCOLHIDA DE 1 ATÉ 5 " +
                        "\n1- 28/05 as 15h20" +
                        "\n2- 03/06 as 10h15 " +
                        "\n3- 07/06 as 19h20 " +
                        "\n4- 11/06 as 8h10 " +
                        "\n5- 17/06 as 10h10 \n----------------------------" +
                        "\nDIGITE: ");

        int escolha = scanner.nextInt();

        switch (escolha){
            case 1:
                System.out.println("Horário AGENDADO para as 28/05 as 15:20 da TARDE! No dia da consulta você receberá" +
                        "um link para acessar a TELECONSULTA!");
                break;
            case 2:
                System.out.println("Horário AGENDADO para as 03/06 as 10:15 da MANHÃ! No dia da consulta você receberá" +
                        "um link para acessar a TELECONSULTA!");
                break;
            case 3:
                System.out.println("Horário AGENDADO para as 07/06 as 19:20 da NOITE! No dia da consulta você receberá" +
                        "um link para acessar a TELECONSULTA!");
                break;
            case 4:
                System.out.println("Horário AGENDADO para as 11/06 as 08:10 da MANHÃ! No dia da consulta você receberá" +
                        "um link para acessar a TELECONSULTA!");
                break;
            case 5:
                System.out.println("Horário AGENDADO para as 17/06 as 10:10 da MANHÃ! No dia da consulta você receberá" +
                        "um link para acessar a TELECONSULTA!");
                break;

        }

    }

}


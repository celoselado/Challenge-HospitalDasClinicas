package br.com.fiap.bean;

import java.util.Scanner;

public class Faq extends Usuario {

    // Herança para puxar idUsuário da classe Usuario
    // Atributos
    private String idFaq;
    private String dsPergunta;
    private String dsResposta;

    //Getters e Setters
    public String getIdFaq() {
        return idFaq;
    }

    public void setIdFaq(String idFaq) {
        this.idFaq = idFaq;
    }

    public String getDsPergunta() {
        return dsPergunta;
    }

    public void setDsPergunta(String dsPergunta) {
        this.dsPergunta = dsPergunta;
    }

    public String getDsResposta() {
        return dsResposta;
    }

    public void setDsResposta(String dsResposta) {
        this.dsResposta = dsResposta;
    }

    //Metodos
    public void cadastrarFAQ(){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o seu e-mail: ");
        String email = scanner.next();
        System.out.println("Digite a sua dúvida: ");
        String duvida = scanner.next();
        System.out.println("\nDuvida Cadastrada! Logo você receberá uma resposta no e-mail cadastrado!");


    }

}

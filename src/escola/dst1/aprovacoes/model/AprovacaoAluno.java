package escola.dst1.aprovacoes.model;

import java.util.Scanner;

public class AprovacaoAluno {
    String NomeAluno;
    double Nota1;
    double Nota2;
    double Nota3;
    double Nota4;
    double Media;
    String ResultadoAprovacao;

    public void ColetarDados(){
        Scanner leitor = new Scanner(System.in);
        System.out.println("verificando a aprovação");

        System.out.print("Nome do aluno: ");
        NomeAluno = leitor.nextLine();

        System.out.println("Qual a nota 1?");
        Nota1 = leitor.nextDouble();

        System.out.println("Qual a nota 2?");
        Nota2 = leitor.nextDouble();

        System.out.println("Qual a nota 3?");
        Nota3 = leitor.nextDouble();

        System.out.println("Qual a nota 4?");
        Nota4 = leitor.nextDouble();

        CalcularMedia();


    }

    public void CalcularMedia(){
        Media = (Nota1 + Nota2 + Nota3 + Nota4) / 4.0;

        if (Media >= 5.0 ){
            ResultadoAprovacao = "Aprovado";

        }else if (Media < 3.0){
            ResultadoAprovacao = "Reprovado";

        }else {
            ResultadoAprovacao = "Recuperação";
        }
        exibirDados();

    }
    public void exibirDados(){
        String MediaComDoisDecimais = String.format("%.2f", Media);
        System.out.println(NomeAluno + " a sua média foi " + MediaComDoisDecimais + " e você foi " + ResultadoAprovacao);
    }





}

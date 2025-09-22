package br.senai.sp.jandira.ds1t.mediaAluno.model.model;

import java.util.Scanner;

public class MediaDoAluno {

    String nomeDoAluno;
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    double resultado;
    String situacao;


    public void ColetarDados(){
        Scanner scanner = new Scanner(System.in);

        // obtendo os dados do aluno
        System.out.println("*** CÁLCULO DE MÉDIA ESCOLAR ***");
        System.out.println("--------------------------");
        System.out.print("Digite o nome do aluno: ");
        nomeDoAluno = scanner.nextLine();
        System.out.print("Digite a primeira nota: ");
        nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        nota2 = scanner.nextDouble();

        System.out.print("Digite a terceira nota: ");
        nota3 = scanner.nextDouble();

        System.out.print("Digite a quarta nota: ");
        nota4 = scanner.nextDouble();

        calcularMedia();

    }

    public  void calcularMedia(){
        double somaDasNotas = nota1 + nota2 + nota3 + nota4;
        resultado = somaDasNotas / 4;

        determinarSituacao();

    }
    public void determinarSituacao(){
        if (resultado >= 5.0){
            situacao = "A P R O V A N D O(A)!";
        }else {
            situacao = "R E P R O V A D O(A)!";

        }

        exibirResultaosFinal();

    }

    public void exibirResultaosFinal(){
        System.out.println("----------------------------------------------------");
        System.out.println("Média do aluno: " + resultado );
        System.out.println("Resultado: O(a) aluno(a) " + nomeDoAluno + " está " + situacao);
    }


}

package br.senai.sp.jandira.Jokenpo.model;

import java.util.Random;
import java.util.Scanner;

public class Jogador {

    int numeroDaJogada;
    int numeroDaJogadaComputador;
    String jogada;
    String jogadaComputador;
    String resultado;
    String escolha;
    Scanner leitor = new Scanner(System.in);
    Random random = new Random();

    public void escolherJogada(){

        System.out.println("----------------------");
        System.out.println("DE ENTER PARA COMEÇAR!!!");
        leitor.nextLine();

        System.out.println("----------------------");
        System.out.println("OPÇÕES DISPONÍVEIS:");
        System.out.println("(1) Pedra");
        System.out.println("(2) Papel");
        System.out.println("(3) Tesoura");
        System.out.println("----------------------");
        System.out.println("ESCOLHA UMA DAS OPÇÕES: ");
        numeroDaJogada = leitor.nextInt();
        leitor.nextLine();

        verificarJogada();
    }

    public void verificarJogada(){
        if (numeroDaJogada == 1){
            jogada = "Pedra";
        } else if (numeroDaJogada == 2){
            jogada = "Papel";
        } else if (numeroDaJogada == 3){
            jogada = "Tesoura";
        } else {
            System.out.println("Valor inválido, por favor, jogue novamente.");
            escolherJogada();
            return;
        }
        receberJogadaDoComputador();
    }

    public void receberJogadaDoComputador(){
        numeroDaJogadaComputador = random.nextInt(3) + 1;
        verificarJogadaDoComputador();
    }

    public void verificarJogadaDoComputador() {
        if (numeroDaJogadaComputador == 1){
            jogadaComputador = "Pedra";
        } else if (numeroDaJogadaComputador == 2){
            jogadaComputador = "Papel";
        } else {
            jogadaComputador = "Tesoura";
        }
        condicionarJogadas();
    }

    public void condicionarJogadas(){
        if (jogada.equals(jogadaComputador)){
            resultado = "Que sorte, (ou não), os dois jogaram iguais!";

        } else if (jogada.equals("Pedra") && jogadaComputador.equals("Tesoura")){
            resultado = "Vitória, a pedra quebra a tesoura.";

        } else if (jogada.equals("Papel") && jogadaComputador.equals("Pedra")){
            resultado = "Vitória, o papel embrulha a pedra.";

        } else if (jogada.equals("Tesoura") && jogadaComputador.equals("Papel")){
            resultado = "Vitória, a tesoura claramente ganha do papel.";

        }else {
            resultado = "Infelizmente você perdeu!";
        }
        exibirResultados();
    }

    public void exibirResultados(){
        System.out.println("----------------------");
        System.out.println("Você jogou: " + jogada);
        System.out.println("O computador jogou: " + jogadaComputador);
        System.out.println("O resultado foi... " + resultado);
        System.out.println("----------------------");

        escolherOpcao();
    }

    public void escolherOpcao(){
        System.out.println("");
        System.out.println("Quer jogar Novamente? (Digite S ou N): ");
        escolha = leitor.nextLine();

        condicionarEscolha();
    }

    public void condicionarEscolha(){
        if (escolha.equalsIgnoreCase("S")){
            System.out.println("----------------------");
            System.out.println("Belo espírito esportivo, vamos nessa!");
            escolherJogada();

        } else if (escolha.equalsIgnoreCase("N")){
            System.out.println("----------------------");
            System.out.println("Sem problemas, foi incrível jogar com você. Até a próxima!!!");

        } else {
            System.out.println("----------------------");
            System.out.println("Desculpe, essa opção não é valida, então responda outra vez.");
            System.out.println("----------------------");
            escolherOpcao();
            return;
        }
    }
}
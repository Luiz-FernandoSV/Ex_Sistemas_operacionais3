package controller;

public class Controller {
    public Controller(){
        super();
    }
    /*
    Fazer uma aplicação Java em Eclipse, que permita ao usuário, por Scanner ou JOptionPane,
    entrar o tamanho (n) de um vetor de inteiros (limite a entrada a 100) e entrar com os n
    valores. Deve-se fazer uma classe de controle que tenha uma operação que receba o vetor
    como parâmetro, percorra o vetor utilizando for each e, caso o número seja ímpar, exiba o
    número e a indicação que é ímpar e, caso seja par, exiba apenas os múltiplos de 10, e a
    indicação de que são pares e múltiplos de 10. A resposta deve ser um print do console com
    um vetor de entrada de 8 posições.
    */

    public void percorrerVetor(int[] vetor){
        for(int valor : vetor){
            if(valor % 2 == 1){
                System.out.println("O Numero: "+valor + " é impar");
            }else if(valor % 2 == 0){
                if(valor % 10 == 0){
                    System.out.println("O Numero: "+valor+" é par e múltiplo de 10");
                }
            }
        }
        System.out.println("");
    }

    public void mostrarVetor(int[] vetor){
        System.out.println("Vetor completo: ");
        for(int valor : vetor){
            System.out.println("Valor: "+valor);
        }
    }
}

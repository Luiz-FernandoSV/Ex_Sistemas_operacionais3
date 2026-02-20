package view; 

import javax.swing.*;
import controller.*;

public class Principal{
    public static void main(String[] args) {
        Controller controller = new Controller();

        int qtd = Integer.parseInt(JOptionPane.showInputDialog("Insira a quantidade de posições (máximo 100): "));
        if(qtd > 100){
            System.out.println("Precisa ser menor que 100!");
            return;
        }
        int[] vetor = new int[qtd];

        for(int i = 0; i < qtd; i++){
            vetor[i] = Integer.parseInt(JOptionPane.showInputDialog("Insira um valor para a posição: "));

        }
        controller.percorrerVetor(vetor);
        controller.mostrarVetor(vetor);
    }
}
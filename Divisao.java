import java.util.Scanner;
//Importação da biblioteca Scanner


public class Divisao {
/*
* Programa que solicita dois valores e efetua a divisão
* */
    public static void main(String[] args) {
        Scanner entradaDeDados = new Scanner(System.in);
        System.out.println("Programa Divisão :");
        System.out.println("Digite um número :");
        int numero01 = entradaDeDados.nextInt();
        System.out.println("Digite um número :");
        int numero02 = entradaDeDados.nextInt();
        int divisao = numero01/numero02;
        System.out.println("O resultado da divisão dos números digitados é: "+divisao);
    }
}

import java.util.Scanner;

public class Multiplicacao{

public static void main(String[]args){

Scanner entradaDeDados = new Scanner(System.in);

System.out.println("Programa de Multiplicação");
System.out.println("Digite um número :");
int numero01 = entradaDeDados.nextInt();
System.out.println("Digite um número :");
int numero02 = entradaDeDados.nextInt();
int multiplicacao = numero01 * numero02;
System.out.println("A multiplicação dos números digitados é : "+ multiplicacao);


}
}
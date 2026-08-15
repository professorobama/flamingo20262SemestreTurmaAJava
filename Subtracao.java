import java.util.Scanner;

public class Subtracao{

public static void main(String[] args){

 Scanner entradaDeDados = new Scanner(System.in);

System.out.println("Programa de Subtração");
System.out.println("Digite um valor");
int valor01 = entradaDeDados.nextInt();
System.out.println("Digite um valor");
int valor02 = entradaDeDados.nextInt();
int subtracao = valor01 - valor02;
System.out.println("O valor da subtração dos números digitados é : "+subtracao);
}

}
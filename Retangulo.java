import java.util.Scanner;

public class Retangulo {

    public static void main(String[] args) {

        Scanner entradaDeDados = new Scanner(System.in);

        System.out.println("Programa Calculo do Retângulo");
        System.out.println("Digite o valor da base do retângulo:");
        float base = entradaDeDados.nextFloat();
        System.out.println("Digite o valor da altura do retângulo:");
        float altura = entradaDeDados.nextFloat();
        float area = base*altura;
        System.out.println("A área do retângulo é : "+ area + "cm²");
    }
}

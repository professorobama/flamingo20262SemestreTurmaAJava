import java.util.Scanner;

public class Antecessor {

    public static void main(String[] args) {

        Scanner entradaDeDados = new Scanner(System.in);

        System.out.println("Programa Antecessor");
        System.out.println("Digitar um número :");
        int numero = entradaDeDados.nextInt();
        int antecessor = numero -1;
        System.out.println("O número antecessor do número digitado é : "+ antecessor);
    }
}

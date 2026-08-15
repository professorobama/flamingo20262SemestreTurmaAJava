import java.util.Scanner;

public class Sucessor {

    public static void main(String[] args) {

        Scanner entradaDeDados = new Scanner(System.in);

        System.out.println("Programa Sucessor");
        System.out.println("Digitar um número :");
        int numero = entradaDeDados.nextInt();
        int sucessor = numero + 1;
        System.out.println("O número sucessor do número digitado é : "+ sucessor);
    }
}

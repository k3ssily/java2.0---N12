import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um texto: ");
        String texto = sc.nextLine();

        String minusculo = texto.toLowerCase(); 

        System.out.println("minúsculas fica: " + minusculo);
    }
}
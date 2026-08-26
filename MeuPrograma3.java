import java.util.Scanner;

public class MeuPrograma3 {
    public static void main(String[] args) {

    double danoBase;
    double danoCritico;

    Scanner scanner = new Scanner(System.in);

    System.out.println("Dano base da arma: ");
    danoBase = scanner.nextDouble();

    danoCritico = danoBase * 2.5;

     System.out.println("Dano crítico: " + danoCritico);

  }
}
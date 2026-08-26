import java.util.Scanner;

public class MeuPrograma2 {
    public static void main(String[] args) {
    
     Double kills1;
     Double kills2;
     Double kills3;

     Scanner scanner = new Scanner(System.in);

     System.out.println("Kills partida 1:");
     kills1 = scanner.nextDouble();

     System.out.println("Kills partida 2:");
     kills2 = scanner.nextDouble();

     System.out.println("Kills partida 3:");
     kills3 = scanner.nextDouble();

     Double media = (kills1 + kills2 + kills3) / 3;

      System.out.println("A média de kills é: " + media);
    }
}

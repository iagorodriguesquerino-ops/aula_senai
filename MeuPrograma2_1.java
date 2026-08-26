import java.util.Scanner;

public class MeuPrograma2_1 {
    public static void main(String[] args) {
        
     Integer xp;
     
     Scanner scanner = new Scanner(System.in);

     System.out.println("XP atual: ");
     xp = scanner.nextInt();

     if (xp >= 100) {
        System.out.println("Você subiu de nível!");  
     }
     else {
        System.out.println("Faltam " + (100 - xp) + " xp para o proximo nivel");
     }      
    }
}

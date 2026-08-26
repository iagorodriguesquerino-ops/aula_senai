import java.util.Scanner;

public class MeuPrograma4 {
    public static void main(String[] args) {
        
    double preco;
    double pago;
    double troco;

    System.out.println("Preco da skin");
    Scanner scanner = new Scanner(System.in);
    preco = scanner.nextDouble();
    System.out.println("Valor pago");
    pago = scanner.nextDouble();

    troco = pago - preco;
    System.out.println("Troco:" + troco);
    
    }
}

import java.util.Scanner;

public class MeuPrograma {

    public static void main(String[] args) {
        // Nova versao
    Double preco;
    Double quantidade;
    Double total;
    
    Scanner scanner = new Scanner(System.in);
    System.out.println("Preco do item: ");
    preco = scanner.nextDouble();
    System.err.println("Quantidade: ");
    quantidade = scanner.nextDouble();

    total = preco * quantidade;
    System.out.println("total gasto: " + total);



    }
}


import java.util.Scanner;

public class Aula01 {
       
       public static void main(String[] args) {
       String meuNome = "Iago Querino";
       System.out.println(meuNome);

       int idade = 16;
       System.out.println(idade);

       double altura = 1.82;
       System.out.println(altura);

      System.out.println(altura+idade);
    
      double resultado=(altura+idade);
      System.out.println(resultado);

      double n1 = 8.5;
      System.out.println(n1);

      double n2 = 4.5;
     System.out.println(n2);

     double n3 = 7.3;
     System.out.println(n3);

     double media = (n1+n2+n3)/3;
     System.out.println(media);

     Scanner sc = new Scanner (System.in);
     System.out.println("Digite seu nome: ");
     String nomeLido = sc.nextLine();
     System.out.println("Olá" + nomeLido);

     System.out.print("Digite sua idade: ");
     int idadeLida = sc.nextInt();
     System.out.println("Sua idade é " + idadeLida);

    }
}

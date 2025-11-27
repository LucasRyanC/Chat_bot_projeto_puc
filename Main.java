import java.util.Scanner;

public class Main {
   
public static String usuario;

public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Oi, tudo bem?\nEu sou o Beto, seu assistente virtual aqui da farmácia!");
        System.out.print("Antes da gente começar, posso saber seu nome? ");
        usuario = scan.nextLine();
        Menu menu = new Menu(scan);
        menu.exibirMenuPrincipal();
        scan.close();
      }
}

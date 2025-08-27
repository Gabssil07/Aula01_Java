import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        String nome;
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        nome = leitor.nextLine();
        System.out.println("Olá" + nome +"!");
        leitor.close();
    }
}

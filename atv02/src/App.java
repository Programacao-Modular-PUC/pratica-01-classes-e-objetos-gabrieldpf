import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Sobrenome: ");
        String sobrenome = sc.nextLine();
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        System.out.print("Altura (m): ");
        double altura = sc.nextDouble();
        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();

        sc.close();

        Pessoa pessoa = new Pessoa(nome, sobrenome, idade, altura, peso, 0);
        pessoa.calcularIMC();
        pessoa.InformaObesidade();
        System.out.println("IMC: " + pessoa.getIMC());
    }
}

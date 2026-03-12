import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double c1, c2;

        System.out.println("Digite o valor do cateto 1: ");
        c1 = teclado.nextDouble();

        System.out.println("Digite o valor do cateto 2: ");
        c2 = teclado.nextDouble();

        TrianguloRetangulo t = new TrianguloRetangulo(c1, c2);

        double hipotenusa = t.CalculaHipotenusa(c1, c2);

        double area = t.CalculaArea(c1, c2);

        System.out.println("O valor da hipotenusa é: " + hipotenusa);
        System.out.println("A área do triângulo retângulo é: " + area);

        teclado.close();
    }
}
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pessoa[] cadastros = new Pessoa[10];
        int totalPessoas = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("\n--- Cadastro da Pessoa " + (i + 1) + " ---");
            System.out.print("Nome: ");
            String nome = sc.next();
            System.out.print("Sobrenome: ");
            String sobrenome = sc.next();

            // Verificação de parada: Nome + Sobrenome igual ao anterior
            if (i > 0) {
                String nomeAtual = nome + sobrenome;
                String nomeAnterior = cadastros[i-1].nome + cadastros[i-1].sobrenome;
                if (nomeAtual.equalsIgnoreCase(nomeAnterior)) {
                    System.out.println("Nome repetido detectado. Encerrando cadastros...");
                    break;
                }
            }

            System.out.print("Dia de nascimento (DD): ");
            int dia = sc.nextInt();
            System.out.print("Mês de nascimento (MM): ");
            int mes = sc.nextInt();
            System.out.print("Ano de nascimento (AAAA): ");
            int ano = sc.nextInt();
            
            Data dataNasc = new Data(dia, mes, ano);

            System.out.print("Altura (m): ");
            double altura = sc.nextDouble();
            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();

            cadastros[i] = new Pessoa(nome, sobrenome, dataNasc, altura, peso);
            totalPessoas++;
        }

        for (int i = 0; i < totalPessoas; i++) {
            Pessoa p = cadastros[i];
            System.out.println("Cadastro " + (i + 1) + ":");
            System.out.println("Nome completo: " + p.nome + " " + p.sobrenome);
            System.out.println("Nome de referência: " + p.getNomeReferencia());
            System.out.println("Idade: " + p.idade);
            System.out.println("Peso: " + p.peso);
            System.out.println("Altura: " + p.altura);
            System.out.printf("IMC: %.2f\n", p.IMC);
            System.out.println("Classificação: " + p.getClassificacao());
            System.out.println("-------------------------");
        }
        sc.close();
    }
}
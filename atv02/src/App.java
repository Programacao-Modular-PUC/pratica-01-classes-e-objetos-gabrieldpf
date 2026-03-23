import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pessoa[] cadastros = new Pessoa[10]; // Máximo 10 pessoas [cite: 16, 47]
        int totalPessoas = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("\n--- Cadastro da Pessoa " + (i + 1) + " ---");
            System.out.print("Nome: ");
            String nome = sc.next();
            System.out.print("Sobrenome: ");
            String sobrenome = sc.next();

            // Condição de parada: Nome + Sobrenome igual ao anterior [cite: 18, 36, 57]
            if (i > 0) {
                String nomeCompletoAtual = nome + sobrenome;
                String nomeCompletoAnterior = cadastros[i-1].nome + cadastros[i-1].sobrenome;
                if (nomeCompletoAtual.equalsIgnoreCase(nomeCompletoAnterior)) {
                    System.out.println("Nome repetido. Encerrando cadastros...");
                    break; 
                }
            }

            System.out.print("Data de nascimento (DD MM AAAA): ");
            int dia = sc.nextInt();
            int mes = sc.nextInt();
            int ano = sc.nextInt();
            
            Data dataNasc = new Data(dia, mes, ano);

            System.out.print("Altura (m): ");
            double altura = sc.nextDouble();
            System.out.print("Peso (kg): ");
            double peso = sc.nextDouble();

            cadastros[i] = new Pessoa(nome, sobrenome, dataNasc, altura, peso);
            totalPessoas++;
        }

        // Exibição dos dados conforme formato solicitado [cite: 19, 20-26]
        System.out.println("\n--- RESULTADOS ---");
        for (int i = 0; i < totalPessoas; i++) {
            Pessoa p = cadastros[i];
            System.out.println("Cadastro " + (i + 1) + ":");
            System.out.println("Nome completo: " + p.nome + " " + p.sobrenome);
            System.out.println("Nome de referência: " + p.getNomeReferencia());
            System.out.println("Idade: " + p.idade);
            System.out.println("Peso: " + p.peso);
            System.out.println("Altura: " + p.altura);
            System.out.printf("IMC: %.2f\n", p.imc);
            System.out.println("Classificação: " + p.getClassificacao());
            System.out.println("-------------------------");
        }
        sc.close();
    }
}
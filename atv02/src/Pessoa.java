import java.util.Calendar;

public class Pessoa {
    String nome;
    String sobrenome;
    int idade;
    double altura;
    double peso;
    double imc;
    Data dataNascimento;

    public Pessoa(String nome, String sobrenome, Data dataNascimento, double altura, double peso) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.dataNascimento = dataNascimento;
        this.altura = altura;
        this.peso = peso;
        this.idade = calcularIdade(dataNascimento);
        calcularIMC();
    }

    public void calcularIMC() {
        this.imc = this.peso / (this.altura * this.altura);
    }

    public int calcularIdade(Data nasc) {
        Calendar hoje = Calendar.getInstance();
        int idadeCalculada = hoje.get(Calendar.YEAR) - nasc.ano;

        // Ajuste se o aniversário ainda não ocorreu no ano atual [cite: 14]
        if (hoje.get(Calendar.MONTH) + 1 < nasc.mes || 
           (hoje.get(Calendar.MONTH) + 1 == nasc.mes && hoje.get(Calendar.DAY_OF_MONTH) < nasc.dia)) {
            idadeCalculada--;
        }
        return idadeCalculada;
    }

    public String getClassificacao() {
        if (this.imc < 18.5) return "Abaixo do peso";
        if (this.imc <= 24.9) return "Peso normal";
        if (this.imc <= 29.9) return "Sobrepeso";
        if (this.imc <= 34.9) return "Obesidade grau 1";
        if (this.imc <= 39.9) return "Obesidade grau 2";
        return "Obesidade grau 3";
    }

    public String getNomeReferencia() {
        // Formato: Sobrenome, NOME (maiúsculo) 
        return this.sobrenome + ", " + this.nome.toUpperCase();
    }
}
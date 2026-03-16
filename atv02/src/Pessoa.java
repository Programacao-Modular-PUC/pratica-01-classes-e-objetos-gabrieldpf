import java.util.Calendar;

public class Pessoa {
    String nome;
    String sobrenome;
    int idade;
    double altura;
    double peso;
    double IMC;
    Data dataNascimento;

    public Data getData_Nascimento(){
        return dataNascimento;
    }

    public void setData_Nascimento(Data dataNascimento){
        this.dataNascimento = dataNascimento;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }  
    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }
    
    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        this.idade = idade;
    }
    
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getIMC() {
        return IMC;
    }
    public void setIMC(double IMC) {
        this.IMC = IMC;
    }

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
        this.IMC = this.peso / (this.altura * this.altura);
    }
    public String getClassificacao() {
        if (this.IMC < 18.5) return "Abaixo do peso";
        if (this.IMC <= 24.9) return "Peso normal";
        if (this.IMC <= 29.9) return "Sobrepeso";
        if (this.IMC <= 34.9) return "Obesidade grau 1";
        if (this.IMC <= 39.9) return "Obesidade grau 2";
        return "Obesidade grau 3";
    }

    public int calcularIdade(Data nasc) {
        Calendar hoje = Calendar.getInstance();
        int idadeCalculada = hoje.get(Calendar.YEAR) - nasc.ano;

        if (hoje.get(Calendar.MONTH) + 1 < nasc.mes || 
           (hoje.get(Calendar.MONTH) + 1 == nasc.mes && hoje.get(Calendar.DAY_OF_MONTH) < nasc.dia)) {
            idadeCalculada--;
        }
        return idadeCalculada;
    }

    public String getNomeReferencia() {
        return this.sobrenome + ", " + this.nome.toUpperCase();
    }

    
}

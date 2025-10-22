import java.util.Scanner;

public class Pessoa {
    private String nome;
    private double peso;
    private double altura;

    public Pessoa(String nome, double peso, double altura) {
        if (nome == null || nome.isEmpty()) throw new IllegalArgumentException("Nome inválido!");
        if (peso <= 0 || altura <= 0) throw new IllegalArgumentException("Valores inválidos!");
        this.setNome(nome);
        this.peso = peso;
        this.altura = altura;
    }

    public double calcularIMC() {
        return peso / (altura * altura);
    }

    public String classificacaoIMC() {
        double imc = calcularIMC();
        if (imc < 18.5) return "Abaixo do peso";
        else if (imc < 25) return "Normal";
        else if (imc < 30) return "Sobrepeso";
        else return "Obesidade";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String n = sc.nextLine();
        System.out.print("Peso (kg): ");
        double p = sc.nextDouble();
        System.out.print("Altura (m): ");
        double a = sc.nextDouble();

        Pessoa pessoa = new Pessoa(n, p, a);
        System.out.println("IMC: " + pessoa.calcularIMC());
        System.out.println("Classificação: " + pessoa.classificacaoIMC());
        sc.close();
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}

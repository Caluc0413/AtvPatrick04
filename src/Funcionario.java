import java.util.Scanner;

public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        if (nome == null || nome.isEmpty()) throw new IllegalArgumentException("Nome inválido!");
        if (salario < 0) throw new IllegalArgumentException("Salário não pode ser negativo!");
        this.setNome(nome);
        this.salario = salario;
    }

    public void aumentarSalario(double percentual) {
        if (percentual > 0) salario += salario * (percentual / 100);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do funcionário: ");
        String n = sc.nextLine();

        System.out.print("Digite o salário atual: ");
        double s = sc.nextDouble();

        Funcionario f = new Funcionario(n, s);

        System.out.print("Digite o percentual de aumento: ");
        double p = sc.nextDouble();

        System.out.println("Salário antes: R$ " + f.salario);
        f.aumentarSalario(p);
        System.out.println("Salário depois: R$ " + f.salario);

        sc.close();
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}

import java.util.Scanner;

public class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        if (titular == null || titular.isEmpty()) {
            throw new IllegalArgumentException("Titular não pode ser vazio.");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo não pode ser negativo.");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
        else System.out.println("Depósito inválido!");
    }

    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) saldo -= valor;
        else System.out.println("Saque inválido!");
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do titular: ");
        String nome = sc.nextLine();

        System.out.print("Digite o saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        ContaBancaria conta = new ContaBancaria(nome, saldoInicial);

        System.out.print("Digite o valor para depositar: ");
        double dep = sc.nextDouble();
        conta.depositar(dep);

        System.out.print("Digite o valor para sacar: ");
        double saque = sc.nextDouble();
        conta.sacar(saque);

        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Saldo final: R$ " + conta.getSaldo());

        sc.close();
    }
}

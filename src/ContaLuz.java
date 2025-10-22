import java.util.Scanner;

public class ContaLuz {
    private double consumoKwh;
    private double valorKwh;

    public ContaLuz(double consumoKwh, double valorKwh) {
        if (consumoKwh <= 0 || valorKwh <= 0) System.out.print("Valores inválidos!");
        this.consumoKwh = consumoKwh;
        this.valorKwh = valorKwh;
    }

    public double calcularValorTotal() {
        return consumoKwh * valorKwh;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Consumo em kWh: ");
        double c = sc.nextDouble();
        System.out.print("Valor por kWh: ");
        double v = sc.nextDouble();

        ContaLuz conta = new ContaLuz(c, v);
        System.out.println("Valor a pagar: R$ " + conta.calcularValorTotal());
        sc.close();
    }
}

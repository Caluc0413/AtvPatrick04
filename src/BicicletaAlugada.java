import java.util.Scanner;

public class BicicletaAlugada {
    private int horas;
    private double valorHora;

    public BicicletaAlugada(int horas, double valorHora) {
        if (horas < 1 || valorHora <= 0) throw new IllegalArgumentException("Valores inválidos!");
        this.horas = horas;
        this.valorHora = valorHora;
    }

    public double calcularValor() {
        return horas * valorHora;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Horas de aluguel: ");
        int h = sc.nextInt();
        System.out.print("Valor por hora: ");
        double v = sc.nextDouble();

        BicicletaAlugada b = new BicicletaAlugada(h, v);
        System.out.println("Valor final do aluguel: R$ " + b.calcularValor());
        sc.close();
    }
}

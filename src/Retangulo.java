import java.util.Scanner;

public class Retangulo {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        if (largura <= 0 || altura <= 0) throw new IllegalArgumentException("Valores inválidos!");
        this.largura = largura;
        this.altura = altura;
    }

    public double area() {
        return largura * altura;
    }

    public double perimetro() {
        return 2 * (largura + altura);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Largura do retângulo: ");
        double l = sc.nextDouble();
        System.out.print("Altura do retângulo: ");
        double a = sc.nextDouble();

        Retangulo r = new Retangulo(l, a);
        System.out.println("Área: " + r.area());
        System.out.println("Perímetro: " + r.perimetro());
        sc.close();
    }
}

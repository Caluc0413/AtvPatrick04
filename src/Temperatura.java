import java.util.Scanner;

public class Temperatura {
    private double celsius;

    public Temperatura(double celsius) {
        if (celsius < -273.15) throw new IllegalArgumentException("Temperatura inválida!");
        this.celsius = celsius;
    }

    public double paraFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public double paraKelvin() {
        return celsius + 273.15;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        double c = sc.nextDouble();

        Temperatura t = new Temperatura(c);

        System.out.println("Fahrenheit: " + t.paraFahrenheit() + " °F");
        System.out.println("Kelvin: " + t.paraKelvin() + " K");

        sc.close();
    }
}

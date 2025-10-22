import java.util.Scanner;

public class Musica {
    private String titulo;
    private int duracaoSegundos;

    public Musica(String titulo, int duracaoSegundos) {
        if (titulo == null || titulo.isEmpty()) throw new IllegalArgumentException("Título inválido!");
        if (duracaoSegundos <= 0) throw new IllegalArgumentException("Duração inválida!");
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
    }

    public String formatarDuracao() {
        int minutos = duracaoSegundos / 60;
        int segundos = duracaoSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Título da primeira música: ");
        String t1 = sc.nextLine();
        System.out.print("Duração em segundos: ");
        int d1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Título da segunda música: ");
        String t2 = sc.nextLine();
        System.out.print("Duração em segundos: ");
        int d2 = sc.nextInt();

        Musica m1 = new Musica(t1, d1);
        Musica m2 = new Musica(t2, d2);

        System.out.println(m1.titulo + " - " + m1.formatarDuracao());
        System.out.println(m2.titulo + " - " + m2.formatarDuracao());
        sc.close();
    }
}

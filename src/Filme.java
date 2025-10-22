import java.util.Scanner;

public class Filme {
    private String titulo;
    private double avaliacao;

    public Filme() { }

    public Filme(String titulo, double avaliacao) {
        setTitulo(titulo);
        setAvaliacao(avaliacao);
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isEmpty()) throw new IllegalArgumentException("Título inválido!");
        this.titulo = titulo;
    }

    public void setAvaliacao(double avaliacao) {
        if (avaliacao < 0 || avaliacao > 5) throw new IllegalArgumentException("Avaliação deve estar entre 0 e 5.");
        this.avaliacao = avaliacao;
    }

    public void exibir() {
        System.out.println("Filme: " + titulo + " | Avaliação: " + avaliacao + " ⭐");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o título do primeiro filme: ");
        String t1 = sc.nextLine();
        System.out.print("Digite a avaliação do primeiro filme (0 a 5): ");
        double a1 = sc.nextDouble();
        sc.nextLine(); // limpar buffer

        System.out.print("Digite o título do segundo filme: ");
        String t2 = sc.nextLine();
        System.out.print("Digite a avaliação do segundo filme (0 a 5): ");
        double a2 = sc.nextDouble();

        Filme f1 = new Filme(t1, a1);
        Filme f2 = new Filme(t2, a2);

        f1.exibir();
        f2.exibir();

        sc.close();
    }
}

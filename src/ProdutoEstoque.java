import java.util.Scanner;

public class ProdutoEstoque {
    private String nome;
    private int quantidade;

    public ProdutoEstoque(String nome, int quantidade) {
        if (nome == null || nome.isEmpty()) throw new IllegalArgumentException("Nome inválido!");
        if (quantidade < 0) throw new IllegalArgumentException("Quantidade inválida!");
        this.setNome(nome);
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) quantidade += qtd;
    }

    public void removerEstoque(int qtd) {
        if (qtd > 0 && quantidade - qtd >= 0) quantidade -= qtd;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do produto: ");
        String n = sc.nextLine();
        System.out.print("Quantidade inicial: ");
        int q = sc.nextInt();

        ProdutoEstoque produto = new ProdutoEstoque(n, q);

        System.out.print("Quantidade a adicionar: ");
        int add = sc.nextInt();
        produto.adicionarEstoque(add);

        System.out.print("Quantidade a remover: ");
        int rem = sc.nextInt();
        produto.removerEstoque(rem);

        System.out.println("Quantidade final: " + produto.quantidade);
        sc.close();
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}

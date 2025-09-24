public class ProdutoDesconto extends Produto {
    public ProdutoDesconto(String nome, double preco, int quantidadeEmEstoque) {
        super(nome, preco, quantidadeEmEstoque);
    }

    public void aplicarDesconto(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 50) {
            throw new IllegalArgumentException("Desconto deve estar entre 0 e 50.");
        }
        double desconto = getPreco() * (porcentagem / 100.0);
        setPreco(getPreco() - desconto);
    }

    public static void main(String[] args) {
        ProdutoDesconto p = new ProdutoDesconto("Celular", 2000.0, 10);
        System.out.println("Preço original: R$" + p.getPreco());
        p.aplicarDesconto(20);
        System.out.println("Preço com desconto: R$" + p.getPreco());
        try {
            p.aplicarDesconto(60);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
        try {
            p.aplicarDesconto(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
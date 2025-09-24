public class TestaProduto {
    public static void main(String[] args) {
        
        Produto p1 = new Produto("Arroz", 10.5, 20);
        System.out.println(p1.getNome() + " - R$" + p1.getPreco() + " - Estoque: " + p1.getQuantidadeEmEstoque());

        
        p1.setPreco(12.0);
        p1.setQuantidadeEmEstoque(15);
        p1.setNome("Feijão");
        System.out.println(p1.getNome() + " - R$" + p1.getPreco() + " - Estoque: " + p1.getQuantidadeEmEstoque());

        
        try {
            p1.setPreco(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            p1.setQuantidadeEmEstoque(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            p1.setNome("");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
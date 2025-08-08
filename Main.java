public class Main {

    
    static class Produto {
        String nome;
        double preco;

        Produto(String nome, double preco) {
            this.nome = nome;
            this.preco = preco;
        }
    }

    public static void main(String[] args) {
        
        Produto[] produtos = new Produto[5];

        produtos[0] = new Produto("Caneta", 3.50);
        produtos[1] = new Produto("Caderno", 15.00);
        produtos[2] = new Produto("Mochila", 120.00);
        produtos[3] = new Produto("Lápis", 1.20);
        produtos[4] = new Produto("Calculadora", 89.90);

        double soma = 0;

        System.out.println("Produtos com preço acima de R$ 50,00:\n");

      
        for (int i = 0; i < produtos.length; i++) {
            Produto p = produtos[i];

            
            if (p.preco > 50.0) {
                System.out.println(p.nome + " - R$ " + p.preco);
            }

            soma += p.preco;
        }

        
        double media = soma / produtos.length;
        System.out.printf("\nMédia dos preços: R$ %.2f\n", media);
    }
}

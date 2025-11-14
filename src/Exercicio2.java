import java.util.Scanner;

public class Exercicio2 {
    public static void main (){
        Scanner scanner = new Scanner(System.in);
        Produto[] estoque = new Produto[5];
        System.out.println("---------------- EXERCICIO 2: CONTROLE DE ESTOQUE ----------------");
        for (int i = 0; i < estoque.length ; i++) {
            System.out.println("-------- Produto " + (i + 1) + " --------");
            System.out.println("Nome: ");
            String nome = scanner.nextLine();
            System.out.println("Código: ");
            int codigo = scanner.nextInt();
            System.out.println("Quantidade: ");
            int quantidade = scanner.nextInt();
            scanner.nextLine();

            estoque[i] = new Produto(nome, codigo, quantidade);
        }

        System.out.println("\nDigite o NOME ou CÓDIGO do produto para pesquisar: ");
        String busca = scanner.nextLine();
        boolean encontrado = false;

        for (Produto p:estoque) {
            if (p.getNome().equalsIgnoreCase(busca) || String.valueOf(p.getCodigo()).equals(busca) ) {
                System.out.println("--- Produto Encontrado ---");
                System.out.println("Nome: " + p.getNome());
                System.out.println("Código: " + p.getCodigo());
                System.out.println("Estoque:  " + p.getQuantidade());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Produto não encontrado.");
        }

        System.out.println("\n----- Alerta de Reposição ---");
        for (Produto p:estoque) {
            if (p.getQuantidade() < 10) {
                System.out.println("URGENTE - O produto " + p.getNome() + " tem apenas " + p.getQuantidade() + " unidades disponiveis.");
            }
        }

        scanner.close();
    }
}

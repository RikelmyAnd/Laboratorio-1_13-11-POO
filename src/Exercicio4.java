import java.util.Scanner;

public class Exercicio4 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        RegistroVendas[] mes = new RegistroVendas[30];
        double totalVendas = 0;

        System.out.println("---------------- EXERCICIO 4: REGISTRO DE VENDAS MENSAIS  ----------------");
        System.out.println("--- Registro de Vendas Mensais ---");

        for (int i = 0; i < mes.length; i ++) {
            int dia = i + 1;
            System.out.println("Digite o valor da venda do  dia " + dia + ": ");
            double valor  = scanner.nextDouble();

            mes [i] = new RegistroVendas(dia, valor);
            totalVendas += valor;
        }

        double mediaMensal = totalVendas / mes.length;
        System.out.printf("\nTotal de Vendas: R$ %.2f", totalVendas);
        System.out.printf("\nMedia de Vendas Diarias: R$ %.2f", mediaMensal);

        System.out.println("\n--- Relátorio de Desempenho ---");

        System.out.println("Dias ACIMA da média: ");
        for (RegistroVendas venda : mes) {
            if (venda.getValorVenda() > mediaMensal) {
                System.out.println("Dia " + venda.getDiaDoMES() + ": R$" + venda.getValorVenda());
            }
        }

        System.out.println("Dias ABAIXO da média:  ");
        for (RegistroVendas venda : mes) {
            if  (venda.getValorVenda() < mediaMensal) {
                System.out.println("Dia " + venda.getDiaDoMES() +  ":  R$" + venda.getValorVenda());
            }
        }

        scanner.close();
    }
}

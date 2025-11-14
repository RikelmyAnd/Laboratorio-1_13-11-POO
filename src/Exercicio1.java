import java.util.Scanner;

public class Exercicio1 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

//EXERCICIO 1: GERENCIAMENTO DE NOTAS
        Aluno [] turma = new Aluno[10];
        double somaNotas = 0;

        System.out.println("---------------- EXERCICIO 1: GERENCIAMENTO DE NOTAS ----------------");

        for (int i = 0; i < turma.length; i++){
            System.out.println("Digite o NOME do aluno " + (i+1) + ":");
            String nome = scanner.nextLine();

            System.out.println("Digite a NOTA ( 0 - 100 ) do aluno " + (i+1) + ":");
            double nota = scanner.nextDouble();

            scanner.nextLine();

            turma [i] = new Aluno(nome, nota);
            somaNotas += nota;
        }

        double media = somaNotas / turma.length;

        System.out.println("\n--- RELATÓRIO ---");
        System.out.println("Média da turma: " + media);
        System.out.println("\nLista de Aprovados: ");

        for (Aluno a : turma) {
            if (a.getNota() >= 60) {
                System.out.println( a.getNome() + ": Aprovado (" + a.getNota() +")");
            } else {
                System.out.println( a.getNome() + ": Reprovado (" + a.getNota() +")");
            }
        }
        scanner.close();

    }
}
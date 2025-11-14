import java.util.Scanner;

public class Exercicio3 {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);
        DiaTemperatura [] semana = new DiaTemperatura[7];
        double somaDasTemperaturas = 0;

        System.out.println("---------------- EXERCICIO 3: ANALISE DE TEMPERATURAS  ----------------");
        System.out.println("\n--- Registro das Temperaturas ---");

        for (int i = 0; i  < semana.length; i++){
            System.out.println("Digite o dia da semana (ex: Segunda, Terça, etc.):");
            String dia =  scanner.nextLine();
            System.out.println("Digite a temperatura para " + dia + ":");
            double temperatura =  scanner.nextDouble();

            scanner.nextLine();

            semana [i] = new DiaTemperatura(dia, temperatura);
            somaDasTemperaturas += temperatura;
        }

        double media = somaDasTemperaturas / semana.length;
        System.out.printf("\nTemperatura Média da Semana:  %.2f°C\n", media);

        DiaTemperatura diaMaisQuente = semana[0];
        DiaTemperatura diaMaisFrio = semana[0];

        for (int i = 1; i < semana.length; i++) {
            if (semana[i].getTemperatura() > diaMaisQuente.getTemperatura()){
                diaMaisQuente = semana[i];
            }
            if (semana[i].getTemperatura() < diaMaisFrio.getTemperatura()){
                diaMaisFrio = semana[i];
            }
        }

        System.out.println("Dia mais Quente: " + diaMaisQuente.getDiaSemana() + " ("  + diaMaisQuente.getTemperatura() +  "°C)");
        System.out.println("Dia mais Frio: " + diaMaisFrio.getDiaSemana() + " ("  + diaMaisFrio.getTemperatura() +  "°C)");

        scanner.close();


    }
}

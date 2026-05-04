import java.util.Scanner;

public class Questao3 {
    public static void main(String[] args) {
        Double temperatura;
        Double umidade;
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a temperatura (C): ");
        temperatura = input.nextDouble();
        System.out.print("Digite a umidade (%): ");
        umidade = input.nextDouble();

        if (temperatura > 35 && umidade < 20) {
            System.out.println("PERIGO CRÍTICO!");
        }
        else if (temperatura > 35 || umidade < 20) {
            System.out.println("ALERTA!");
        }
        else {
            System.out.println("Sistema Estável.");
        }


    }
}

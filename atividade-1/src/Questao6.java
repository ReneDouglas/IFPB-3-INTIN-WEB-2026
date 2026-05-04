import java.util.Scanner;

public class Questao6 {
    public static void main(String[] args) {
        Integer numero = 0;
        Integer soma = 0;
        Integer qtdePares = 0;
        Integer qtdeImpares = 0;

        do {
            Scanner ler = new Scanner(System.in);
            System.out.print("Digite um numero: ");
            numero = ler.nextInt();
            soma += numero;

            if (numero % 2 == 0) {
                qtdePares++;
            }
            else {
                qtdeImpares++;
            }


        } while (numero != 0);

    }
}

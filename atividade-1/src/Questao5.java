import java.util.Scanner;

public class Questao5 {
    public static void main(String[] args) {

        Integer inicio;
        Integer fim;
        Scanner ler = new Scanner(System.in);

        System.out.println("Digite o número inicial: ");
        inicio = ler.nextInt();
        System.out.println("Digite o número final: ");
        fim = ler.nextInt();

        if(inicio > fim){
            System.out.println("O valor inicial deve ser menor que o final.");
        }

        for (int i = inicio; i <= fim; i++) {
            System.out.println("De" + i + " até " + fim);
        }

        // Com While

        while(inicio <= fim){
            System.out.println("De " + inicio + " até " + fim);
            inicio++;
        }


    }
}

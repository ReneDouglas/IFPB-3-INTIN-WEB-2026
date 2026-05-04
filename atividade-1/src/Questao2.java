import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {
        Integer idade;
        Boolean isEstudante;

        Scanner input = new Scanner(System.in);
        System.out.print("Digite sua Idade: ");
        idade = input.nextInt();

        System.out.print("Você é estudante? ");
        isEstudante = input.nextBoolean();

        if (idade < 12 || idade >= 60 || isEstudante) {
            System.out.println("Meia-entrada");
        }
        else {
            System.out.println("Valor Integral");
        }



    }
}

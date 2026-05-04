import java.util.Scanner;

public class Questao4 {
    public static void main(String[] args) {
        Integer ladoA;
        Integer ladoB;
        Integer ladoC;
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o numero do lado A: ");
        ladoA = input.nextInt();
        System.out.print("Digite o numero do lado B: ");
        ladoB = input.nextInt();
        System.out.print("Digite o numero do lado C: ");
        ladoC = input.nextInt();

        if (
                ((ladoA + ladoB) > ladoC) &&
                ((ladoA + ladoC) > ladoB) &&
                ((ladoB + ladoC) > ladoA)
        )
        {
            if (
                    ladoA == ladoB &&
                    ladoA == ladoC &&
                    ladoB == ladoC
            ) {
                System.out.println("Triângulo Equilátero.");
            }
            else if
            (
                    ladoA == ladoB ||
                    ladoA == ladoC ||
                    ladoB == ladoC
            ) {
                System.out.println("Triângulo Isósceles.");
            } else {
                System.out.println("Triângulo Escaleno.");
            }
        }
        else {
            System.out.println("Não é um triângulo válido!");
        }
    }
}

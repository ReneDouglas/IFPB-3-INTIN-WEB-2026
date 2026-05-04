import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Questao1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Digite a sua média: ");
        Double media = input.nextDouble();
        System.out.println("Digite a sua renda: ");
        Double rendaFamiliar = input.nextDouble();

        if (media >= 8.5 && rendaFamiliar <= 1500){
            System.out.println("Candidato Elegível");
        }
        else {
            System.out.println("Candidato não elegível");
        }
                //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.




    }
}
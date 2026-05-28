import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(
                new Funcionario(
                        "rene",
                        1000.00)
        );
        funcionarios.add(
                new Funcionario(
                        "gabriel",
                        5000.00)
        );
        funcionarios.add(
                new Funcionario(
                        "ana livia",
                        10000.00)
        );
        System.out.println("-- Lista --");
        for(Funcionario funcionario : funcionarios){
            System.out.println("nome: "  + funcionario.nome);
            System.out.println("salario: " + funcionario.salario);
        }

    }
}
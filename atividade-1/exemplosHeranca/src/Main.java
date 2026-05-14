import atividade1.Analista;
import atividade1.Desenvolvedor;
import atividade1.Gerente;
import atividade1.Tecnico;
import exemplo1.Carro;
import exemplo1.Veiculo;
import exemplo2.Cachorro;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Double salarioBase = 1500.00;

        Desenvolvedor dev = new Desenvolvedor("rene",
                "123456",
                salarioBase,
                50.00,
                30);
        Gerente gerente = new Gerente("gabriel",
                "90909090",
                salarioBase,
                2000.00);
        Analista analista = new Analista("Isabele",
                "98765",
                salarioBase,
                500.00,
                3);
        Tecnico tecnico = new Tecnico("Caue",
                "878787",
                salarioBase,
                200.00,
                5);
        Tecnico tecnico2 = new Tecnico("Kaua",
                "111111",
                salarioBase,
                200.00,
                15);

        dev.exibirInfos();
        gerente.exibirInfos();
        analista.exibirInfos();
        tecnico.exibirInfos();
        tecnico2.exibirInfos();

    }
}
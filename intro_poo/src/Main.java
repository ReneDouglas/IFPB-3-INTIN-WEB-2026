import entidades.Dono;
import entidades.Endereco;
import entidades.Veiculo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Endereco endereco = new Endereco();
        endereco.rua = "Rua central";
        endereco.bairro = "Bairro central";
        endereco.cidade = "Cajazeiras";
        endereco.numero = 12345;

        Endereco endereco2 = new Endereco();
        endereco2.rua = "Rua da Lama";
        endereco2.bairro = "Bairro da Lama";
        endereco2.cidade = "Cajazeiras";
        endereco2.numero = 54321;

        Dono dono = new Dono();
        dono.nome = "Renê";
        dono.documento = "12345";
        dono.endereco = endereco2;

        Veiculo veiculo = new Veiculo();
        veiculo.dono = dono;
        veiculo.cor = "Vermelho";
        veiculo.marca = "Fiat";
        veiculo.modelo = "SUV";
        veiculo.setAno(2026);

        System.out.println(" -- INFORMACOES DO DONO -- ");
        System.out.println("Nome: " + dono.nome);
        System.out.println("Documento: " + dono.documento);
        System.out.println("Cidade: " + dono.endereco.cidade);
        System.out.println("Modelo: " + veiculo.modelo);



    }
}
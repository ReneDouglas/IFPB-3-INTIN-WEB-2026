package atividade1;

public class Desenvolvedor extends Funcionario{

    public Double valorHoraExtra;
    public Integer qtdeHorasExtras;

    public Desenvolvedor(String nome,
                         String matricula,
                         Double salarioBase,
                         Double valorHoraExtra,
                         Integer qtdeHorasExtras){
        super(nome, matricula, salarioBase);
        this.valorHoraExtra = valorHoraExtra;
        this.qtdeHorasExtras = qtdeHorasExtras;
    }

    @Override
    public Double calcularSalario() {
        Double salarioDev;
        Double bonificacao;
        bonificacao = valorHoraExtra * qtdeHorasExtras;
        salarioDev = salarioBase + bonificacao;
        return salarioDev;
    }

    @Override
    public void exibirInfos() {
        System.out.println("=== INFOS DEV ===");
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Salário Líquido: " + calcularSalario());

    }
}

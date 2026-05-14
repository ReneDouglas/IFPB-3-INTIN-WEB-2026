package atividade1;

public class Analista extends Funcionario {

    public Double adicionalProjeto;
    public Integer qtdeProjetos;

    public Analista(String nome,
                    String matricula,
                    Double salarioBase,
                    Double adicional,
                    Integer qtde) {
        super(nome, matricula, salarioBase);
        this.adicionalProjeto = adicional;
        this.qtdeProjetos = qtde;

    }

    @Override
    public Double calcularSalario() {
        Double salarioAnalista;
        Double bonificacao;
        bonificacao = adicionalProjeto * qtdeProjetos;
        salarioAnalista = salarioBase + bonificacao;
        return salarioAnalista;
    }

    @Override
    public void exibirInfos() {
        System.out.println("=== INFOS ANALISTA ===");
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Salário Líquido: " + calcularSalario());
    }
}

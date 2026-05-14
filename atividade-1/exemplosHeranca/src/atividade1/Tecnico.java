package atividade1;

public class Tecnico extends Funcionario {

    public Double bonusCert;
    public Integer qtdeCertificados;

    public Tecnico(String nome,
                   String matricula,
                   Double salarioBase,
                   Double bonus,
                   Integer qtde) {
        super(nome, matricula, salarioBase);
        this.bonusCert = bonus;
        this.qtdeCertificados = qtde;
    }

    @Override
    public Double calcularSalario() {
        Double salarioTecnico;
        Double bonificacao;
        bonificacao = bonusCert * qtdeCertificados;
        salarioTecnico = salarioBase + bonificacao;
        return salarioTecnico;
    }

    @Override
    public void exibirInfos() {
        System.out.println("=== INFOS TECNICO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Salário Líquido: " + calcularSalario());
    }
}

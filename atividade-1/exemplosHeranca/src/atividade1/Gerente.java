package atividade1;

public class Gerente extends Funcionario {

    public Double bonificacao;

    public Gerente(String nome,
                   String matricula,
                   Double salarioBase,
                   Double bonus) {
        super(nome, matricula, salarioBase);
        this.bonificacao = bonus;
    }

    @Override
    public Double calcularSalario() {
        Double salarioGerente;
        salarioGerente = salarioBase + bonificacao;
        return salarioGerente;
    }

    @Override
    public void exibirInfos() {
        System.out.println("=== INFOS GERENTE ===");
        System.out.println("Nome: " + nome);
        System.out.println("Matricula: " + matricula);
        System.out.println("Salário Líquido: " + calcularSalario());

    }
}

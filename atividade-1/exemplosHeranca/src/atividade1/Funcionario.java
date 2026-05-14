package atividade1;

public abstract class Funcionario {
    public String nome;
    public String matricula;
    public Double salarioBase;

    public Funcionario(String nome,
                       String matricula,
                       Double salarioBase) {
        this.nome = nome;
        this.matricula = matricula;
        this.salarioBase = salarioBase;
    }

    public abstract Double calcularSalario();
    public abstract void exibirInfos();
}

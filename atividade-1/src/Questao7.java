public class Questao7 {
    public static void main(String[] args) {
        Double valorHora = 60.0;
        Double qtdeHoras = 160.0;
        Double salarioBruto = valorHora * qtdeHoras;
        Double ir = 0.0;

        // 1. Definindo a porcentagem do IR com base no salário bruto
        if (salarioBruto <= 900.0) {
            ir = 0.0;
        } else if (salarioBruto <= 1500.0) {
            ir = 0.05;
        } else if (salarioBruto <= 2500.0) {
            ir = 0.10;
        } else {
            ir = 0.20;
        }

        // 2. Calculando os descontos
        Double valorIR = salarioBruto * ir;
        Double valorSindicato = salarioBruto * 0.03;
        Double valorFGTS = salarioBruto * 0.11; // O FGTS geralmente não é descontado do salário, mas calculado sobre ele

        // 3. Calculando o Salário Líquido
        // Subtraímos o IR e o Sindicato (FGTS é depósito da empresa)
        Double salarioLiquido = salarioBruto - valorIR - valorSindicato;

        System.out.println("Salário Bruto: R$ " + salarioBruto);
        System.out.println("Desconto IR: R$ " + valorIR);
        System.out.println("Desconto Sindicato: R$ " + valorSindicato);
        System.out.println("FGTS (Depósito): R$ " + valorFGTS);
        System.out.println("Salário Líquido: R$ " + salarioLiquido);
    }
}
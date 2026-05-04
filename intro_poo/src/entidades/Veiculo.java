package entidades;

public class Veiculo {
    private int ano;
    public String cor;
    public String marca;
    public String modelo;
    public Dono dono;

    // Metodo Construtor
    public Veiculo() {
    }
    public Veiculo(int ano,
                   String cor,
                   String marca,
                   String modelo
    ) {}
    public void acelerar() {}
    public void parar() {}
    public void cadastrar(){}

    public Integer getAno() {
        if (this.dono == null) {
            return null;
        }
        return ano;
    }
    public void setAno(Integer ano) {
        if (ano > 2026) {
            System.out.println("Veiculo ano maior que 2026");
        } else {
            this.ano = ano;
        }
    }
}

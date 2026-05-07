import java.util.List;

public class Categoria {
    public Integer codigo;
    public String nome;
    public List<Livro> livros;

    public Categoria(){
    }
    public Categoria(Integer codigo, String nome){
        this.codigo = codigo;
        this.nome = nome;
    }

    public void cadastrar(){}
}

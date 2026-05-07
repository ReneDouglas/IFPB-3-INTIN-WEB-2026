import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Emprestimo {
    public Integer codigo;
    public LocalDate dataEmprestimo;
    public LocalDate dataDevolucao;
    public List<Livro> livros;
    public Cliente cliente;
    public Multa multa;

    public Emprestimo(){}

    public void emprestarLivros(){}
    public void devolverLivros(){}
}

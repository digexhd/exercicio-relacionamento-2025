import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigo;
    private List<Aluno> alunos; // agregação

    public Turma(String codigo) {
        this.codigo = codigo;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno a) {
        alunos.add(a);
    }

    public void listarAlunos() {
        System.out.println("Turma " + codigo + " - Alunos:");
        for (Aluno a : alunos) {
            System.out.println("- " + a.getNome());
        }
    }
}

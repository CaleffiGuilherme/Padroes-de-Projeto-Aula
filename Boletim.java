import java.util.ArrayList;
import java.util.List;

public class Boletim {
    private Aluno aluno;
    private List<Disciplina> disciplinas;

    public Boletim(Aluno aluno) {
        this.aluno = aluno;
        this.disciplinas = new ArrayList<>();
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        this.disciplinas.add(disciplina);
    }

    public void imprimirBoletim() {
        System.out.println("=== Boletim do(a) Aluno(a): " + aluno.getNome() + " ===");
        for (Disciplina disciplina : disciplinas) {
            String status = disciplina.estaAprovado() ? "APROVADO" : "REPROVADO";
            System.out.println("- " + disciplina.getNome() + " -> Status: " + status);
        }
        System.out.println("=====================================");
    }
}

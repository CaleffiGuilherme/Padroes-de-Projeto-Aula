public class DisciplinaGraduacao extends Disciplina {
    private double[] notas;

    public DisciplinaGraduacao(String nome, double[] notas) {
        super(nome);
        this.notas = notas;
    }

    @Override
    public boolean estaAprovado() {
        double soma = 0;
        for (double n : notas) {
            soma += n;
        }
        return (soma / notas.length) >= 7.0;
    }
}

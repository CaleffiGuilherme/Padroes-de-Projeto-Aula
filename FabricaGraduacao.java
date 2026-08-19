public class FabricaGraduacao implements IFabricaDisciplina {
    private String nome;
    private double[] notas;

    public FabricaGraduacao(String nome, double[] notas) {
        this.nome = nome;
        this.notas = notas;
    }

    @Override
    public Disciplina criarDisciplina() {
        return new DisciplinaGraduacao(this.nome, this.notas);
    }
}

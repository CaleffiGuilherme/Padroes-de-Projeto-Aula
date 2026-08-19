public class FabricaEspecializacao implements IFabricaDisciplina {
    private String nome;
    private String[] conceitos;

    public FabricaEspecializacao(String nome, String[] conceitos) {
        this.nome = nome;
        this.conceitos = conceitos;
    }

    @Override
    public Disciplina criarDisciplina() {
        return new DisciplinaEspecializacao(this.nome, this.conceitos);
    }
}

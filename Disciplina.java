public abstract class Disciplina implements IAvaliacao {
    protected String nome;

    public Disciplina(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}

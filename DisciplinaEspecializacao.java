public class DisciplinaEspecializacao extends Disciplina {
    private String[] conceitos;

    public DisciplinaEspecializacao(String nome, String[] conceitos) {
        super(nome);
        this.conceitos = conceitos;
    }

    @Override
    public boolean estaAprovado() {
        for (String c : conceitos) {
            if (c.equalsIgnoreCase("D")) {
                return false;
            }
        }
        return true;
    }
}

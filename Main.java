public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("João");
        Boletim boletim = new Boletim(aluno1);

        IFabricaDisciplina fabricaCalculo = new FabricaGraduacao("Cálculo 1", new double[]{7.5, 6.0, 8.0});
        IFabricaDisciplina fabricaAgil = new FabricaEspecializacao("Gestão Ágil", new String[]{"A", "B", "C"});
        IFabricaDisciplina fabricaInovacao = new FabricaEspecializacao("Inovação", new String[]{"A", "D", "B"});

        boletim.adicionarDisciplina(fabricaCalculo.criarDisciplina());
        boletim.adicionarDisciplina(fabricaAgil.criarDisciplina());
        boletim.adicionarDisciplina(fabricaInovacao.criarDisciplina());

        boletim.imprimirBoletim();
    }
}

public class Main {
    public static void main(String[] args) {

        //Associacao
        Professor p = new Professor("pedro");
        Curso c = new Curso("informatica", p);
        c.exibirInfo();

        System.out.println("---------------------------");

        //Agregacao
        Turma t = new Turma("3A");
        Aluno a1 = new Aluno("diego");
        Aluno a2 = new Aluno("ronald");

        t.adicionarAluno(a1);
        t.adicionarAluno(a2);

        t.listarAlunos();

        System.out.println("---------------------------");

        //Composicao
        a1.getBoletim().setMedia(8.5);
        System.out.println("Boletim do aluno " + a1.getNome() + ": média = " +
                a1.getBoletim().getMedia());

        System.out.println("---------------------------");

        //Interface
        IAvaliacao prova = new Prova();
        IAvaliacao trabalho = new Trabalho();

        prova.avaliar();
        trabalho.avaliar();
    }
}

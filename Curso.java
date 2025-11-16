public class Curso {
    private String nome;
    private Professor professor; //associacao

    public Curso(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;
    }

    public void exibirInfo() {
        System.out.println("Curso: " + nome);
        System.out.println("Professor: " + professor.getNome());
    }
}

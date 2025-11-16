public class Aluno {
    private String nome;
    private Boletim boletim; //composicao

    public Aluno(String nome) {
        this.nome = nome;
        this.boletim = new Boletim(); //nasce junto
    }

    public String getNome() {
        return nome;
    }

    public Boletim getBoletim() {
        return boletim;
    }
}

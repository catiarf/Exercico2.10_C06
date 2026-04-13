package br.inatel.poo.turmas;

public class Turma {

    private int quantidadeAlunos;
    private Aluno[] alunos;

    public Turma() {
        this.alunos = new Aluno[100];
        this.quantidadeAlunos = 0;
    }

    public void adicionarAluno(Aluno aluno) {
        alunos[quantidadeAlunos] = aluno;
        quantidadeAlunos++;
    }

    public void listarAlunos() {
        System.out.println("===== LISTA DE ALUNOS =====");
        for (int i = 0; i < quantidadeAlunos; i++) {
            alunos[i].mostraInfo();
        }
    }

    public Aluno buscarMelhorAluno() {
        Aluno melhor = alunos[0];

        for (int i = 1; i < quantidadeAlunos; i++) {
            if (alunos[i].getMedia() > melhor.getMedia()) {
                melhor = alunos[i];
            }
        }
        return melhor;
    }
}
package br.inatel.poo;

import br.inatel.poo.turmas.Aluno;
import br.inatel.poo.turmas.Turma;

public class Main {

    public static void main(String[] args) {
        Aluno a1 = new Aluno("Cátia", "2026001", new double[]{8.0, 7.5, 9.0});
        Aluno a2 = new Aluno("Cauã", "2026002", new double[]{6.0, 5.5, 7.0});
        Aluno a3 = new Aluno("Flávio", "2026003", new double[]{9.5, 10.0, 9.0});

        Turma turma = new Turma();

        turma.adicionarAluno(a1);
        turma.adicionarAluno(a2);
        turma.adicionarAluno(a3);

        turma.listarAlunos();

        Aluno melhor = turma.buscarMelhorAluno();

        System.out.println("===== MELHOR ALUNO =====");
        System.out.println("Nome: " + melhor.getNome());
        System.out.println("Média: " + melhor.getMedia());
    }
}
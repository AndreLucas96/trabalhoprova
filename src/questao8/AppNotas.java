package questao8;

import java.util.Scanner;

public class AppNotas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Aluno[] alunos = new Aluno[3];

        for (int i = 0; i < alunos.length; i++) {
            System.out.println("--- Cadastro do Aluno " + (i + 1) + " ---");
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Nota 1: ");
            double nota1 = scanner.nextDouble();

            System.out.print("Nota 2: ");
            double nota2 = scanner.nextDouble();

            System.out.print("Nota 3: ");
            double nota3 = scanner.nextDouble();
            scanner.nextLine();

            alunos[i] = new Aluno(nome, nota1, nota2, nota3);
        }

        int aprovados = 0;
        int recuperacao = 0;
        int reprovados = 0;

        System.out.println("\n--- Boletim da Turma ---");
        for (int i = 0; i < alunos.length; i++) {
            System.out.println(alunos[i].toString());

            String situacao = alunos[i].obterSituacao();
            if (situacao.equals("aprovado")) {
                aprovados++;
            } else if (situacao.equals("em recuperação")) {
                recuperacao++;
            } else {
                reprovados++;
            }
        }

        System.out.println("\n--- Resumo Final ---");
        System.out.println("Quantidade de alunos aprovados: " + aprovados);
        System.out.println("Quantidade de alunos em recuperação: " + recuperacao);
        System.out.println("Quantidade de alunos reprovados: " + reprovados);

    }
}
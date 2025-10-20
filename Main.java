import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ArrayList<Aluno> alunos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 5; i++) {
            System.out.println("Informe o nome do aluno " + (i + 1) + ": ");
            String nome = sc.nextLine();

            System.out.println("Informe a nota do aluno " + (i + 1) + ": ");
            double nota = sc.nextDouble();
            sc.nextLine();

            alunos.add(new Aluno(nome, nota));
        }

        System.out.println("\nLista completa de alunos:");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }

        System.out.println("\nAlunos aprovados (nota >= 7):");
        for (Aluno aluno : alunos) {
            if (aluno.getNota() >= 7) {
                System.out.println(aluno);
            }
        }

        System.out.println("\nInforme o nome do aluno que deseja remover: ");
        String nomeParaRemover = sc.nextLine();

        Iterator<Aluno> iterator = alunos.iterator();
        boolean encontrado = false;
        while (iterator.hasNext()) {
            Aluno aluno = iterator.next();
            if (aluno.getNome().equalsIgnoreCase(nomeParaRemover)) {
                iterator.remove();
                encontrado = true;
                System.out.println("Aluno removido com sucesso!");
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Aluno não encontrado.");
        }

        System.out.println("\nLista atualizada de alunos:");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }

        sc.close();
    }
}
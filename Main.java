import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> alunos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
       
        System.out.println("--- 🎓 GESTÃO DE ALUNOS UNICESUMAR ---");
       
        // Adicionando alguns nomes iniciais para o sistema não começar vazio
        alunos.add("Leanes Lima");
        alunos.add("João Silva");

        System.out.println("Alunos já matriculados: " + alunos);
       
        System.out.print("\nDigite o nome do novo aluno para matricular: ");
        String novoAluno = scanner.nextLine();
       
        // Lógica de adição na lista
        alunos.add(novoAluno);
       
        System.out.println("\n✅ Matrícula realizada com sucesso!");
        System.out.println("Lista de presença atualizada: " + alunos);
        System.out.println("---------------------------------------");
    }
}

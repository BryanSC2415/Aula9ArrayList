package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class listPesquisaAlunos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();
        while (true) {
            System.out.println("Quantos nomes deseja inserir?");
            int qtd = sc.nextInt();
            sc.nextLine();
            for (int i = 0; i < qtd; i++) {
                System.out.println("Digite o " + (i + 1) + "° nome: ");
                String aura = sc.nextLine();
                lista.add(aura);
            }
            System.out.println("Digite o nome do aluno que deseja procurar: ");
            String busca = sc.nextLine();

            if (lista.contains(busca)) {
                int posicao = lista.indexOf(busca);
                System.out.println("Aluno encontrado!");
                System.out.println("Aluno se encontra na posição: " + (posicao + 1));
            } else {
                System.out.println("Aluno não encontrado.");
            }
            System.out.println("Deseja continuar? 1- Sim; 2- Não.");
            int cont = sc.nextInt();
            if (cont == 2) {
                System.out.println("Valeu!");
                return;
            }
        }
    }
}

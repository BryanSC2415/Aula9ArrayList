package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class listRemover {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();
        while (true) {
            System.out.println("   Lista de números: ");
            System.out.println("1- Adicionar números.");
            System.out.println("2- Remover um número.");
            System.out.println("3- Verificar tamanho da lista.");
            System.out.println("4- Sair.");
            int r = sc.nextInt();
            switch (r) {
                case 1:
                    System.out.println("Quantos números deseja colocar dentro da lista?");
                    int ego = sc.nextInt();
                    for (int i = 0; i < ego; i++) {
                        System.out.println("Digite os números: ");
                        int aura = sc.nextInt();
                        lista.add(String.valueOf(aura));
                    }
                    System.out.println(lista);
                    break;
                case 2:
                    System.out.println("Qual casa deseja remover?");
                    int remove = sc.nextInt();
                    lista.remove(remove-1);
                    System.out.println(lista);
                    break;
                case 3:
                    System.out.println("A lista tem "+lista.size()+" números");
                    System.out.println(lista);
                    break;
                case 4:
                    System.out.println("Valeu!");
                    return;
            }

        }
    }
}
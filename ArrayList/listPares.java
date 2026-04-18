package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class listPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lista = new ArrayList<>();
        ArrayList<Integer> listapares = new ArrayList<>();
        int conta = 1;
        while (conta == 1){
            System.out.println("Quantos números deseja colocar dentro da lista? Digite 0 para sair.");
                int rodar = sc.nextInt();
                if (rodar == 0) {
                    conta++;
                }
                for (int i = 0; i < rodar; i++) {
                    System.out.println("Digite o "+(i+1)+"° número: ");
                    int aura = sc.nextInt();
                    lista.add(aura);
                }
            for (int i = 0; i < lista.size(); i++) {
                if (lista.get(i) % 2 == 0) {
                    listapares.add(lista.get(i));
                } 
            }
                System.out.println("Lista completa: "+lista);
                System.out.println("Lista dos números pares: "+listapares);
            }
        System.out.println("Valeu!");
    }
}

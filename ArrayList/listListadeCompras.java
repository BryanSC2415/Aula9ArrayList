package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class listListadeCompras {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> listas = new ArrayList<>();
        System.out.println("Digite os itens da sua lista: ");
        for (int i = 0; i <= 2; i++) {

            String lista = sc.nextLine();
            listas.add(lista);

        }
        System.out.println("Lista de compras: ");
        for (String arrayaura : listas){
            System.out.println(arrayaura);
        }
    }
}

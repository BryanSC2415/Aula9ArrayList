package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class listTamanho {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();
        lista.add("a");
        lista.add("b");
        lista.add("c");
        lista.add("d");
        System.out.println(lista.size());
    }
 
}

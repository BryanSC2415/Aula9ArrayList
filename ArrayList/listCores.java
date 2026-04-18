package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class listCores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> lista = new ArrayList<>();
        lista.add("Vermelho");
        lista.add("Verde");
        lista.add("Azul");
        if (lista.contains("Amarelo")) {
            System.out.println("Amarelo está na lista.");
        } else {
            System.out.println("Amarelo não está na lista.");
        }
        
    }
  
}

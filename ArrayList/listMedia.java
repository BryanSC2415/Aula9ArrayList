package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class listMedia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> notas = new ArrayList<>();
        System.out.println("Quantas notas deseja inserir?");
        int not = sc.nextInt();
        for (int i = 0; i < not; i++) {
            System.out.println("Digite a "+(i+1)+"° nota");
            double nota = sc.nextDouble();
            notas.add(nota);
            
        }
        double soma = 0;
        for (int i = 0; i < notas.size(); i++) {
            soma += notas.get(i);
        }
        double media = soma / notas.size();
        System.out.println("Notas: "+ notas);
        System.out.println("Média: "+ media);
    }
}

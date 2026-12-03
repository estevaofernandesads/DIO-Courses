package Ex001ToEx010;

import java.util.Scanner;

public class Ex004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome da primeira pessoa: ");
        String name1 = sc.nextLine();
        System.out.println("Informe a idada da primeira pessoa: ");
        int idade1 = sc.nextInt();
        sc.nextLine();
        System.out.println("Informe o nome da segunda pessoa: ");
        String name2 = sc.nextLine();
        System.out.println("Informe a idada da segunda pessoa: ");
        int idade2 = sc.nextInt();
        double razao;

        if(idade1 > idade2){
            razao = (double) idade1/idade2;
        } else {
            razao = (double) idade2/idade1;
        }

        System.out.printf("Esta é a razão entre as idades de %s e %s %f", name1, name2, razao);

        sc.close();
    }
}

package Class001ToClass010;

import java.util.Scanner;

public class Class006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe seu nome:");
        String name = sc.nextLine();
        System.out.println("Informe sua idade:");
        int age = sc.nextInt();


        if (age >= 18) {
            System.out.printf("Bem vindo %s %n", name);
            System.out.printf("Com %d anos você pode dirigir %n", age);
        } else {
            System.out.printf("Bem vindo %s %n", name);
            System.out.printf("Com %d anos não pode dirigir! %n", age);
        }

        System.out.println("Fim da execução");

        sc.close();
    }
}

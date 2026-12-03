package Ex001ToEx010;

import java.util.Scanner;

public class Ex002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o lado do quadrado:");
        int side = sc.nextInt();
        double area = Math.pow(side, 2);

        System.out.printf("Area do quadrado é: %.2f", area);

        sc.close();
    }
}

package Ex001ToEx010;

import java.util.Scanner;

public class Ex003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o valor da base:");
        int base = sc.nextInt();
        System.out.println("Informe o valor da altura:");
        int height = sc.nextInt();
        int areaRectangle = base * height;

        System.out.printf("A area do retangulo é: %d", areaRectangle);

        sc.close();
    }
}

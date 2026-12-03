package Ex001ToEx010;

import java.time.Year;
import java.util.Scanner;

public class Ex001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome:");
        String name = sc.nextLine();
        System.out.println("Informe o ano de nascimento:");
        int year = sc.nextInt();
        int anoAtual = Year.now().getValue();
        int yearsOld = anoAtual - year;

        System.out.printf("Olá %s, você tem %d anos", name, yearsOld);

        sc.close();
    }
}

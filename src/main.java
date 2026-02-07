import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("faktoriyel degerini girin :");
        int n = input.nextInt();
        int faktoriyel = 1;

        System.out.print("diger faktoriyel degerini girin :");
        int r = input.nextInt();
        int rfaktoriyel = 1;

        if (r > n) {
            System.out.println("r, n'den buyuk olamaz!");
            return;
        }

        int nr = n - r;
        int nrfaktoriyel = 1;


        for (int i = 1; i <= n; i++) {
            faktoriyel *= i;
        }
        for (int i  = 1; i <= r; i++) {
            rfaktoriyel *= i;
        }
        for (int i = 1; i <= nr; i++) {
            nrfaktoriyel *= i;

        }
        int kombinasyon = faktoriyel / (rfaktoriyel * nrfaktoriyel);
        System.out.println(kombinasyon);

    }
}
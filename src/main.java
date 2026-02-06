import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int toplam = 0;
        int sayi;

        while (true) {
            System.out.print("deger giriniz : ");
            sayi = input.nextInt();

            if (sayi % 2 == 0 || sayi % 4 == 0) {
                toplam += sayi;
                System.out.println("Toplam: " + toplam);
            } else {
                break;
            }
        }

        System.out.println("Program bitti. Toplam = " + toplam);






    }
}
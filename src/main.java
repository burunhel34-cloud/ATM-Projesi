import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("taban degerini girin :");
        int taban = input.nextInt();

        System.out.print("us degerini girin :");
        int us = input.nextInt();
        int sonuc = 1;

        for (int i = 1; i <= us; i++) {
            sonuc *= taban;
        }
        System.out.println(sonuc);



    }
}
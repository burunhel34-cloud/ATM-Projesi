import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String kullaniciadi, parola;

        int girissayisi = 3;
        int hesapbakiyesi = 1500;
        int secme;
        int devam;

        while (girissayisi > 0) {
            System.out.print("kullanici adinizi giriniz : ");
            kullaniciadi = input.nextLine();

            System.out.print("parolanizi giriniz : ");
            parola = input.nextLine();

            if (kullaniciadi.equals("batuhan") && parola.equals("123")) {
                System.out.println("\nsisteme giris basarili");

                do {
                    System.out.println("\nYapacaginiz islemi seciniz :\n" +
                                    "1- Para yatirma\n" +
                                    "2- Para cekme\n" +
                                    "3- Bakiye sorgulama\n" +
                                    "4- Cikis yapma"
                    );

                    secme = input.nextInt();

                    switch (secme) {
                        case 1:
                            System.out.print("Ne kadar yatirmak istersiniz : ");
                            int yatirilanpara = input.nextInt();
                            hesapbakiyesi += yatirilanpara;
                            System.out.println("Guncel bakiyeniz : " + hesapbakiyesi);
                            break;

                        case 2:
                            System.out.print("Ne kadar cekmek istersiniz : ");
                            int cekilenpara = input.nextInt();

                            if (cekilenpara > hesapbakiyesi) {
                                System.out.println("Bakiyeniz yetersiz !");
                            } else {
                                hesapbakiyesi -= cekilenpara;
                                System.out.println("Guncel bakiyeniz : " + hesapbakiyesi);
                            }
                            break;

                        case 3:
                            System.out.println("Bakiyeniz : " + hesapbakiyesi);
                            break;

                        case 4:
                            System.out.println("Tekrar gorusmek uzere :D");
                            break;

                        default:
                            System.out.println("Gecersiz secim !");
                    }

                    if (secme != 4) {
                        System.out.println(
                                "\nBaska bir islem yapmak istiyor musunuz?\n" +
                                        "1- Evet\n" +
                                        "2- Hayir"
                        );

                        devam = input.nextInt();

                        if (devam == 2) {
                            System.out.println("Tekrar gorusmek uzere :D");
                            break;
                        }
                    }

                } while (secme != 4);

                break;

            } else {
                girissayisi--;
                System.out.println("Hatali kullanici adi veya sifre !\n" +
                                "Kalan hakkiniz : " + girissayisi
                );

                if (girissayisi == 0) {
                    System.out.println("Hesap bloke oldu, bankayi arayiniz.");
                }
            }
        }
    }
}
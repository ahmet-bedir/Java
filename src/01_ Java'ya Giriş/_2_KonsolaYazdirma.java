public class _2_KonsolaYazdirma {
    public static void main(String[] args) {
        String isim = "Ali";
        int yas = 25;
        double not = 3.75;

        System.out.println("Birinci satır");
        System.out.println("İkinci satır");
        System.out.println("Üçüncü satır");

        System.out.print("Merhaba ");
        System.out.print("Dünya");
        System.out.println("!");  // Son olarak alt satıra geç

        System.out.printf("Ad: %s, Yaş: %d, Not: %.2f%n", isim, yas, not);
    }
}

/*
 * println — Yazdırdıktan sonra, alt satıra geçer
 * 
 * print — Yazdırdıktan sonra, alt satıra geçmez
 * 
 * printf — Formatlı yazdırma
 * 
 * %s → String (metin)
 * 
 * %d → Integer (tam sayı)
 * 
 * %f → Float/Double (ondalıklı sayı)
 * 
 * %.2f → Ondalıklı sayı, virgülden sonra 2 basamak
 * 
 * %n → Yeni satır (platform bağımsız)
 
# Derleme ve Çalıştırma Süreci

HelloWorld.java  ──javac──>  HelloWorld.class  ──java──>   Ekran çıktısı
  (kaynak kod)                 (bytecode)                  "Merhaba Dünya!"
 */
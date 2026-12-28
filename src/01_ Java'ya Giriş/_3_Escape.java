public class _3_Escape {
    public static void main(String[] args) {
        // Yeni satır
        System.out.println("Birinci satır\nİkinci satır");

        // Tab (sekme)
        System.out.println("İsim:\tAli");
        System.out.println("Yaş:\t25");

        // Çift tırnak
        System.out.println("Java dedi ki: \"Merhaba!\"");

        // Backslash
        System.out.println("Dosya yolu: C:\\Users\\Ali");

        // Tek tırnak (char tipinde kullanılır)
        char cha = '\'';
        System.out.println(cha);
    }
}

/*
Escape Karakterleri

String içinde özel karakterler kullanmak istediğinde escape karakterleri kullanırsın. \ (backslash) ile başlarlar.

En çok kullanılan escape karakterleri:

Karakter	Anlamı
\n	        Yeni satır (new line)
\t	        Tab (sekme)
\"	        Çift tırnak
\\	        Backslash
\'	        Tek tırnak
\r	        Satır başı (carriage return)
*/

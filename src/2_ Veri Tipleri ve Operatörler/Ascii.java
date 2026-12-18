public class Ascii {
    public static void main(String[] args) {
        // for (int i = 0; i < 256; i++) {
        // System.out.println(i + " : " + (char) i);
        // }

        // char a = 'A';
        // System.out.println(a + ": " + (int) a); // 65
        //
        // char sifir = '0';
        // System.out.println(sifir + ": " + (int) sifir); // 48
        //
        // // Karakter aritmetiği
        // char b = (char) ('A' + 1);
        // System.out.println("A + 1 = " + b + " (" + (int) b + ")"); // 'B'

        // unicode
        char kr = '\u011F';
        System.out.println(kr + '\u011F');



        // String a = "A";
        // String s = "ş";
        // String c = "中";
        //
        // System.out.println(a.getBytes("UTF-8").length); // 1
        // System.out.println(s.getBytes("UTF-8").length); // 2
        // System.out.println(c.getBytes("UTF-8").length); // 3

        char turkce = 'ş';       // U+015F — 2 byte'a sığar
        char cin = '中';          // U+4E2D — 2 byte'a sığar
        char ascii = 'A';         // U+0041 — sorunsuz

        System.out.println(turkce); // ş
        System.out.println(cin);    // 中
    }
}

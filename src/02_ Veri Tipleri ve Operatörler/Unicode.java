import java.util.Locale;

public class Unicode {
    public static void main(String[] args) {
        // char a = '\u0041';    // 'A'
        // char sHarf = '\u015F'; // 'ş'
        // char omega = '\u03A9'; // 'Ω'
        
        // System.out.println(a);
        // System.out.println(sHarf);
        // System.out.println(omega);
        
        
        // System.out.println("Sat\u0131r 1\nSat\u0131r 2");
        // Satır 1
        // Satır 2
        
        // System.out.println("Tab\tAras\u0131");
        // Tab    Arası
        
        // System.out.println("\"T\u0131rnak i\u00E7inde\"");
        // "Tırnak içinde"
        
        
        /*
        Türkçe Karakter Sorunları

        İngilizcede:
        
        i → I (büyük)
        
        I → i (küçük)
        */
        String s = "milk"; // İngilizce kelime
        
        // Varsayılan locale Türkçe ise:
        System.out.println(s.toUpperCase()); 
        // "MILK" yerine "MİLK" olabilir! (i → İ)
        
        /*
        Türkçede:

        i → İ (büyük, noktalı)
        
        ı → I (büyük, noktasız)
        
        İ → i (küçük, noktalı)
        
        I → ı (küçük, noktasız)
        */

        String sehir = "istanbul";
        String bSehir = sehir.toUpperCase();
                   
        System.out.println(sehir + " <-> " + bSehir);  // ISTANBUL
        
        String sebze = "ISPANAK";
        String kSebze = sebze.toLowerCase();
        
        System.out.println(sebze  + " <-> " + kSebze);  // ispanak
        
        // Çözüm: Locale belirt.
        String lSehir = sehir.toUpperCase(new Locale("tr","TR"));
        String lSebze = sebze.toLowerCase(new Locale("tr","TR"));
        
        System.out.println(sehir + " <-> " + lSehir);  // İSTANBUL
        System.out.println(sebze + " <-> " + lSebze);  // ıspanak
        
    }
}
/*
Unicode Escape Sequence'ler
Java'da Unicode karakterlerini doğrudan kaynak kodda \\uXXXX formatıyla yazabilirsin.

Yaygın escape sequence'ler:

Escape	Karakter	  Açıklama
\n	    Yeni satır	Line feed
\r	    Satır başı	Carriage return
\t	    Tab	       Yatay tab
\\	    \	         Ters eğik çizgi
\"	    "	         Çift tırnak
\'	    '	         Tek tırnak
\\uXXXX	Unicode	   4 haneli hex code point


*/
public class _4_TextBlock {
    public static void main(String[] args) {
        // Eski yöntem — escape karakterleriyle
        String eskiYontem = "{\n" +
                "  \"isim\": \"Ali\",\n" +
                "  \"yas\": 25\n" +
                "}";
                
        // Yeni yöntem — text block
        String yeniYontem = """
                {
                  "isim": "Ali",
                  "yas": 25
                }
                """;
                
        System.out.println(eskiYontem);
        System.out.println("---");
        System.out.println(yeniYontem);
    }
}

// Text block """ ile başlar ve """ ile biter. İçinde kaçış karakterleri (\n , \"  vb.) kullanmana gerek kalmaz.



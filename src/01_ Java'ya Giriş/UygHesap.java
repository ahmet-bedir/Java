public class UygHesap {
    public static void main(String[] args) {
        int a = 15;
        int b = 7;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));
    }
}

/*
Dikkat: a / b sonucu 2 çıkıyor, 2.14 de?il. ?ünkü ikisi de int (tam sayı) tipinde. Tam sayılar bölünürse sonuç da tam sayı olur ve ondalık kısım atılır.
*/
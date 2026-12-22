public class _1_Giris {
    static void main(String[] args) {
        String dil = "Java";
        int yas = 30;

        System.out.println(dil + " programlama dili " + yas + " yaşında!");
    }
}
/*
Java'da her program bir sınıf içinde yaşar ve main metodu programın başladığı yerdir. Dosya adı, sınıf adıyla (public class <sınıf_adı>) birebir aynı olmalı. Bu sınıf Giris ise dosya adı Giris.java olmak zorunda. giris.java veya javaya_giris.java olmaz. Java büyük-küçük harf duyarlıdır (case-sensitive).

JVM, JRE ve JDK

En dıştaki katman JDK — her şeyi içerir. Onun içinde JRE — programları çalıştırmak için gereken her şey var. Ve en içte JVM — Java kodunu gerçekten çalıştıran motor.

┌─────────────────────────────────────────┐
│  JDK (Java Development Kit)             │
│  ┌───────────────────────────────────┐  │
│  │  JRE (Java Runtime Environment)   │  │
│  │  ┌─────────────────────────────┐  │  │
│  │  │  JVM (Java Virtual Machine) │  │  │
│  │  └─────────────────────────────┘  │  │
│  │  + Standart Kütüphaneler          │  │
│  └───────────────────────────────────┘  │
│  + javac (Derleyici)                    │
│  + Geliştirme Araçları                  │
└─────────────────────────────────────────┘

Eğer sadece Java programlarını çalıştırmak istiyorsan → JRE yeterli. Eğer Java programlarını yazmak ve derlemek istiyorsan → JDK kullanılır.

JVM: Java Virtual Machine

JVM, Java'nın kalbindeki motor. Adı "sanal makine" ama fiziksel bir makine değil — işletim sisteminin üzerinde çalışan bir yazılım.

JVM'in tek bir görevi var: bytecode'u alıp çalıştırmak.

Sen Java kodu yazarsın. javac derleyicisi bu kodu bytecode formatına çevirir (.class dosyaları). Sonra JVM bu bytecode'u alır ve senin işletim sisteminin anlayacağı makine koduna çevirir.

Senin Kodun (.java)
       ↓
    javac (derleyici)
       ↓
  Bytecode (.class)
       ↓
      JVM
       ↓
  Makine Kodu (CPU'nun anladığı dil)
  

*/
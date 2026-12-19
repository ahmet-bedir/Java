public class Giris {
    static void main(String[] args) {
        String dil = "Java";
        int yas = 30;

        System.out.println(dil + " programlama dili " + yas + " yaşında!");
    }
}
/*
En dıştaki JDK — her şeyi içerir. Onun içinde JRE — programları çalıştırmak için gereken her şey var. Ve en içte JVM — Java kodunu gerçekten çalıştıran motor.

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

Eğer sadece Java programlarını çalıştırmak istiyorsan → JRE yeterli. Eğer Java programlarını yazmak ve derlemek istiyorsan → JDK lazım.


Dikkat: Dosya adı, public sınıf adıyla birebir aynı olmalı. Bu sınıf Giris ise dosya adı Giris.java olmak zorunda. giris.java veya javaya_giris.java olmaz. Java büyük-küçük harf duyarlıdır (case-sensitive).
*/
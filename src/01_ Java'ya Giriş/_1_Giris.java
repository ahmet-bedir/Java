public class _1_Giris {
    static void main(String[] args) {
        String dil = "Java";
        int yas = 30;

        System.out.println(dil + " programlama dili " + yas + " yaşında!");
    }
}
/*
Java'da her program bir sınıf içinde yaşar ve main metodu programın başladığı yerdir. Dosya adı, sınıf adıyla (public class <sınıf_adı>) birebir aynı olmalı. Bu sınıf adı Giris ise dosya adı Giris.java olmak zorunda. giris.java veya javaya_giris.java olmaz. Java büyük-küçük harf duyarlıdır (case-sensitive).


# JVM, JRE ve JDK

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


## JVM: Java Virtual Machine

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
  
### Bytecode Nedir?

Bytecode, Java'nın "evrensel dili"dir. Ne Windows'un, ne Mac'in, ne Linux'un doğal dili değildir. JVM'in anladığı özel bir format.

Bir .class dosyasını metin editörüyle açarsan anlamlı bir şey göremezsin — binary veri görürsün. Ama javap komutuyla bytecode'u okunabilir hale getirebilirsin.

### Platform Bağımsızlık Nasıl Çalışıyor?

- Bytecode her yerde aynı — değişmez.

- JVM her platforma özel yazılmış — Windows için ayrı JVM, Mac için ayrı JVM, Linux için ayrı JVM var.

Yani sen kodu bir kere yazıp bytecode'a çeviriyorsun. Sonra bu bytecode'u istediğin platforma götürüyorsun, orada kurulu JVM çalıştırıyor. Senin hiçbir şeyi değiştirmene gerek yok.

            [Bytecode]
           /    |     \
          /     |      \
   Windows    Linux    Mac
     JVM       JVM     JVM
      ↓         ↓       ↓
   Windows    Linux    Mac
   Makine     Makine   Makine
   Kodu       Kodu     Kodu

💡 İpucu: "Java platform bağımsızdır" derken kastedilen şu: bytecode platform bağımsızdır. JVM'in kendisi platforma bağımlıdır — her işletim sistemi için ayrı bir JVM derlenmiştir.


## JRE: Java Runtime Environment

JRE = JVM + Standart Kütüphaneler.

JRE, bir Java programını çalıştırmak için gereken minimum pakettir. İçinde şunlar var:

- JVM — Bytecode'u çalıştıran motor

- Java Sınıf Kütüphaneleri — String, ArrayList, HashMap, Math gibi temel sınıflar

- Destek dosyaları — Güvenlik ayarları, zaman dilimi verileri, karakter setleri

⚠️ Dikkat: Java 11'den itibaren Oracle, ayrı bir JRE dağıtımı sunmayı bıraktı. Artık JDK indiriyorsun, her şey onun içinde. Ama kavramsal olarak JRE hâlâ geçerli — JDK'nın bir alt kümesi olarak düşünebilirsin.


## JDK: Java Development Kit

JDK = JRE + Geliştirme Araçları.

JDK, Java geliştirici olarak senin indireceğin paket. İçinde her şey var:

JDK'nın İçindekiler

Araç	     Ne Yapar
javac   	 Java kaynak kodunu bytecode'a derler
java	     Bytecode'u çalıştırır (JVM'i başlatır)
javadoc      Kaynak koddan API dokümantasyonu üretir
jar	         .class dosyalarını tek bir .jar arşivine paketler
jdb	         Java debugger — adım adım hata ayıklama
jconsole     JVM'i izleme aracı (bellek, CPU, thread'ler)
jshell       Java 9+ ile gelen interaktif shell (REPL)
javap	     Bytecode'u okunabilir hale getiren decompiler

### Bytecode | .java → .class Süreci

Diyelim ki şu dosyayı yazdın:

// Hesaplama.java
public class Hesaplama {
    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        int toplam = x + y;
        System.out.println("Toplam: " + toplam);
    }
}

Bu dosyayı `javac Hesaplama.java` komutuyla derlediğinde, aynı dizinde Hesaplama.class dosyası oluşur. Bu .class dosyası bytecode içerir.

`java Hesaplama` komutu ile çalıştırılır.

Dikkat: `java Hesaplama.class` değil, `java Hesaplama` uzantı yazmıyorsun.


# JAVA_HOME ve PATH Ayarları

Kurulum sırasında otomatik ayarlanmadıysa, elle yapman gerekebilir.

JAVA_HOME: JDK'nın kurulu olduğu dizini gösterir. Birçok araç (Maven, Gradle, IDE'ler) bu değişkene bakar.

PATH: İşletim sisteminin komut ararken baktığı dizinler listesi. java ve javac komutlarının her yerden çalışması için JDK'nın bin dizini PATH'te olmalı.

Windows'ta Ayarlama

1. JAVA_HOME ayarla:

Başlat → "Ortam Değişkenleri" ara → "Sistem ortam değişkenlerini düzenle" aç

"Ortam Değişkenleri" butonuna tıkla

"Sistem değişkenleri" bölümünde "Yeni" tıkla

Değişken adı: JAVA_HOME

Değişken değeri: C:\Program Files\Eclipse Adoptium\jdk-21.0.2.13-hotspot (kendi kurulum yolunu yaz)

2. PATH'e ekle:

Sistem değişkenlerinde Path'i bul ve "Düzenle" tıkla

"Yeni" tıkla ve %JAVA_HOME%\bin ekle

Tamam'a basarak kapat

3. Doğrula: Yeni bir komut istemi aç (eski pencere eski değişkenleri kullanır) ve kontrol et:

```
echo %JAVA_HOME%
# Çıktı: C:\Program Files\Eclipse Adoptium\jdk-21.0.2.13-hotspot

java -version
javac -version
```

macOS / Linux'ta Ayarlama

Shell yapılandırma dosyana ekle:

```
# Bash kullanıyorsan: ~/.bashrc veya ~/.bash_profile
# Zsh kullanıyorsan: ~/.zshrc

export JAVA_HOME=/usr/lib/jvm/temurin-21-jdk-amd64   # Linux
# veya
export JAVA_HOME=$(/usr/libexec/java_home -v 21)      # macOS

export PATH=$JAVA_HOME/bin:$PATH

# Değişiklikleri uygula:
source ~/.bashrc   # veya source ~/.zshrc

# Doğrula:
echo $JAVA_HOME
java -version
javac -version
```

⚠️ Dikkat: PATH ayarı doğru değilse, javac komutunu çalıştırdığında "command not found" hatası alırsın.


## Tek Adımda Çalıştırma (Java 11+)

Java 11'den itibaren tek dosyalık programları derlemeden doğrudan çalıştırabilirsin:

```
java Hesaplama.java
```

Bu komut arka planda derleyip çalıştırır. Öğrenme aşamasında çok pratik. Ama gerçek projelerde genellikle derleme ve çalıştırma ayrı adımlardır.


*/
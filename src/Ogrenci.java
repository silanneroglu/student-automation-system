/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author silaneroglu
 */
import java.util.ArrayList;
import java.util.List;

// Ogrenci sınıfı, Kullanici sınıfından türetilmiştir
public class Ogrenci extends Kullanici {
    // Öğrenciye özel listeler
    private List<Ders> kayitliDersler;           // Öğrencinin kayıtlı olduğu dersler
    private List<DevamsizlikKaydi> devamsizlikKayitlari;  // Öğrencinin devamsızlık kayıtları

    // Yapıcı metot - yeni bir öğrenci oluştururken kullanılır
    public Ogrenci(String kullaniciAdi, String sifre, String ad, String id) {
        super(kullaniciAdi, sifre, ad, id);  // Üst sınıfın yapıcı metodunu çağır
        this.kayitliDersler = new ArrayList<>();  // Boş ders listesi oluştur
        this.devamsizlikKayitlari = new ArrayList<>();  // Boş devamsızlık listesi oluştur
    }

    // Öğrencinin kayıtlı olduğu dersleri getiren metot
    public List<Ders> getKayitliDersler() {
        return kayitliDersler;
    }

    // Öğrenciyi bir derse kaydeden metot
    public void derseKayitOl(Ders ders) {
    if (!kayitliDersler.contains(ders)) {  // Eğer öğrenci zaten bu derste değilse
        kayitliDersler.add(ders);
       
    }
}

    // Öğrenciyi bir dersten kaydını sildiren metot
    public void derstenKayitSil(Ders ders) {
        kayitliDersler.remove(ders);  // Dersi listeden çıkar
    }

    // Öğrencinin devamsızlık kayıtlarını getiren metot
    public List<DevamsizlikKaydi> getDevamsizlikKayitlari() {
        return devamsizlikKayitlari;
    }

    // Öğrenciye yeni bir devamsızlık kaydı ekleyen metot
    public void devamsizlikKaydiEkle(DevamsizlikKaydi kayit) {
        devamsizlikKayitlari.add(kayit);  // Kaydı listeye ekle
    }

    // Öğrencinin rolünü döndüren metot
    @Override
    public String getRol() {
        return "Ogrenci";
    }

    // Bir dersteki devamsızlık yüzdesini hesaplayan metot
    public double devamsizlikYuzdesiHesapla(Ders ders) {
        // Eğer öğrenci bu derste değilse, yüzde 0 döndür
        if (!kayitliDersler.contains(ders)) {
            return 0.0;
        }

        // Bu dersteki toplam ders sayısını hesapla
        long toplamDers = devamsizlikKayitlari.stream()
                .filter(kayit -> kayit.getDers().equals(ders))
                .count();

        // Eğer hiç ders yoksa, yüzde 0 döndür
        if (toplamDers == 0) {
            return 0.0;
        }

        // Bu dersteki katılımlı ders sayısını hesapla
        long katilimliDers = devamsizlikKayitlari.stream()
                .filter(kayit -> kayit.getDers().equals(ders) && kayit.isKatildi())
                .count();

        // Katılım yüzdesini hesapla ve döndür
        return (double) katilimliDers / toplamDers * 100;
    }
}

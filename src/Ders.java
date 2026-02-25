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
import java.util.Collections;

// Ders sınıfı, bir dersin tüm bilgilerini ve öğrenci kayıtlarını tutar
public class Ders {
    // Ders bilgileri
    private String dersKodu;      // Dersin benzersiz kodu (örn: MAT101)
    private String dersAdi;       // Dersin adı (örn: Matematik)
    private String dersProgrami;  // Dersin gün ve saati
    private int kapasite;         // Derste olabilecek maksimum öğrenci sayısı
    
    // Dersle ilgili listeler
    private List<Ogrenci> kayitliOgrenciler;  // Derste kayıtlı öğrenciler
    private Ogretmen ogretmen;                // Dersi veren öğretmen

    // Yapıcı metot - yeni bir ders oluştururken kullanılır
    public Ders(String dersKodu, String dersAdi, String dersProgrami, int kapasite) {
        this.dersKodu = dersKodu;
        this.dersAdi = dersAdi;
        this.dersProgrami = dersProgrami;
        this.kapasite = kapasite;
        this.kayitliOgrenciler = new ArrayList<>();  // Boş öğrenci listesi oluştur
    }
     @Override
    public String toString() {
        return dersKodu + " - " + dersAdi ;
    }

    // Ders bilgilerini almak için getter metodları
    public String getDersKodu() {
        return dersKodu;
    }

    public String getDersAdi() {
        return dersAdi;
    }

    public String getDersProgrami() {
        return dersProgrami;
    }

    public int getKapasite() {
        return kapasite;
    }

    public List<Ogrenci> getKayitliOgrenciler() {
        return kayitliOgrenciler;
    }
    

    public Ogretmen getOgretmen() {
        return ogretmen;
    }

    // Öğretmen atama metodu
    public void setOgretmen(Ogretmen ogretmen) {
        this.ogretmen = ogretmen;
    }

    // Öğrenci kaydetme metodu
    // Öğrenciyi derse kaydeden metot
    public void ogrenciKaydet(Ogrenci ogrenci) {
        if (!kayitliOgrenciler.contains(ogrenci)) {
            kayitliOgrenciler.add(ogrenci);
            // Döngüsel çağrıyı kaldırdık
        }
    }

    // Öğrenci kaydını silme metodu
    public boolean ogrenciKayitSil(Ogrenci ogrenci) {
        return kayitliOgrenciler.remove(ogrenci);  // Öğrenciyi listeden çıkar
    }

    // Dersin dolu olup olmadığını kontrol eden metot
    public boolean doluMu() {
        return kayitliOgrenciler.size() >= kapasite;
    }

}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author silaneroglu
 */

import java.time.LocalDate;

// DevamsizlikKaydi sınıfı, bir öğrencinin bir dersteki devam durumunu tutar
public class DevamsizlikKaydi {
    // Devamsızlık kaydının bilgileri
    private LocalDate tarih;      // Devamsızlık kaydının tarihi
    private Ogrenci ogrenci;      // Devamsızlık kaydı olan öğrenci
    private Ders ders;           // Devamsızlık kaydının olduğu ders
    private boolean katildi;     // Öğrenci derse katıldı mı? (true: katıldı, false: katılmadı)
    private String notlar;       // Devamsızlık hakkında ek notlar

    // Yapıcı metot - yeni bir devamsızlık kaydı oluştururken kullanılır
    public DevamsizlikKaydi(java.time.LocalDate tarih, Ogrenci ogrenci, Ders ders, boolean katildi, String notlar) {
        this.tarih = tarih;
        this.ogrenci = ogrenci;
        this.ders = ders;
        this.katildi = katildi;
        this.notlar = notlar;
    }

    // Devamsızlık kaydı bilgilerini almak için getter metodları
    public LocalDate getTarih() {
        return tarih;
    }

    public Ogrenci getOgrenci() {
        return ogrenci;
    }

    public Ders getDers() {
        return ders;
    }

    public boolean isKatildi() {
        return katildi;
    }

    public String getNotlar() {
        return notlar;
    }
}
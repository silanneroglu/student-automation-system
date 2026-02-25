/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author silaneroglu
 */

// Kullanici sınıfı, tüm kullanıcıların ortak özelliklerini içerir
public abstract class Kullanici {
    // Her kullanıcının sahip olduğu temel bilgiler
    private String kullaniciAdi;  // Giriş yaparken kullanılan kullanıcı adı
    private String sifre;         // Giriş yaparken kullanılan şifre
    private String ad;            // Kullanıcının gerçek adı
    private String id;            // Kullanıcının benzersiz numarası

    // Yapıcı metot - yeni bir kullanıcı oluştururken kullanılır
    public Kullanici(String kullaniciAdi, String sifre, String ad, String id) {
        this.kullaniciAdi = kullaniciAdi;
        this.sifre = sifre;
        this.ad = ad;
        this.id = id;
    }

    // Kullanıcı bilgilerini almak için getter metodları
    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public String getSifre() {
        return sifre;
    }

    public String getAd() {
        return ad;
    }

    public String getId() {
        return id;
    }

    // Her kullanıcının rolünü belirten soyut metot
    // Alt sınıflar bu metodu kendi rollerine göre doldurmalı
    public abstract String getRol();
}
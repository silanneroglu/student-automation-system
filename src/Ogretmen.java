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


// Ogretmen sınıfı, Kullanici sınıfından türetilmiştir
public class Ogretmen extends Kullanici {
    // Öğretmenin verdiği derslerin listesi
    private List<Ders> dersler;
    
    private Ders mat101;
    private Ders fiz101;
    private Ders kim101;

    // Yapıcı metot - yeni bir öğretmen oluştururken kullanılır
    public Ogretmen(String kullaniciAdi, String sifre, String ad, String id) {
        super(kullaniciAdi, sifre, ad, id);  // Üst sınıfın yapıcı metodunu çağır
        this.dersler = new ArrayList<>();  // Boş ders listesi oluştur
         varsayilanDersleriEkle(); 
    }
     private void varsayilanDersleriEkle() {
        // Varsayılan dersleri oluştur ve ekle
        dersEkle(new Ders("MAT101", "Matematik", "Pazartesi 09:00", 30));
        dersEkle(new Ders("FIZ101", "Fizik", "Salı 10:00", 30));
        dersEkle(new Ders("KIM101", "Kimya", "Çarşamba 11:00", 30));
    }

    // Öğretmenin verdiği dersleri getiren metot
    public List<Ders> getDersler() {
        return dersler;
    }

    // Öğretmene yeni bir ders ekleyen metot
    public void dersEkle(Ders ders) {
        if (!dersler.contains(ders)) {  // Eğer öğretmen zaten bu dersi vermiyorsa
            dersler.add(ders);  // Dersi listeye ekle
            ders.setOgretmen(this);  // Derse öğretmeni ata
        }
    }

    // Öğretmenin bir dersini silen metot
    public void dersSil(Ders ders) {
        dersler.remove(ders);  // Dersi listeden çıkar
    }

    // Öğretmenin rolünü döndüren metot
    @Override
    public String getRol() {
        return "Ogretmen";
    }

  
}
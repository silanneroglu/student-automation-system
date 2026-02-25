/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author silaneroglu
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

// GirisEkrani sınıfı, kullanıcıların sisteme giriş yapmasını sağlar
public class GirisEkrani extends JFrame {
    // Arayüz bileşenleri
    private JTextField kullaniciAdiAlani;  // Kullanıcı adı giriş alanı
    private JPasswordField sifreAlani;     // Şifre giriş alanı
    private JButton girisButonu;           // Giriş yap butonu
    
    // Sistemdeki kullanıcıların listesi
    private List<Kullanici> kullanicilar;

    // Yapıcı metot - giriş ekranını oluşturur
    public GirisEkrani() {
        kullanicilar = new ArrayList<>();  // Boş kullanıcı listesi oluştur
        ornekVerileriYukle();              // Örnek kullanıcıları yükle
        arayuzOlustur();                   // Arayüzü oluştur
    }

    // Örnek kullanıcıları oluşturan metot
    private void ornekVerileriYukle() {
        // Örnek öğretmen oluştur
        Ogretmen ogretmen = new Ogretmen("ogretmen1", "1234", "Ahmet Yılmaz", "T001");
        
        // Örnek ders oluştur ve öğretmene ata
        Ders ders = new Ders("MAT101", "Matematik", "Pazartesi 10:00", 30);
        ogretmen.dersEkle(ders);
        
        // Örnek öğrenciler oluştur
        Ogrenci ogrenci1 = new Ogrenci("ogrenci1", "1234", "Mehmet Demir", "O001");
        Ogrenci ogrenci2 = new Ogrenci("ogrenci2", "1234", "Ayşe Kaya", "O002");
        
        // Öğrencileri derse kaydet
        ders.ogrenciKaydet(ogrenci1);
        ders.ogrenciKaydet(ogrenci2);
        
        // Kullanıcıları listeye ekle
        kullanicilar.add(ogretmen);
        kullanicilar.add(ogrenci1);
        kullanicilar.add(ogrenci2);
    }

    // Arayüzü oluşturan metot
    private void arayuzOlustur() {
        // Pencere ayarları
        setTitle("Ders Devam Takip Sistemi - Giriş");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);  // Pencereyi ekranın ortasına yerleştir

        // Ana panel oluştur
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);  // Bileşenler arası boşluk

        // Kullanıcı adı alanı
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Kullanıcı Adı:"), gbc);

        gbc.gridx = 1;
        kullaniciAdiAlani = new JTextField(20);
        panel.add(kullaniciAdiAlani, gbc);

        // Şifre alanı
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Şifre:"), gbc);

        gbc.gridx = 1;
        sifreAlani = new JPasswordField(20);
        panel.add(sifreAlani, gbc);

        // Giriş butonu
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;  // Butonun iki sütun kaplamasını sağla
        girisButonu = new JButton("Giriş Yap");
        girisButonu.addActionListener(e -> girisYap());  // Butona tıklandığında girisYap metodunu çağır
        panel.add(girisButonu, gbc);

        add(panel);  // Paneli pencereye ekle
    }

    // Giriş işlemini gerçekleştiren metot
    private void girisYap() {
        String kullaniciAdi = kullaniciAdiAlani.getText();
        String sifre = new String(sifreAlani.getPassword());

        // Kullanıcıları kontrol et
        for (Kullanici kullanici : kullanicilar) {
            if (kullanici.getKullaniciAdi().equals(kullaniciAdi) && 
                kullanici.getSifre().equals(sifre)) {
                
                // Kullanıcı rolüne göre ilgili ekranı aç
                if (kullanici instanceof Ogretmen) {
                    new OgretmenEkrani((Ogretmen) kullanici).setVisible(true);
                } else if (kullanici instanceof Ogrenci) {
                    new OgrenciEkrani((Ogrenci) kullanici).setVisible(true);
                }
                this.dispose();  // Giriş ekranını kapat
                return;
            }
        }

        // Giriş başarısız olursa hata mesajı göster
        JOptionPane.showMessageDialog(this,
            "Geçersiz kullanıcı adı veya şifre!",
            "Giriş Hatası",
            JOptionPane.ERROR_MESSAGE);
    }

    // Programı başlatan main metodu
    public static void main(String[] args) {
        // Swing arayüzünü güvenli bir şekilde başlat
        SwingUtilities.invokeLater(() -> {
            new GirisEkrani().setVisible(true);
        });
    }
}

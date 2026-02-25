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
import java.time.LocalDate;

// OgretmenEkrani sınıfı, öğretmenlerin ders ve devamsızlık işlemlerini yapmasını sağlar
public class OgretmenEkrani extends JFrame {
    // Öğretmen bilgisi
    private Ogretmen ogretmen;
    
    // Arayüz bileşenleri
    private JList<Ders> dersListesi;           // Öğretmenin verdiği derslerin listesi
    private DefaultListModel<Ders> dersListesiModel;  // Liste modeli
    private JList<Ogrenci> ogrenciListesi;     // Seçili dersteki öğrencilerin listesi
    private DefaultListModel<Ogrenci> ogrenciListesiModel;  // Liste modeli
    private JComboBox<Ders> dersSecici;        // Ders seçme kutusu
    private JComboBox<Ogrenci> ogrenciSecici;  // Öğrenci seçme kutusu
    private JCheckBox katildiCheckBox;         // Devamsızlık durumu onay kutusu
    private JTextArea notlarAlani;             // Devamsızlık notları alanı

    // Yapıcı metot - öğretmen ekranını oluşturur
    public OgretmenEkrani(Ogretmen ogretmen) {
        this.ogretmen = ogretmen;
        arayuzOlustur();
    }

    // Arayüzü oluşturan metot
    private void arayuzOlustur() {
        // Pencere ayarları
        setTitle("Öğretmen Ekranı - " + ogretmen.getAd());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Ana panel oluştur
        JPanel anaPanel = new JPanel(new BorderLayout());

        // Sol panel - Ders listesi
        JPanel solPanel = new JPanel(new BorderLayout());
        solPanel.setBorder(BorderFactory.createTitledBorder("Derslerim"));
        
        dersListesiModel = new DefaultListModel<>();
        dersListesi = new JList<>(dersListesiModel);
        dersListesi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        dersListesi.addListSelectionListener(e -> dersSecildi());
        
        solPanel.add(new JScrollPane(dersListesi), BorderLayout.CENTER);
        anaPanel.add(solPanel, BorderLayout.WEST);

        // Orta panel - Öğrenci listesi
        JPanel ortaPanel = new JPanel(new BorderLayout());
        ortaPanel.setBorder(BorderFactory.createTitledBorder("Öğrenciler"));
        
        ogrenciListesiModel = new DefaultListModel<>();
        ogrenciListesi = new JList<>(ogrenciListesiModel);
        ogrenciListesi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        ortaPanel.add(new JScrollPane(ogrenciListesi), BorderLayout.CENTER);
        anaPanel.add(ortaPanel, BorderLayout.CENTER);

        // Sağ panel - Devamsızlık işlemleri
        JPanel sagPanel = new JPanel(new BorderLayout());
        sagPanel.setBorder(BorderFactory.createTitledBorder("Devamsızlık İşlemleri"));

        JPanel islemPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Ders seçici
        gbc.gridx = 0;
        gbc.gridy = 0;
        islemPanel.add(new JLabel("Ders:"), gbc);

        gbc.gridx = 1;
        dersSecici = new JComboBox<>();
        islemPanel.add(dersSecici, gbc);

        // Öğrenci seçici
        gbc.gridx = 0;
        gbc.gridy = 1;
        islemPanel.add(new JLabel("Öğrenci:"), gbc);

        gbc.gridx = 1;
        ogrenciSecici = new JComboBox<>();
        islemPanel.add(ogrenciSecici, gbc);

        // Katıldı checkbox
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        katildiCheckBox = new JCheckBox("Katıldı");
        islemPanel.add(katildiCheckBox, gbc);

        // Notlar alanı
        gbc.gridy = 3;
        notlarAlani = new JTextArea(4, 20);
        notlarAlani.setLineWrap(true);
        notlarAlani.setWrapStyleWord(true);
        islemPanel.add(new JScrollPane(notlarAlani), gbc);

        // Kaydet butonu
        gbc.gridy = 4;
        JButton kaydetButonu = new JButton("Devamsızlık Kaydet");
        kaydetButonu.addActionListener(e -> devamsizlikKaydet());
        islemPanel.add(kaydetButonu, gbc);

        sagPanel.add(islemPanel, BorderLayout.NORTH);
        anaPanel.add(sagPanel, BorderLayout.EAST);

        add(anaPanel);
        dersleriYukle();
    }

    // Öğretmenin derslerini yükleyen metot
    private void dersleriYukle() {
        dersListesiModel.clear();
        for (Ders ders : ogretmen.getDersler()) {
            dersListesiModel.addElement(ders);
            dersSecici.addItem(ders);
        }
    }

    // Ders seçildiğinde öğrenci listesini güncelleyen metot
    private void dersSecildi() {
    Ders secilenDers = (Ders) dersSecici.getSelectedItem();
    if (secilenDers != null) {
        ogrenciListesiModel.clear();
        ogrenciSecici.removeAllItems();
        for (Ogrenci ogrenci : secilenDers.getKayitliOgrenciler()) {
            ogrenciListesiModel.addElement(ogrenci);
            ogrenciSecici.addItem(ogrenci);
        }
    }
}

    // Devamsızlık kaydı oluşturan metot
    private void devamsizlikKaydet() {
        Ders secilenDers = (Ders) dersSecici.getSelectedItem();
        Ogrenci secilenOgrenci = (Ogrenci) ogrenciSecici.getSelectedItem();
        
        if (secilenDers == null || secilenOgrenci == null) {
            JOptionPane.showMessageDialog(this,
                "Lütfen ders ve öğrenci seçin!",
                "Hata",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Yeni devamsızlık kaydı oluştur
        DevamsizlikKaydi kayit = new DevamsizlikKaydi(
            LocalDate.now(),
            secilenOgrenci,
            secilenDers,
            katildiCheckBox.isSelected(),
            notlarAlani.getText()
        );

        // Kaydı öğrenciye ekle
        secilenOgrenci.devamsizlikKaydiEkle(kayit);
        
        JOptionPane.showMessageDialog(this,
            "Devamsızlık kaydı başarıyla oluşturuldu.",
            "Başarılı",
            JOptionPane.INFORMATION_MESSAGE);

        // Formu temizle
        notlarAlani.setText("");
        katildiCheckBox.setSelected(false);
    }
}
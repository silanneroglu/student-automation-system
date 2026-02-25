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

// OgrenciEkrani sınıfı, öğrencilerin ders ve devamsızlık bilgilerini görmesini sağlar
public class OgrenciEkrani extends JFrame {
    // Öğrenci bilgisi
    private Ogrenci ogrenci;
    
    // Arayüz bileşenleri
    private JList<Ders> dersListesi;           // Öğrencinin kayıtlı olduğu derslerin listesi
    private DefaultListModel<Ders> dersListesiModel;  // Liste modeli
    private JList<DevamsizlikKaydi> devamsizlikListesi;  // Seçili dersteki devamsızlık kayıtları
    private DefaultListModel<DevamsizlikKaydi> devamsizlikListesiModel;  // Liste modeli
    private JLabel devamsizlikYuzdesiLabel;    // Devamsızlık yüzdesini gösteren etiket

    // Yapıcı metot - öğrenci ekranını oluşturur
    public OgrenciEkrani(Ogrenci ogrenci) {
        this.ogrenci = ogrenci;
        arayuzOlustur();
    }

    // Arayüzü oluşturan metot
    private void arayuzOlustur() {
        // Pencere ayarları
        setTitle("Öğrenci Ekranı - " + ogrenci.getAd());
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

        // Sağ panel - Devamsızlık listesi
        JPanel sagPanel = new JPanel(new BorderLayout());
        sagPanel.setBorder(BorderFactory.createTitledBorder("Devamsızlık Kayıtları"));

        // Devamsızlık yüzdesi
        devamsizlikYuzdesiLabel = new JLabel("Devamsızlık Yüzdesi: %0");
        devamsizlikYuzdesiLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        sagPanel.add(devamsizlikYuzdesiLabel, BorderLayout.NORTH);

        // Devamsızlık listesi
        devamsizlikListesiModel = new DefaultListModel<>();
        devamsizlikListesi = new JList<>(devamsizlikListesiModel);
        devamsizlikListesi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        sagPanel.add(new JScrollPane(devamsizlikListesi), BorderLayout.CENTER);
        anaPanel.add(sagPanel, BorderLayout.CENTER);

        add(anaPanel);
        dersleriYukle();
    }

    // Öğrencinin derslerini yükleyen metot
    private void dersleriYukle() {
        dersListesiModel.clear();
        for (Ders ders : ogrenci.getKayitliDersler()) {
            dersListesiModel.addElement(ders);
        }
    }

    // Ders seçildiğinde devamsızlık bilgilerini güncelleyen metot
    private void dersSecildi() {
        Ders secilenDers = dersListesi.getSelectedValue();
        if (secilenDers != null) {
            // Devamsızlık kayıtlarını güncelle
            devamsizlikListesiModel.clear();
            for (DevamsizlikKaydi kayit : ogrenci.getDevamsizlikKayitlari()) {
                if (kayit.getDers().equals(secilenDers)) {
                    devamsizlikListesiModel.addElement(kayit);
                }
            }
            
            // Devamsızlık yüzdesini güncelle
            double yuzde = ogrenci.devamsizlikYuzdesiHesapla(secilenDers);
            devamsizlikYuzdesiLabel.setText(String.format("Devamsızlık Yüzdesi: %%%.1f", yuzde));
        }
    }
}

package zincirmagaza.gui;

import zincirmagaza.model.*;
import zincirmagaza.service.MagazaService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * AnaEkran sınıfı, Zincir Mağaza Yönetim Sistemi'nin
 * grafiksel kullanıcı arayüzünü (GUI) oluşturan sınıftır.
 *
 * Kullanıcı; şube ekleme, ürün ekleme, satış yapma
 * ve şubeler arası transfer işlemlerini bu ekran üzerinden gerçekleştirir.
 */
public class AnaEkran extends JFrame {

    // İş kurallarını yöneten servis sınıfı
    private MagazaService service = new MagazaService();

    // Ürün ekleme ve satış işlemleri için kullanılan combo box'lar
    private JComboBox<String> urunSubeCombo, satisSubeCombo, satisUrunCombo;

    // Transfer işlemi için kullanılan combo box'lar
    private JComboBox<String> transferKaynakCombo, transferHedefCombo, transferUrunCombo;

    // Stok bilgilerini göstermek için tablo ve tablo modeli
    private JTable tablo;
    private DefaultTableModel model;

    /**
     * Ana ekranın kurucu metodu.
     * Pencere özellikleri, paneller ve tablo burada oluşturulur.
     */
    public AnaEkran() {
        setTitle("Zincir Mağaza Yönetim Sistemi");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Üst kısımda yer alan paneller
        JPanel ust = new JPanel(new GridLayout(4, 1));
        ust.add(subePaneli());
        ust.add(urunPaneli());
        ust.add(satisPaneli());
        ust.add(transferPaneli());

        add(ust, BorderLayout.NORTH);

        // Stok raporunu gösteren tablo
        model = new DefaultTableModel(new String[]{"Şube", "Ürün", "Stok"}, 0);
        tablo = new JTable(model);
        add(new JScrollPane(tablo), BorderLayout.CENTER);

        // ComboBox içeriklerini güncelle
        guncelleSubeListeleri();
    }

    /**
     * Şube ekleme panelini oluşturan metot.
     *
     * @return Şube ekleme paneli
     */
    private JPanel subePaneli() {
        JPanel p = new JPanel();
        JTextField ad = new JTextField(10);
        JButton ekle = new JButton("Şube Ekle");

        // Şube ekleme butonunun olay dinleyicisi
        ekle.addActionListener(e -> {
            try {
                service.subeEkle(ad.getText());
                guncelleSubeListeleri();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        p.add(new JLabel("Şube Adı:"));
        p.add(ad);
        p.add(ekle);
        return p;
    }

    /**
     * Ürün ekleme panelini oluşturan metot.
     *
     * @return Ürün ekleme paneli
     */
    private JPanel urunPaneli() {
        JPanel p = new JPanel();
        JTextField ad = new JTextField(10);
        JTextField stok = new JTextField(5);
        urunSubeCombo = new JComboBox<>();
        JButton ekle = new JButton("Ürün Ekle");

        // Ürün ekleme işlemi
        ekle.addActionListener(e -> {
            try {
                service.urunEkle(
                        urunSubeCombo.getSelectedItem().toString(),
                        ad.getText(),
                        Integer.parseInt(stok.getText()));
                guncelleRapor();
                guncelleSatisUrunleri();
                guncelleTransferUrunleri();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        p.add(new JLabel("Ürün:"));
        p.add(ad);
        p.add(new JLabel("Stok:"));
        p.add(stok);
        p.add(new JLabel("Şube:"));
        p.add(urunSubeCombo);
        p.add(ekle);
        return p;
    }

    /**
     * Satış işlemleri için kullanılan paneli oluşturur.
     *
     * @return Satış paneli
     */
    private JPanel satisPaneli() {
        JPanel p = new JPanel();
        JTextField adet = new JTextField(5);
        satisSubeCombo = new JComboBox<>();
        satisUrunCombo = new JComboBox<>();
        JButton sat = new JButton("Satış Yap");

        // Şube seçildiğinde ürün listesini güncelle
        satisSubeCombo.addActionListener(e -> guncelleSatisUrunleri());

        // Satış yapma işlemi
        sat.addActionListener(e -> {
            try {
                service.satisYap(
                        satisSubeCombo.getSelectedItem().toString(),
                        satisUrunCombo.getSelectedItem().toString(),
                        Integer.parseInt(adet.getText()));
                guncelleRapor();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        p.add(new JLabel("Şube:"));
        p.add(satisSubeCombo);
        p.add(new JLabel("Ürün:"));
        p.add(satisUrunCombo);
        p.add(new JLabel("Adet:"));
        p.add(adet);
        p.add(sat);
        return p;
    }

    /**
     * Şubeler arası transfer işlemleri için paneli oluşturur.
     *
     * @return Transfer paneli
     */
    private JPanel transferPaneli() {
        JPanel p = new JPanel();
        JTextField adet = new JTextField(5);
        transferKaynakCombo = new JComboBox<>();
        transferHedefCombo = new JComboBox<>();
        transferUrunCombo = new JComboBox<>();
        JButton t = new JButton("Transfer Et");

        // Kaynak şube değiştiğinde ürün listesini güncelle
        transferKaynakCombo.addActionListener(e -> guncelleTransferUrunleri());

        // Transfer işlemi
        t.addActionListener(e -> {
            try {
                service.transfer(
                        transferKaynakCombo.getSelectedItem().toString(),
                        transferHedefCombo.getSelectedItem().toString(),
                        transferUrunCombo.getSelectedItem().toString(),
                        Integer.parseInt(adet.getText()));
                guncelleRapor();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        p.add(new JLabel("Kaynak:"));
        p.add(transferKaynakCombo);
        p.add(new JLabel("Hedef:"));
        p.add(transferHedefCombo);
        p.add(new JLabel("Ürün:"));
        p.add(transferUrunCombo);
        p.add(new JLabel("Adet:"));
        p.add(adet);
        p.add(t);
        return p;
    }

    /**
     * Şube listelerini combo box'lara doldurur.
     */
    private void guncelleSubeListeleri() {
        urunSubeCombo.removeAllItems();
        satisSubeCombo.removeAllItems();
        transferKaynakCombo.removeAllItems();
        transferHedefCombo.removeAllItems();

        for (String s : service.getSubeler().keySet()) {
            urunSubeCombo.addItem(s);
            satisSubeCombo.addItem(s);
            transferKaynakCombo.addItem(s);
            transferHedefCombo.addItem(s);
        }
    }

    /**
     * Seçilen şubeye ait ürünleri satış ekranında günceller.
     */
    private void guncelleSatisUrunleri() {
        satisUrunCombo.removeAllItems();
        String s = (String) satisSubeCombo.getSelectedItem();
        if (s == null) return;
        for (Urun u : service.getSubeler().get(s).getUrunler().values())
            satisUrunCombo.addItem(u.getAd());
    }

    /**
     * Transfer edilecek ürün listesini günceller.
     */
    private void guncelleTransferUrunleri() {
        transferUrunCombo.removeAllItems();
        String s = (String) transferKaynakCombo.getSelectedItem();
        if (s == null) return;
        for (Urun u : service.getSubeler().get(s).getUrunler().values())
            transferUrunCombo.addItem(u.getAd());
    }

    /**
     * Tabloyu güncel stok bilgileriyle yeniler.
     */
    private void guncelleRapor() {
        model.setRowCount(0);
        for (Sube s : service.getSubeler().values())
            for (Urun u : s.getUrunler().values())
                model.addRow(new Object[]{s.getAd(), u.getAd(), u.getStok()});
    }

    /**
     * Programın başlangıç noktası.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AnaEkran().setVisible(true));
    }
}

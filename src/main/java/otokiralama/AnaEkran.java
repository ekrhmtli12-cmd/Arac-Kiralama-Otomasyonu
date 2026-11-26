package otokiralama;
import javax.imageio.ImageIO;
import java.io.InputStream;
import com.formdev.flatlaf.FlatLightLaf;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class AnaEkran extends JFrame {

    private JTabbedPane tabbedPane;

    // 1. MÜŞTERİLER
    private JTextField txtMAd, txtMTel, txtMEmail, txtMEhliyet, txtMAdres;
    private JTable tabloMusteriler;

    // 2. ARAÇLAR
    private JTextField txtPlaka, txtMarka, txtModel, txtYil, txtKm, txtFiyat;
    private JComboBox<String> comboVites, comboYakit;
    private JTable tabloAraclar;

    // 3. KİRALAMA
    private JComboBox<String> comboMusteriSec, comboAracSec;
    private JTextField txtBaslangic, txtBitis, txtAlinanKm, txtDepozito;
    private JLabel lblToplamUcret;
    private JTable tabloAktifKiralamalar;

    // 4. BAKIM
    private JComboBox<String> comboBakimArac, comboBakimTuru;
    private JTextField txtBakimTarih, txtBakimMaliyet, txtBakimAciklama;
    private JTable tabloBakimlar;

    // 5. DASHBOARD (YENİ)
    private JLabel lblToplamArac, lblKirada, lblBosta, lblBakimda, lblToplamKazanc;
    private JPanel chartPanelWrapper;

    public AnaEkran() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 10);
            UIManager.put("TextComponent.arc", 10);
        } catch (Exception ex) { System.err.println("Tasarım yüklenemedi"); }

        setTitle("🚗 Sahra Rent A Car ");
        try {
            InputStream is = getClass().getResourceAsStream("/logo.png");
            if (is != null) {
                setIconImage(ImageIO.read(is));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        setSize(1250, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Font anaFont = new Font("Segoe UI", Font.PLAIN, 14);
        UIManager.put("Label.font", anaFont);
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));
        UIManager.put("TextField.font", anaFont);
        UIManager.put("ComboBox.font", anaFont);
        UIManager.put("Table.font", new Font("Segoe UI", Font.PLAIN, 13));
        UIManager.put("TableHeader.font", new Font("Segoe UI", Font.BOLD, 14));

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 16));
        tabbedPane.setBorder(new EmptyBorder(10, 10, 10, 10));

        // ================= 1. MÜŞTERİLER SEKMESİ =================
        JPanel musteriTab = new JPanel(new BorderLayout(10, 10));
        musteriTab.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel musteriFormWrapper = new JPanel(new BorderLayout());
        musteriFormWrapper.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Yeni Müşteri Kaydı (CRM)", TitledBorder.LEFT, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(33, 150, 243)));
        JPanel musteriFormPanel = new JPanel(new GridBagLayout());
        musteriFormPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbcM = new GridBagConstraints();
        gbcM.insets = new Insets(8, 8, 8, 8); gbcM.fill = GridBagConstraints.HORIZONTAL;

        gbcM.gridx = 0; gbcM.gridy = 0; musteriFormPanel.add(new JLabel("Ad Soyad:"), gbcM);
        gbcM.gridx = 1; gbcM.weightx = 0.5; txtMAd = new JTextField(); musteriFormPanel.add(txtMAd, gbcM);
        gbcM.gridx = 2; gbcM.weightx = 0; musteriFormPanel.add(new JLabel("Telefon:"), gbcM);
        gbcM.gridx = 3; gbcM.weightx = 0.5; txtMTel = new JTextField(); musteriFormPanel.add(txtMTel, gbcM);
        gbcM.gridx = 0; gbcM.gridy = 1; gbcM.weightx = 0; musteriFormPanel.add(new JLabel("E-Posta:"), gbcM);
        gbcM.gridx = 1; gbcM.weightx = 0.5; txtMEmail = new JTextField(); musteriFormPanel.add(txtMEmail, gbcM);
        gbcM.gridx = 2; gbcM.weightx = 0; musteriFormPanel.add(new JLabel("Ehliyet No:"), gbcM);
        gbcM.gridx = 3; gbcM.weightx = 0.5; txtMEhliyet = new JTextField(); musteriFormPanel.add(txtMEhliyet, gbcM);
        gbcM.gridx = 0; gbcM.gridy = 2; gbcM.weightx = 0; musteriFormPanel.add(new JLabel("Adres:"), gbcM);
        gbcM.gridx = 1; gbcM.gridwidth = 3; gbcM.weightx = 1.0; txtMAdres = new JTextField(); musteriFormPanel.add(txtMAdres, gbcM);

        JPanel musteriButonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnMusteriEkle = new JButton("Müşteri Ekle"); btnMusteriEkle.setBackground(new Color(40, 167, 69)); btnMusteriEkle.setForeground(Color.WHITE);
        JButton btnMusteriSil = new JButton("Seçili Müşteriyi Sil"); btnMusteriSil.setBackground(new Color(220, 53, 69)); btnMusteriSil.setForeground(Color.WHITE);
        musteriButonPanel.add(btnMusteriEkle); musteriButonPanel.add(btnMusteriSil);
        musteriFormWrapper.add(musteriFormPanel, BorderLayout.CENTER); musteriFormWrapper.add(musteriButonPanel, BorderLayout.EAST);
        tabloMusteriler = new JTable(); tabloMusteriler.setRowHeight(30); tabloMusteriler.setShowVerticalLines(false);
        musteriTab.add(musteriFormWrapper, BorderLayout.NORTH); musteriTab.add(new JScrollPane(tabloMusteriler), BorderLayout.CENTER);
        tabbedPane.addTab("  Müşteriler (CRM)  ", musteriTab);

        // ================= 2. ARAÇLAR SEKMESİ =================
        JPanel aracTab = new JPanel(new BorderLayout(10, 10));
        aracTab.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel aracFormWrapper = new JPanel(new BorderLayout());
        aracFormWrapper.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Yeni Araç Kaydı (Filo)", TitledBorder.LEFT, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(33, 150, 243)));
        JPanel aracFormPanel = new JPanel(new GridBagLayout());
        aracFormPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbcA = new GridBagConstraints();
        gbcA.insets = new Insets(8, 8, 8, 8); gbcA.fill = GridBagConstraints.HORIZONTAL;
        gbcA.gridx = 0; gbcA.gridy = 0; aracFormPanel.add(new JLabel("Plaka:"), gbcA);
        gbcA.gridx = 1; gbcA.weightx = 0.5; txtPlaka = new JTextField(); aracFormPanel.add(txtPlaka, gbcA);
        gbcA.gridx = 2; gbcA.weightx = 0; aracFormPanel.add(new JLabel("Marka:"), gbcA);
        gbcA.gridx = 3; gbcA.weightx = 0.5; txtMarka = new JTextField(); aracFormPanel.add(txtMarka, gbcA);
        gbcA.gridx = 0; gbcA.gridy = 1; aracFormPanel.add(new JLabel("Model:"), gbcA);
        gbcA.gridx = 1; gbcA.weightx = 0.5; txtModel = new JTextField(); aracFormPanel.add(txtModel, gbcA);
        gbcA.gridx = 2; gbcA.weightx = 0; aracFormPanel.add(new JLabel("Yıl:"), gbcA);
        gbcA.gridx = 3; gbcA.weightx = 0.5; txtYil = new JTextField(); aracFormPanel.add(txtYil, gbcA);
        gbcA.gridx = 0; gbcA.gridy = 2; aracFormPanel.add(new JLabel("Vites:"), gbcA);
        gbcA.gridx = 1; gbcA.weightx = 0.5; comboVites = new JComboBox<>(new String[]{"Otomatik", "Manuel"}); aracFormPanel.add(comboVites, gbcA);
        gbcA.gridx = 2; gbcA.weightx = 0; aracFormPanel.add(new JLabel("Yakıt:"), gbcA);
        gbcA.gridx = 3; gbcA.weightx = 0.5; comboYakit = new JComboBox<>(new String[]{"Benzin", "Dizel", "Elektrik", "Hibrit", "LPG"}); aracFormPanel.add(comboYakit, gbcA);
        gbcA.gridx = 0; gbcA.gridy = 3; aracFormPanel.add(new JLabel("Güncel KM:"), gbcA);
        gbcA.gridx = 1; gbcA.weightx = 0.5; txtKm = new JTextField(); aracFormPanel.add(txtKm, gbcA);
        gbcA.gridx = 2; gbcA.weightx = 0; aracFormPanel.add(new JLabel("Günlük Fiyat (₺):"), gbcA);
        gbcA.gridx = 3; gbcA.weightx = 0.5; txtFiyat = new JTextField(); aracFormPanel.add(txtFiyat, gbcA);
        JPanel aracButonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnAracEkle = new JButton("Araç Ekle"); btnAracEkle.setBackground(new Color(40, 167, 69)); btnAracEkle.setForeground(Color.WHITE);
        JButton btnAracSil = new JButton("Seçili Aracı Sil"); btnAracSil.setBackground(new Color(220, 53, 69)); btnAracSil.setForeground(Color.WHITE);
        aracButonPanel.add(btnAracEkle); aracButonPanel.add(btnAracSil);
        aracFormWrapper.add(aracFormPanel, BorderLayout.CENTER); aracFormWrapper.add(aracButonPanel, BorderLayout.EAST);
        tabloAraclar = new JTable(); tabloAraclar.setRowHeight(30); tabloAraclar.setShowVerticalLines(false);
        aracTab.add(aracFormWrapper, BorderLayout.NORTH); aracTab.add(new JScrollPane(tabloAraclar), BorderLayout.CENTER);
        tabbedPane.addTab("  Araçlar (Filo)  ", aracTab);

        // ================= 3. KİRALAMA SEKMESİ =================
        JPanel kiralamaTab = new JPanel(new BorderLayout(10, 10));
        kiralamaTab.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel kiralamaFormWrapper = new JPanel(new BorderLayout());
        kiralamaFormWrapper.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Yeni Kiralama Sözleşmesi", TitledBorder.LEFT, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(33, 150, 243)));
        JPanel kiralamaFormPanel = new JPanel(new GridBagLayout());
        kiralamaFormPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbcK = new GridBagConstraints();
        gbcK.insets = new Insets(8, 8, 8, 8); gbcK.fill = GridBagConstraints.HORIZONTAL;
        gbcK.gridx = 0; gbcK.gridy = 0; kiralamaFormPanel.add(new JLabel("Müşteri Seç:"), gbcK);
        gbcK.gridx = 1; gbcK.weightx = 0.5; comboMusteriSec = new JComboBox<>(); kiralamaFormPanel.add(comboMusteriSec, gbcK);
        gbcK.gridx = 2; gbcK.weightx = 0; kiralamaFormPanel.add(new JLabel("Araç Seç (Boş):"), gbcK);
        gbcK.gridx = 3; gbcK.weightx = 0.5; comboAracSec = new JComboBox<>(); kiralamaFormPanel.add(comboAracSec, gbcK);
        gbcK.gridx = 0; gbcK.gridy = 1; kiralamaFormPanel.add(new JLabel("Başlangıç (GG/AA/YYYY):"), gbcK);
        gbcK.gridx = 1; gbcK.weightx = 0.5; txtBaslangic = new JTextField(); kiralamaFormPanel.add(txtBaslangic, gbcK);
        gbcK.gridx = 2; gbcK.weightx = 0; kiralamaFormPanel.add(new JLabel("Bitiş (GG/AA/YYYY):"), gbcK);
        gbcK.gridx = 3; gbcK.weightx = 0.5; txtBitis = new JTextField(); kiralamaFormPanel.add(txtBitis, gbcK);
        gbcK.gridx = 0; gbcK.gridy = 2; kiralamaFormPanel.add(new JLabel("Alınan KM:"), gbcK);
        gbcK.gridx = 1; gbcK.weightx = 0.5; txtAlinanKm = new JTextField(); kiralamaFormPanel.add(txtAlinanKm, gbcK);
        gbcK.gridx = 2; gbcK.weightx = 0; kiralamaFormPanel.add(new JLabel("Depozito (₺):"), gbcK);
        gbcK.gridx = 3; gbcK.weightx = 0.5; txtDepozito = new JTextField(); kiralamaFormPanel.add(txtDepozito, gbcK);
        gbcK.gridx = 0; gbcK.gridy = 3; kiralamaFormPanel.add(new JLabel("Toplam Ücret:"), gbcK);
        gbcK.gridx = 1; gbcK.weightx = 0.5; lblToplamUcret = new JLabel("0.00 ₺"); lblToplamUcret.setFont(new Font("Segoe UI", Font.BOLD, 20)); lblToplamUcret.setForeground(new Color(33, 150, 243)); kiralamaFormPanel.add(lblToplamUcret, gbcK);
        JButton btnKirala = new JButton("Sözleşmeyi Onayla & Kirala"); btnKirala.setBackground(new Color(40, 167, 69)); btnKirala.setForeground(Color.WHITE); btnKirala.setFont(new Font("Segoe UI", Font.BOLD, 16)); btnKirala.setPreferredSize(new Dimension(250, 45));
        gbcK.gridx = 2; gbcK.gridy = 3; gbcK.gridwidth = 2; JPanel kiralaButonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT)); kiralaButonPanel.add(btnKirala); kiralamaFormPanel.add(kiralaButonPanel, gbcK);
        kiralamaFormWrapper.add(kiralamaFormPanel, BorderLayout.CENTER);
        tabloAktifKiralamalar = new JTable(); tabloAktifKiralamalar.setRowHeight(30); tabloAktifKiralamalar.setShowVerticalLines(false);
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnIadeAl = new JButton("Seçili Aracı İade Al"); btnIadeAl.setBackground(new Color(255, 152, 0)); btnIadeAl.setForeground(Color.WHITE); btnIadeAl.setFont(new Font("Segoe UI", Font.BOLD, 14)); btnIadeAl.setPreferredSize(new Dimension(200, 40)); bottomPanel.add(btnIadeAl);
        JPanel kiralamaContent = new JPanel(new BorderLayout(0, 10)); kiralamaContent.add(new JScrollPane(tabloAktifKiralamalar), BorderLayout.CENTER); kiralamaContent.add(bottomPanel, BorderLayout.SOUTH);
        kiralamaTab.add(kiralamaFormWrapper, BorderLayout.NORTH); kiralamaTab.add(kiralamaContent, BorderLayout.CENTER);
        tabbedPane.addTab("  Kiralama İşlemleri  ", kiralamaTab);

        // ================= 4. BAKIM SEKMESİ =================
        JPanel bakimTab = new JPanel(new BorderLayout(10, 10));
        bakimTab.setBorder(new EmptyBorder(10, 10, 10, 10));
        JPanel bakimFormWrapper = new JPanel(new BorderLayout());
        bakimFormWrapper.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Aracı Bakıma / Servise Gönder", TitledBorder.LEFT, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(220, 53, 69)));
        JPanel bakimFormPanel = new JPanel(new GridBagLayout());
        bakimFormPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbcB = new GridBagConstraints();
        gbcB.insets = new Insets(8, 8, 8, 8); gbcB.fill = GridBagConstraints.HORIZONTAL;
        gbcB.gridx = 0; gbcB.gridy = 0; bakimFormPanel.add(new JLabel("Araç Seç (Boş Olanlar):"), gbcB);
        gbcB.gridx = 1; gbcB.weightx = 0.5; comboBakimArac = new JComboBox<>(); bakimFormPanel.add(comboBakimArac, gbcB);
        gbcB.gridx = 2; gbcB.weightx = 0; bakimFormPanel.add(new JLabel("Bakım Tarihi (GG/AA/YYYY):"), gbcB);
        gbcB.gridx = 3; gbcB.weightx = 0.5; txtBakimTarih = new JTextField(); bakimFormPanel.add(txtBakimTarih, gbcB);
        gbcB.gridx = 0; gbcB.gridy = 1; bakimFormPanel.add(new JLabel("Bakım Türü:"), gbcB);
        gbcB.gridx = 1; gbcB.weightx = 0.5; comboBakimTuru = new JComboBox<>(new String[]{"Periyodik Bakım", "Lastik Değişimi", "Arıza / Onarım", "Kaporta / Boya"}); bakimFormPanel.add(comboBakimTuru, gbcB);
        gbcB.gridx = 2; gbcB.weightx = 0; bakimFormPanel.add(new JLabel("Maliyet (₺):"), gbcB);
        gbcB.gridx = 3; gbcB.weightx = 0.5; txtBakimMaliyet = new JTextField(); bakimFormPanel.add(txtBakimMaliyet, gbcB);
        gbcB.gridx = 0; gbcB.gridy = 2; bakimFormPanel.add(new JLabel("Açıklama:"), gbcB);
        gbcB.gridx = 1; gbcB.gridwidth = 3; gbcB.weightx = 1.0; txtBakimAciklama = new JTextField(); bakimFormPanel.add(txtBakimAciklama, gbcB);
        JPanel bakimButonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBakimaAl = new JButton("Bakıma Al"); btnBakimaAl.setBackground(new Color(220, 53, 69)); btnBakimaAl.setForeground(Color.WHITE);
        JButton btnBakimTamamla = new JButton("Bakımı Tamamla"); btnBakimTamamla.setBackground(new Color(40, 167, 69)); btnBakimTamamla.setForeground(Color.WHITE);
        bakimButonPanel.add(btnBakimaAl); bakimButonPanel.add(btnBakimTamamla);
        bakimFormWrapper.add(bakimFormPanel, BorderLayout.CENTER); bakimFormWrapper.add(bakimButonPanel, BorderLayout.EAST);
        tabloBakimlar = new JTable(); tabloBakimlar.setRowHeight(30); tabloBakimlar.setShowVerticalLines(false);
        bakimTab.add(bakimFormWrapper, BorderLayout.NORTH); bakimTab.add(new JScrollPane(tabloBakimlar), BorderLayout.CENTER);
        tabbedPane.addTab("  Bakım / Servis  ", bakimTab);

        // ================= 5. DASHBOARD (YENİ) =================
        JPanel dashboardTab = new JPanel(new BorderLayout(10, 10));
        dashboardTab.setBorder(new EmptyBorder(10, 10, 10, 10));

        // İstatistik Kartları Paneli
        JPanel statsPanel = new JPanel(new GridLayout(1, 5, 15, 0));
        statsPanel.setPreferredSize(new Dimension(0, 120));

        lblToplamArac = createStatCard("Toplam Araç", "0", new Color(33, 150, 243), statsPanel); // Mavi
        lblKirada = createStatCard("Kirada", "0", new Color(255, 152, 0), statsPanel); // Turuncu
        lblBosta = createStatCard("Boşta", "0", new Color(40, 167, 69), statsPanel); // Yeşil
        lblBakimda = createStatCard("Bakımda", "0", new Color(220, 53, 69), statsPanel); // Kırmızı
        lblToplamKazanc = createStatCard("Toplam Kazanç", "0 ₺", new Color(156, 39, 176), statsPanel); // Mor

        chartPanelWrapper = new JPanel(new BorderLayout());
        chartPanelWrapper.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Aylık Kiralama Kazanç Grafiği", TitledBorder.LEFT, TitledBorder.TOP, new Font("Segoe UI", Font.BOLD, 14), new Color(33, 150, 243)));

        JPanel dashContent = new JPanel(new BorderLayout(0, 20));
        dashContent.add(statsPanel, BorderLayout.NORTH);
        dashContent.add(chartPanelWrapper, BorderLayout.CENTER);
        dashboardTab.add(dashContent, BorderLayout.CENTER);

        tabbedPane.addTab("  Yönetim Paneli (Dashboard)  ", dashboardTab);

        add(tabbedPane);

        // --- OLAYLAR (LISTENERS) ---
        btnMusteriEkle.addActionListener(e -> musteriEkle());
        btnMusteriSil.addActionListener(e -> musteriSil());
        btnAracEkle.addActionListener(e -> aracEkle());
        btnAracSil.addActionListener(e -> aracSil());
        btnKirala.addActionListener(e -> aracKirala());
        btnIadeAl.addActionListener(e -> iadeAl());
        btnBakimaAl.addActionListener(e -> bakimaAl());
        btnBakimTamamla.addActionListener(e -> bakimTamamla());

        txtBaslangic.addKeyListener(new java.awt.event.KeyAdapter() { public void keyReleased(java.awt.event.KeyEvent evt) { hesaplaFiyat(); }});
        txtBitis.addKeyListener(new java.awt.event.KeyAdapter() { public void keyReleased(java.awt.event.KeyEvent evt) { hesaplaFiyat(); }});
        comboAracSec.addActionListener(e -> hesaplaFiyat());

        // Sekme değiştiğinde Dashboard'u yenile
        tabbedPane.addChangeListener(e -> {
            if (tabbedPane.getSelectedIndex() == 4) { // Dashboard sekmesi
                istatistikleriGuncelle();
            }
        });

        // İlk yükleme
        Veritabani.tablolariOlustur();
        tablolariYukle();
        comboBoxlariDoldur();
        istatistikleriGuncelle(); // Dashboard'u doldur
    }

    // İstatistik Kartı Oluşturucu Yardımcı Metot
    private JLabel createStatCard(String title, String value, Color color, JPanel parent) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2, true),
                new EmptyBorder(10, 15, 10, 15)
        ));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setForeground(Color.GRAY);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JLabel lblValue = new JLabel(value);
        lblValue.setForeground(color);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblValue.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        parent.add(card);
        return lblValue;
    }

    // Dashboard İstatistiklerini ve Grafiği Güncelle
    private void istatistikleriGuncelle() {
        try (Connection conn = Veritabani.baglan()) {
            // 1. Araç Sayıları
            ResultSet rs1 = conn.createStatement().executeQuery("SELECT COUNT(*) as total FROM araclar");
            if (rs1.next()) lblToplamArac.setText(String.valueOf(rs1.getInt("total")));

            ResultSet rs2 = conn.createStatement().executeQuery("SELECT COUNT(*) as total FROM araclar WHERE durum = 'Kirada'");
            if (rs2.next()) lblKirada.setText(String.valueOf(rs2.getInt("total")));

            ResultSet rs3 = conn.createStatement().executeQuery("SELECT COUNT(*) as total FROM araclar WHERE durum = 'Boş'");
            if (rs3.next()) lblBosta.setText(String.valueOf(rs3.getInt("total")));

            ResultSet rs4 = conn.createStatement().executeQuery("SELECT COUNT(*) as total FROM araclar WHERE durum = 'Bakımda'");
            if (rs4.next()) lblBakimda.setText(String.valueOf(rs4.getInt("total")));

            // 2. Toplam Kazanç (Aktif ve Geçmiş Tüm Kiralamalar)
            ResultSet rs5 = conn.createStatement().executeQuery("SELECT SUM(toplam_ucret) as total FROM kiralamalar");
            if (rs5.next()) {
                double kazanc = rs5.getDouble("total");
                lblToplamKazanc.setText(String.format("%.0f ₺", kazanc));
            }

            // 3. Aylık Kazanç Grafiği (Tarihe göre grupla - SQLite için substr kullanıyoruz)
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            String chartSql = "SELECT substr(baslangic_tarihi, 4, 2) AS ay, SUM(toplam_ucret) AS kazanc " +
                    "FROM kiralamalar GROUP BY ay ORDER BY ay";
            ResultSet rsChart = conn.createStatement().executeQuery(chartSql);
            while (rsChart.next()) {
                String ay = rsChart.getString("ay");
                double kazanc = rsChart.getDouble("kazanc");
                dataset.addValue(kazanc, "Kazanç", ay);
            }

            // JFreeChart ile Sütun Grafiği Çiz
            JFreeChart barChart = ChartFactory.createBarChart(
                    "", "Ay", "Kazanç (₺)",
                    dataset, PlotOrientation.VERTICAL, false, true, false);
            barChart.setBackgroundPaint(Color.WHITE);

            // Grafiği Panele Ekle
            ChartPanel chartPanel = new ChartPanel(barChart);
            chartPanel.setPreferredSize(new Dimension(800, 400));
            chartPanelWrapper.removeAll();
            chartPanelWrapper.add(chartPanel, BorderLayout.CENTER);
            chartPanelWrapper.revalidate();
            chartPanelWrapper.repaint();

        } catch (SQLException ex) { System.out.println("Dashboard Hatası: " + ex.getMessage()); }
    }

    private void tablolariYukle() {
        musterileriTabloyaYukle();
        araclariTabloyaYukle();
        aktifKiralamalariYukle();
        bakimlariTabloyaYukle();
    }

    private void comboBoxlariDoldur() {
        comboMusteriSec.removeAllItems(); comboAracSec.removeAllItems(); comboBakimArac.removeAllItems();
        try (Connection conn = Veritabani.baglan()) {
            ResultSet rsM = conn.createStatement().executeQuery("SELECT id, ad_soyad FROM musteriler");
            while (rsM.next()) comboMusteriSec.addItem(rsM.getInt("id") + " - " + rsM.getString("ad_soyad"));
            ResultSet rsA = conn.createStatement().executeQuery("SELECT id, plaka, marka FROM araclar WHERE durum = 'Boş'");
            while (rsA.next()) {
                String item = rsA.getInt("id") + " - " + rsA.getString("plaka") + " (" + rsA.getString("marka") + ")";
                comboAracSec.addItem(item);
                comboBakimArac.addItem(item);
            }
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }

    // --- MÜŞTERİ İŞLEMLERİ ---
    private void musteriEkle() {
        if (txtMAd.getText().isEmpty() || txtMTel.getText().isEmpty() || txtMEhliyet.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Lütfen en az Ad, Telefon ve Ehliyet No girin!"); return; }
        try (Connection conn = Veritabani.baglan()) {
            String sql = "INSERT INTO musteriler (ad_soyad, telefon, email, ehliyet_no, adres) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, txtMAd.getText()); pstmt.setString(2, txtMTel.getText()); pstmt.setString(3, txtMEmail.getText()); pstmt.setString(4, txtMEhliyet.getText()); pstmt.setString(5, txtMAdres.getText());
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Müşteri başarıyla eklendi!");
            txtMAd.setText(""); txtMTel.setText(""); txtMEmail.setText(""); txtMEhliyet.setText(""); txtMAdres.setText("");
            musterileriTabloyaYukle(); comboBoxlariDoldur();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage()); }
    }
    private void musteriSil() {
        int row = tabloMusteriler.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Lütfen silinecek müşteriyi tablodan seçin!"); return; }
        int id = (int) tabloMusteriler.getValueAt(row, 0);
        try (Connection conn = Veritabani.baglan()) {
            PreparedStatement pstmt = conn.prepareStatement("DELETE FROM musteriler WHERE id = ?"); pstmt.setInt(1, id); pstmt.executeUpdate();
            musterileriTabloyaYukle(); comboBoxlariDoldur(); JOptionPane.showMessageDialog(this, "Müşteri silindi.");
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }
    private void musterileriTabloyaYukle() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Ad Soyad", "Telefon", "E-Posta", "Ehliyet No", "Adres"}, 0);
        try (Connection conn = Veritabani.baglan()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM musteriler");
            while (rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("ad_soyad"), rs.getString("telefon"), rs.getString("email"), rs.getString("ehliyet_no"), rs.getString("adres")});
            tabloMusteriler.setModel(model); tabloMusteriler.getColumnModel().getColumn(0).setMinWidth(0); tabloMusteriler.getColumnModel().getColumn(0).setMaxWidth(0);
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }

    // --- ARAÇ İŞLEMLERİ ---
    private void aracEkle() {
        if (txtPlaka.getText().isEmpty() || txtMarka.getText().isEmpty() || txtFiyat.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Lütfen en az Plaka, Marka ve Fiyat girin!"); return; }
        try (Connection conn = Veritabani.baglan()) {
            String sql = "INSERT INTO araclar (plaka, marka, model, yil, vites, yakit, km, gunluk_fiyat) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, txtPlaka.getText().toUpperCase()); pstmt.setString(2, txtMarka.getText()); pstmt.setString(3, txtModel.getText());
            pstmt.setInt(4, txtYil.getText().isEmpty() ? 0 : Integer.parseInt(txtYil.getText()));
            pstmt.setString(5, comboVites.getSelectedItem().toString()); pstmt.setString(6, comboYakit.getSelectedItem().toString());
            pstmt.setInt(7, txtKm.getText().isEmpty() ? 0 : Integer.parseInt(txtKm.getText()));
            pstmt.setDouble(8, Double.parseDouble(txtFiyat.getText()));
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Araç başarıyla eklendi!");
            txtPlaka.setText(""); txtMarka.setText(""); txtModel.setText(""); txtYil.setText(""); txtKm.setText(""); txtFiyat.setText("");
            araclariTabloyaYukle(); comboBoxlariDoldur();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Hata (Plaka benzersiz olmalıdır): " + ex.getMessage()); }
    }
    private void aracSil() {
        int row = tabloAraclar.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Lütfen silinecek aracı tablodan seçin!"); return; }
        int id = (int) tabloAraclar.getValueAt(row, 0);
        try (Connection conn = Veritabani.baglan()) {
            PreparedStatement pstmt = conn.prepareStatement("DELETE FROM araclar WHERE id = ?"); pstmt.setInt(1, id); pstmt.executeUpdate();
            araclariTabloyaYukle(); comboBoxlariDoldur(); JOptionPane.showMessageDialog(this, "Araç silindi.");
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }
    private void araclariTabloyaYukle() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Plaka", "Marka", "Model", "Yıl", "Vites", "Yakıt", "KM", "Fiyat", "Durum"}, 0);
        try (Connection conn = Veritabani.baglan()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM araclar");
            while (rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("plaka"), rs.getString("marka"), rs.getString("model"), rs.getInt("yil"), rs.getString("vites"), rs.getString("yakit"), rs.getInt("km"), rs.getDouble("gunluk_fiyat") + " ₺", rs.getString("durum")});
            tabloAraclar.setModel(model); tabloAraclar.getColumnModel().getColumn(0).setMinWidth(0); tabloAraclar.getColumnModel().getColumn(0).setMaxWidth(0);
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }

    // --- KİRALAMA İŞLEMLERİ ---
    private void hesaplaFiyat() {
        if (comboAracSec.getSelectedItem() == null || txtBaslangic.getText().isEmpty() || txtBitis.getText().isEmpty()) return;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); sdf.setLenient(false);
            Date baslangic = sdf.parse(txtBaslangic.getText()); Date bitis = sdf.parse(txtBitis.getText());
            long gunSayisi = TimeUnit.DAYS.convert(bitis.getTime() - baslangic.getTime(), TimeUnit.MILLISECONDS);
            if (gunSayisi < 1) { lblToplamUcret.setText("Hatalı Tarih"); return; }
            int aracId = Integer.parseInt(comboAracSec.getSelectedItem().toString().split(" - ")[0]);
            try (Connection conn = Veritabani.baglan()) {
                PreparedStatement pstmt = conn.prepareStatement("SELECT gunluk_fiyat FROM araclar WHERE id = ?");
                pstmt.setInt(1, aracId); ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    double toplam = rs.getDouble("gunluk_fiyat") * gunSayisi;
                    lblToplamUcret.setText(String.format("%.2f ₺ (%d Gün)", toplam, gunSayisi));
                }
            }
        } catch (ParseException | SQLException ex) { lblToplamUcret.setText("Tarih Formatı Hatalı!"); }
    }

    private void aracKirala() {
        if (comboMusteriSec.getSelectedItem() == null || comboAracSec.getSelectedItem() == null || txtBaslangic.getText().isEmpty() || txtBitis.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Lütfen tüm zorunlu alanları doldurun!"); return; }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); sdf.setLenient(false);
            Date baslangic = sdf.parse(txtBaslangic.getText()); Date bitis = sdf.parse(txtBitis.getText());
            if (TimeUnit.DAYS.convert(bitis.getTime() - baslangic.getTime(), TimeUnit.MILLISECONDS) < 1) { JOptionPane.showMessageDialog(this, "Bitiş tarihi başlangıçtan sonra olmalıdır!"); return; }

            int aracId = Integer.parseInt(comboAracSec.getSelectedItem().toString().split(" - ")[0]);
            int musteriId = Integer.parseInt(comboMusteriSec.getSelectedItem().toString().split(" - ")[0]);
            int alinanKm = txtAlinanKm.getText().isEmpty() ? 0 : Integer.parseInt(txtAlinanKm.getText());
            double depozito = txtDepozito.getText().isEmpty() ? 0 : Double.parseDouble(txtDepozito.getText());

            double toplam = 0;
            try (Connection conn = Veritabani.baglan()) {
                PreparedStatement p1 = conn.prepareStatement("SELECT gunluk_fiyat FROM araclar WHERE id = ?");
                p1.setInt(1, aracId); ResultSet rs = p1.executeQuery();
                if (rs.next()) toplam = rs.getDouble("gunluk_fiyat") * TimeUnit.DAYS.convert(bitis.getTime() - baslangic.getTime(), TimeUnit.MILLISECONDS);

                String sql = "INSERT INTO kiralamalar (arac_id, musteri_id, baslangic_tarihi, bitis_tarihi, alinan_km, toplam_ucret, depozito) VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement p2 = conn.prepareStatement(sql);
                p2.setInt(1, aracId); p2.setInt(2, musteriId); p2.setString(3, txtBaslangic.getText()); p2.setString(4, txtBitis.getText());
                p2.setInt(5, alinanKm); p2.setDouble(6, toplam); p2.setDouble(7, depozito);
                p2.executeUpdate();

                PreparedStatement p3 = conn.prepareStatement("UPDATE araclar SET durum = 'Kirada', km = ? WHERE id = ?");
                p3.setInt(1, alinanKm); p3.setInt(2, aracId); p3.executeUpdate();

                JOptionPane.showMessageDialog(this, "Sözleşme onaylandı, araç kiralandı!");
                txtBaslangic.setText(""); txtBitis.setText(""); txtAlinanKm.setText(""); txtDepozito.setText(""); lblToplamUcret.setText("0.00 ₺");
                tablolariYukle(); comboBoxlariDoldur();
            }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage()); }
    }

    private void aktifKiralamalariYukle() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Sözleşme ID", "Plaka", "Müşteri", "Başlangıç", "Bitiş", "Alınan KM", "Ücret", "Depozito", "Araç ID"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        try (Connection conn = Veritabani.baglan()) {
            String sql = "SELECT k.id, a.plaka, m.ad_soyad, k.baslangic_tarihi, k.bitis_tarihi, k.alinan_km, k.toplam_ucret, k.depozito, a.id AS arac_id " +
                    "FROM kiralamalar k JOIN araclar a ON k.arac_id = a.id JOIN musteriler m ON k.musteri_id = m.id WHERE k.aktif_mi = 1";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while (rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getString("plaka"), rs.getString("ad_soyad"), rs.getString("baslangic_tarihi"), rs.getString("bitis_tarihi"), rs.getInt("alinan_km"), rs.getDouble("toplam_ucret") + " ₺", rs.getDouble("depozito") + " ₺", rs.getInt("arac_id")});
            tabloAktifKiralamalar.setModel(model);
            tabloAktifKiralamalar.getColumnModel().getColumn(0).setMinWidth(0); tabloAktifKiralamalar.getColumnModel().getColumn(0).setMaxWidth(0);
            tabloAktifKiralamalar.getColumnModel().getColumn(8).setMinWidth(0); tabloAktifKiralamalar.getColumnModel().getColumn(8).setMaxWidth(0);
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }

    private void iadeAl() {
        int seciliSatir = tabloAktifKiralamalar.getSelectedRow();
        if (seciliSatir == -1) { JOptionPane.showMessageDialog(this, "Lütfen iade alınacak aracı tablodan seçin!"); return; }
        int kiralamaId = (int) tabloAktifKiralamalar.getValueAt(seciliSatir, 0);
        int aracId = (int) tabloAktifKiralamalar.getValueAt(seciliSatir, 8);
        int onay = JOptionPane.showConfirmDialog(this, "Araç iade alındı mı? (Hasarsız teslim)", "Onay", JOptionPane.YES_NO_OPTION);
        if (onay == JOptionPane.YES_OPTION) {
            try (Connection conn = Veritabani.baglan()) {
                PreparedStatement p1 = conn.prepareStatement("UPDATE kiralamalar SET aktif_mi = 0 WHERE id = ?"); p1.setInt(1, kiralamaId); p1.executeUpdate();
                PreparedStatement p2 = conn.prepareStatement("UPDATE araclar SET durum = 'Boş' WHERE id = ?"); p2.setInt(1, aracId); p2.executeUpdate();
                JOptionPane.showMessageDialog(this, "Araç iade alındı ve tekrar filoya eklendi!");
                tablolariYukle(); comboBoxlariDoldur();
            } catch (SQLException ex) { System.out.println(ex.getMessage()); }
        }
    }

    // --- BAKIM İŞLEMLERİ ---
    private void bakimaAl() {
        if (comboBakimArac.getSelectedItem() == null || txtBakimTarih.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Lütfen araç ve tarih seçin!"); return; }
        int aracId = Integer.parseInt(comboBakimArac.getSelectedItem().toString().split(" - ")[0]);
        String tarih = txtBakimTarih.getText(); String tur = comboBakimTuru.getSelectedItem().toString();
        String aciklama = txtBakimAciklama.getText(); double maliyet = txtBakimMaliyet.getText().isEmpty() ? 0 : Double.parseDouble(txtBakimMaliyet.getText());
        try (Connection conn = Veritabani.baglan()) {
            String sql = "INSERT INTO bakimlar (arac_id, baslangic_tarihi, bakim_turu, aciklama, maliyet) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement p1 = conn.prepareStatement(sql);
            p1.setInt(1, aracId); p1.setString(2, tarih); p1.setString(3, tur); p1.setString(4, aciklama); p1.setDouble(5, maliyet); p1.executeUpdate();
            PreparedStatement p2 = conn.prepareStatement("UPDATE araclar SET durum = 'Bakımda' WHERE id = ?"); p2.setInt(1, aracId); p2.executeUpdate();
            JOptionPane.showMessageDialog(this, "Araç bakıma alındı, kiralama listesinden düşürüldü.");
            txtBakimTarih.setText(""); txtBakimAciklama.setText(""); txtBakimMaliyet.setText("");
            tablolariYukle(); comboBoxlariDoldur();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage()); }
    }

    private void bakimTamamla() {
        int seciliSatir = tabloBakimlar.getSelectedRow();
        if (seciliSatir == -1) { JOptionPane.showMessageDialog(this, "Lütfen tablodan tamamlanacak bakımı seçin!"); return; }
        int bakimId = (int) tabloBakimlar.getValueAt(seciliSatir, 0);
        int aracId = (int) tabloBakimlar.getValueAt(seciliSatir, 1);
        try (Connection conn = Veritabani.baglan()) {
            PreparedStatement p1 = conn.prepareStatement("UPDATE bakimlar SET durum = 'Tamamlandı' WHERE id = ?"); p1.setInt(1, bakimId); p1.executeUpdate();
            PreparedStatement p2 = conn.prepareStatement("UPDATE araclar SET durum = 'Boş' WHERE id = ?"); p2.setInt(1, aracId); p2.executeUpdate();
            JOptionPane.showMessageDialog(this, "Bakım tamamlandı, araç tekrar filoya katıldı!");
            tablolariYukle(); comboBoxlariDoldur();
        } catch (SQLException ex) { JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage()); }
    }

    private void bakimlariTabloyaYukle() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"Bakım ID", "Araç ID", "Plaka", "Tarih", "Tür", "Açıklama", "Maliyet", "Durum"}, 0) { @Override public boolean isCellEditable(int row, int column) { return false; } };
        try (Connection conn = Veritabani.baglan()) {
            String sql = "SELECT b.id, a.id as arac_id, a.plaka, b.baslangic_tarihi, b.bakim_turu, b.aciklama, b.maliyet, b.durum " +
                    "FROM bakimlar b JOIN araclar a ON b.arac_id = a.id ORDER BY b.id DESC";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while (rs.next()) model.addRow(new Object[]{rs.getInt("id"), rs.getInt("arac_id"), rs.getString("plaka"), rs.getString("baslangic_tarihi"), rs.getString("bakim_turu"), rs.getString("aciklama"), rs.getDouble("maliyet") + " ₺", rs.getString("durum")});
            tabloBakimlar.setModel(model);
            tabloBakimlar.getColumnModel().getColumn(0).setMinWidth(0); tabloBakimlar.getColumnModel().getColumn(0).setMaxWidth(0);
            tabloBakimlar.getColumnModel().getColumn(1).setMinWidth(0); tabloBakimlar.getColumnModel().getColumn(1).setMaxWidth(0);
        } catch (SQLException ex) { System.out.println(ex.getMessage()); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AnaEkran().setVisible(true));
    }
}
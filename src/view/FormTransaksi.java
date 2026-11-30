package view;

import controller.BarangController;
import controller.TransaksiController;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.sql.Timestamp;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import model.Admins;
import model.Barang;
import model.DetailTransaksi;
import model.Pembayaran;
import model.Transaksi;

public class FormTransaksi extends javax.swing.JFrame {

    private final Admins currentUser;
    private final BarangController barangController = new BarangController();
    private final TransaksiController transaksiController = new TransaksiController();
    private final DecimalFormat df = new DecimalFormat("#,##0");

    private List<Barang> katalogList = new ArrayList<>();
    private final List<DetailTransaksi> keranjangList = new ArrayList<>();

    public FormTransaksi() {
        this(new Admins(1, "admin", "admin123", "Administrator", "admin"));
    }

    public FormTransaksi(Admins currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);

        tblKatalog.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblKatalog.setRowHeight(24);
        tblKeranjang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblKeranjang.setRowHeight(24);

        DocumentListener dl = new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { hitungTotal(); }
            @Override public void removeUpdate(DocumentEvent e) { hitungTotal(); }
            @Override public void changedUpdate(DocumentEvent e) { hitungTotal(); }
        };
        txtDiskon.getDocument().addDocumentListener(dl);
        txtBayar.getDocument().addDocumentListener(dl);

        refreshData();
    }

    public final void refreshData() {
        lblKodeTrx.setText(transaksiController.generateKodeTransaksi());
        loadKatalog(txtCari.getText().trim());
        hitungTotal();
    }

    private void loadKatalog(String keyword) {
        katalogList = keyword.isEmpty() ? barangController.getAll() : barangController.cariBarang(keyword);
        DefaultTableModel model = (DefaultTableModel) tblKatalog.getModel();
        model.setRowCount(0);
        for (Barang b : katalogList) {
            model.addRow(new Object[]{
                b.getKodeBarang(),
                b.getNamaBarang(),
                b.getNamaKategori(),
                "Rp " + df.format(b.getHarga()),
                b.getStok()
            });
        }
    }

    private void renderKeranjang() {
        DefaultTableModel model = (DefaultTableModel) tblKeranjang.getModel();
        model.setRowCount(0);
        for (DetailTransaksi d : keranjangList) {
            model.addRow(new Object[]{
                d.getKodeBarang(),
                d.getNamaBarang(),
                "Rp " + df.format(d.getHargaSatuan()),
                d.getJumlah(),
                "Rp " + df.format(d.getSubTotal())
            });
        }
        hitungTotal();
    }

    private double getSubtotal() {
        double sum = 0;
        for (DetailTransaksi d : keranjangList) sum += d.getSubTotal();
        return sum;
    }

    private double getDiskonPersen() {
        try {
            double v = Double.parseDouble(txtDiskon.getText().trim());
            if (v < 0) return 0;
            if (v > 100) return 100;
            return v;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private double getTotalBayar() {
        double sub = getSubtotal();
        return sub - (sub * getDiskonPersen() / 100.0);
    }

    private void hitungTotal() {
        double sub = getSubtotal();
        double total = getTotalBayar();
        lblSubtotal.setText("Rp " + df.format(sub));
        lblTotal.setText("Rp " + df.format(total));

        if (rbQris.isSelected()) {
            lblKembalian.setText("Rp 0");
            return;
        }
        try {
            double bayar = Double.parseDouble(txtBayar.getText().trim());
            double kembali = bayar - total;
            lblKembalian.setText(kembali >= 0 ? "Rp " + df.format(kembali) : "Kurang Rp " + df.format(-kembali));
        } catch (NumberFormatException e) {
            lblKembalian.setText("Rp 0");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgMetode = new javax.swing.ButtonGroup();
        lblJudul = new javax.swing.JLabel();
        lblNoTrxTitle = new javax.swing.JLabel();
        lblKodeTrx = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lblKatalog = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnResetCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKatalog = new javax.swing.JTable();
        lblQty = new javax.swing.JLabel();
        spnQty = new javax.swing.JSpinner();
        btnTambahKeranjang = new javax.swing.JButton();
        lblKeranjang = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblKeranjang = new javax.swing.JTable();
        btnHapusItem = new javax.swing.JButton();
        btnKosongkan = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        lblSubtotalTitle = new javax.swing.JLabel();
        lblSubtotal = new javax.swing.JLabel();
        lblDiskonTitle = new javax.swing.JLabel();
        txtDiskon = new javax.swing.JTextField();
        lblTotalTitle = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblMetodeTitle = new javax.swing.JLabel();
        rbTunai = new javax.swing.JRadioButton();
        rbQris = new javax.swing.JRadioButton();
        lblBayarTitle = new javax.swing.JLabel();
        txtBayar = new javax.swing.JTextField();
        lblKembaliTitle = new javax.swing.JLabel();
        lblKembalian = new javax.swing.JLabel();
        btnBayar = new javax.swing.JButton();
        btnTutup = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kasir / Transaksi");

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblJudul.setText("Kasir / Transaksi");

        lblNoTrxTitle.setText("No. Transaksi:");

        lblKodeTrx.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblKodeTrx.setText("TRX-...");

        lblKatalog.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblKatalog.setText("Katalog Barang");

        txtCari.addActionListener(this::txtCariActionPerformed);

        btnCari.setText("Cari");
        btnCari.addActionListener(this::btnCariActionPerformed);

        btnResetCari.setText("Reset");
        btnResetCari.addActionListener(this::btnResetCariActionPerformed);

        tblKatalog.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode", "Nama Barang", "Kategori", "Harga", "Stok"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblKatalog);

        lblQty.setText("Qty:");

        spnQty.setModel(new javax.swing.SpinnerNumberModel(1, 1, 999, 1));

        btnTambahKeranjang.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTambahKeranjang.setText("+ Tambah ke Keranjang");
        btnTambahKeranjang.addActionListener(this::btnTambahKeranjangActionPerformed);

        lblKeranjang.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblKeranjang.setText("Keranjang Belanja");

        tblKeranjang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode", "Nama Barang", "Harga", "Qty", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblKeranjang);

        btnHapusItem.setText("Hapus Item");
        btnHapusItem.addActionListener(this::btnHapusItemActionPerformed);

        btnKosongkan.setText("Kosongkan");
        btnKosongkan.addActionListener(this::btnKosongkanActionPerformed);

        lblSubtotalTitle.setText("Subtotal:");

        lblSubtotal.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSubtotal.setText("Rp 0");

        lblDiskonTitle.setText("Diskon (%):");

        txtDiskon.setText("0");

        lblTotalTitle.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTotalTitle.setText("Total Bayar:");

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTotal.setText("Rp 0");

        lblMetodeTitle.setText("Metode Bayar:");

        bgMetode.add(rbTunai);
        rbTunai.setSelected(true);
        rbTunai.setText("TUNAI");
        rbTunai.addActionListener(this::rbTunaiActionPerformed);

        bgMetode.add(rbQris);
        rbQris.setText("QRIS");
        rbQris.addActionListener(this::rbQrisActionPerformed);

        lblBayarTitle.setText("Jumlah Bayar (Rp):");

        lblKembaliTitle.setText("Kembalian:");

        lblKembalian.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblKembalian.setText("Rp 0");

        btnBayar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBayar.setText("Bayar & Lihat Struk");
        btnBayar.addActionListener(this::btnBayarActionPerformed);

        btnTutup.setText("Tutup");
        btnTutup.addActionListener(this::btnTutupActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblJudul)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblNoTrxTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblKodeTrx))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKatalog)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCari)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnResetCari))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblQty)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(spnQty, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnTambahKeranjang)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKeranjang)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
                            .addComponent(jSeparator2)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnHapusItem)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnKosongkan)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblSubtotalTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblDiskonTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblTotalTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblMetodeTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblBayarTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblKembaliTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblSubtotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtDiskon)
                                    .addComponent(lblTotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtBayar)
                                    .addComponent(lblKembalian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(rbTunai)
                                        .addGap(18, 18, 18)
                                        .addComponent(rbQris)
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnBayar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnTutup, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJudul)
                    .addComponent(lblNoTrxTitle)
                    .addComponent(lblKodeTrx))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKatalog)
                    .addComponent(lblKeranjang))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari)
                            .addComponent(btnResetCari))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 370, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblQty)
                            .addComponent(spnQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTambahKeranjang)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnHapusItem)
                            .addComponent(btnKosongkan))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblSubtotalTitle)
                            .addComponent(lblSubtotal))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblDiskonTitle)
                            .addComponent(txtDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblTotalTitle)
                            .addComponent(lblTotal))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblMetodeTitle)
                            .addComponent(rbTunai)
                            .addComponent(rbQris))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblBayarTitle)
                            .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblKembaliTitle)
                            .addComponent(lblKembalian))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTutup, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(16, 16, 16))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        loadKatalog(txtCari.getText().trim());
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        loadKatalog(txtCari.getText().trim());
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnResetCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetCariActionPerformed
        txtCari.setText("");
        loadKatalog("");
    }//GEN-LAST:event_btnResetCariActionPerformed

    private void btnTambahKeranjangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahKeranjangActionPerformed
        int row = tblKatalog.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih barang dari katalog terlebih dahulu.");
            return;
        }
        Barang b = katalogList.get(row);
        int qty = (int) spnQty.getValue();

        int existingQty = 0;
        DetailTransaksi existing = null;
        for (DetailTransaksi d : keranjangList) {
            if (d.getIdBarang() == b.getIdBarang()) {
                existing = d;
                existingQty = d.getJumlah();
                break;
            }
        }

        if (existingQty + qty > b.getStok()) {
            JOptionPane.showMessageDialog(this, "Stok tidak mencukupi! Stok tersedia: " + b.getStok(),
                    "Stok Kurang", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (existing != null) {
            existing.setJumlah(existingQty + qty);
            existing.setSubTotal(existing.getJumlah() * existing.getHargaSatuan());
        } else {
            DetailTransaksi d = new DetailTransaksi();
            d.setIdBarang(b.getIdBarang());
            d.setKodeBarang(b.getKodeBarang());
            d.setNamaBarang(b.getNamaBarang());
            d.setHargaSatuan(b.getHarga());
            d.setJumlah(qty);
            d.setSubTotal(b.getHarga() * qty);
            keranjangList.add(d);
        }
        spnQty.setValue(1);
        renderKeranjang();
    }//GEN-LAST:event_btnTambahKeranjangActionPerformed

    private void btnHapusItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusItemActionPerformed
        int row = tblKeranjang.getSelectedRow();
        if (row >= 0) {
            keranjangList.remove(row);
            renderKeranjang();
        }
    }//GEN-LAST:event_btnHapusItemActionPerformed

    private void btnKosongkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKosongkanActionPerformed
        keranjangList.clear();
        renderKeranjang();
    }//GEN-LAST:event_btnKosongkanActionPerformed

    private void rbTunaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbTunaiActionPerformed
        txtBayar.setEnabled(true);
        txtBayar.setText("");
        hitungTotal();
    }//GEN-LAST:event_rbTunaiActionPerformed

    private void rbQrisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbQrisActionPerformed
        txtBayar.setEnabled(false);
        txtBayar.setText(String.valueOf((long) getTotalBayar()));
        hitungTotal();
    }//GEN-LAST:event_rbQrisActionPerformed

    private void btnBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBayarActionPerformed
        if (keranjangList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang belanja masih kosong!");
            return;
        }
        double sub = getSubtotal();
        double discPct = getDiskonPersen();
        double discNom = sub * discPct / 100.0;
        double total = sub - discNom;
        String metode = rbQris.isSelected() ? "QRIS" : "TUNAI";

        double jumlahBayar;
        if ("QRIS".equals(metode)) {
            jumlahBayar = total;
        } else {
            try {
                jumlahBayar = Double.parseDouble(txtBayar.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Masukkan jumlah bayar tunai yang valid!");
                return;
            }
            if (jumlahBayar < total) {
                JOptionPane.showMessageDialog(this, "Jumlah bayar kurang dari total belanja!");
                return;
            }
        }
        double kembalian = jumlahBayar - total;

        Transaksi trx = new Transaksi();
        trx.setKodeTransaksi(lblKodeTrx.getText());
        trx.setTanggalTransaksi(new Timestamp(System.currentTimeMillis()));
        trx.setIdUser(currentUser.getId());
        trx.setNamaKasir(currentUser.getNamaLengkap());
        trx.setSubtotal(sub);
        trx.setDiskonPersen(discPct);
        trx.setDiskonNominal(discNom);
        trx.setTotalBayar(total);
        trx.setMetodePembayaran(metode);

        Pembayaran pembayaran = new Pembayaran();
        pembayaran.setMetodePembayaran(metode);
        pembayaran.setJumlahBayar(jumlahBayar);
        pembayaran.setKembalian(kembalian);
        pembayaran.setTanggalBayar(new Timestamp(System.currentTimeMillis()));

        List<DetailTransaksi> itemsCopy = new ArrayList<>(keranjangList);
        if (transaksiController.prosesTransaksi(trx, itemsCopy, pembayaran)) {
            new FormStruk(trx, itemsCopy, pembayaran).setVisible(true);
            keranjangList.clear();
            txtDiskon.setText("0");
            txtBayar.setText("");
            rbTunai.setSelected(true);
            txtBayar.setEnabled(true);
            renderKeranjang();
            refreshData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan transaksi: " + transaksiController.getLastError(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnBayarActionPerformed

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgMetode;
    private javax.swing.JButton btnBayar;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapusItem;
    private javax.swing.JButton btnKosongkan;
    private javax.swing.JButton btnResetCari;
    private javax.swing.JButton btnTambahKeranjang;
    private javax.swing.JButton btnTutup;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lblBayarTitle;
    private javax.swing.JLabel lblDiskonTitle;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKatalog;
    private javax.swing.JLabel lblKembaliTitle;
    private javax.swing.JLabel lblKembalian;
    private javax.swing.JLabel lblKeranjang;
    private javax.swing.JLabel lblKodeTrx;
    private javax.swing.JLabel lblMetodeTitle;
    private javax.swing.JLabel lblNoTrxTitle;
    private javax.swing.JLabel lblQty;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JLabel lblSubtotalTitle;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalTitle;
    private javax.swing.JRadioButton rbQris;
    private javax.swing.JRadioButton rbTunai;
    private javax.swing.JSpinner spnQty;
    private javax.swing.JTable tblKatalog;
    private javax.swing.JTable tblKeranjang;
    private javax.swing.JTextField txtBayar;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtDiskon;
    // End of variables declaration//GEN-END:variables
}

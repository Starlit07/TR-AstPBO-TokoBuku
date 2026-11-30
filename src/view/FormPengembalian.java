package view;

import controller.DetailTransaksiController;
import controller.PengembalianController;
import controller.TransaksiController;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.Admins;
import model.DetailPengembalian;
import model.DetailTransaksi;
import model.Pengembalian;
import model.Transaksi;

public class FormPengembalian extends javax.swing.JFrame {

    private final Admins currentUser;
    private final TransaksiController trxController = new TransaksiController();
    private final DetailTransaksiController detailController = new DetailTransaksiController();
    private final PengembalianController returController = new PengembalianController();
    private final DecimalFormat df = new DecimalFormat("#,##0");
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    private Transaksi currentTrx;
    private List<DetailTransaksi> currentDetails = new ArrayList<>();

    public FormPengembalian() {
        this(new Admins(1, "admin", "admin123", "Administrator", "admin"));
    }

    public FormPengembalian(Admins currentUser) {
        this.currentUser = currentUser;
        initComponents();
        setLocationRelativeTo(null);
        tblDetailTrx.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblDetailTrx.setRowHeight(24);
        tblRiwayatRetur.setRowHeight(24);
        refreshData();
    }

    public final void refreshData() {
        DefaultTableModel riwayatModel = (DefaultTableModel) tblRiwayatRetur.getModel();
        riwayatModel.setRowCount(0);
        for (Pengembalian p : returController.getAll()) {
            riwayatModel.addRow(new Object[]{
                p.getTanggalPengembalian() != null ? sdf.format(p.getTanggalPengembalian()) : "-",
                p.getKodeTransaksi(),
                "-",
                "-",
                "Rp " + df.format(p.getTotalPengembalian()),
                p.getAlasan(),
                p.getNamaKasir()
            });
        }
    }

    private void cariTransaksi() {
        String kode = txtKodeTrx.getText().trim();
        if (kode.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan kode transaksi!");
            return;
        }
        currentTrx = trxController.getByKode(kode);
        DefaultTableModel detailModel = (DefaultTableModel) tblDetailTrx.getModel();
        detailModel.setRowCount(0);
        currentDetails.clear();

        if (currentTrx == null) {
            lblInfoTrx.setText("Transaksi tidak ditemukan.");
            JOptionPane.showMessageDialog(this, "Kode transaksi \"" + kode + "\" tidak ditemukan.");
            return;
        }

        lblInfoTrx.setText("Ditemukan: " + currentTrx.getKodeTransaksi()
                + " | Kasir: " + currentTrx.getNamaKasir()
                + " | Total: Rp " + df.format(currentTrx.getTotalBayar()));

        currentDetails = detailController.getByTransaksiId(currentTrx.getIdTransaksi());
        for (DetailTransaksi d : currentDetails) {
            detailModel.addRow(new Object[]{
                d.getKodeBarang(),
                d.getNamaBarang(),
                "Rp " + df.format(d.getHargaSatuan()),
                d.getJumlah(),
                "Rp " + df.format(d.getSubTotal())
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        lblKodeTrx = new javax.swing.JLabel();
        txtKodeTrx = new javax.swing.JTextField();
        btnCariTrx = new javax.swing.JButton();
        lblInfoTrx = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDetailTrx = new javax.swing.JTable();
        lblQty = new javax.swing.JLabel();
        spnQtyRetur = new javax.swing.JSpinner();
        lblAlasan = new javax.swing.JLabel();
        txtAlasan = new javax.swing.JTextField();
        btnProsesRetur = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        lblRiwayat = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblRiwayatRetur = new javax.swing.JTable();
        btnTutup = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pengembalian Barang (Retur)");

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblJudul.setText("Pengembalian Barang (Retur)");

        lblKodeTrx.setText("Kode Transaksi:");

        txtKodeTrx.addActionListener(this::txtKodeTrxActionPerformed);

        btnCariTrx.setText("Cari Transaksi");
        btnCariTrx.addActionListener(this::btnCariTrxActionPerformed);

        lblInfoTrx.setText("Masukkan kode transaksi lalu klik Cari.");

        tblDetailTrx.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode Barang", "Nama Barang", "Harga Satuan", "Qty Beli", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblDetailTrx);

        lblQty.setText("Qty Retur:");

        spnQtyRetur.setModel(new javax.swing.SpinnerNumberModel(1, 1, 999, 1));

        lblAlasan.setText("Alasan:");

        btnProsesRetur.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnProsesRetur.setText("Proses Retur");
        btnProsesRetur.addActionListener(this::btnProsesReturActionPerformed);

        lblRiwayat.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblRiwayat.setText("Riwayat Pengembalian Barang");

        tblRiwayatRetur.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tanggal", "Kode Trx", "Nama Barang", "Qty", "Refund", "Alasan", "Petugas"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblRiwayatRetur);

        btnTutup.setText("Tutup");
        btnTutup.addActionListener(this::btnTutupActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
                    .addComponent(jSeparator1)
                    .addComponent(lblRiwayat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblKodeTrx)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtKodeTrx, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCariTrx)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblInfoTrx, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblQty)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spnQtyRetur, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblAlasan)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAlasan, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnProsesRetur)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnTutup, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKodeTrx)
                    .addComponent(txtKodeTrx, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCariTrx)
                    .addComponent(lblInfoTrx))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblQty)
                    .addComponent(spnQtyRetur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAlasan)
                    .addComponent(txtAlasan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnProsesRetur))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblRiwayat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTutup)
                .addGap(16, 16, 16))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtKodeTrxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKodeTrxActionPerformed
        cariTransaksi();
    }//GEN-LAST:event_txtKodeTrxActionPerformed

    private void btnCariTrxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariTrxActionPerformed
        cariTransaksi();
    }//GEN-LAST:event_btnCariTrxActionPerformed

    private void btnProsesReturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProsesReturActionPerformed
        if (currentTrx == null) {
            JOptionPane.showMessageDialog(this, "Cari transaksi terlebih dahulu!");
            return;
        }
        int row = tblDetailTrx.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih item barang yang ingin diretur dari tabel.");
            return;
        }
        DetailTransaksi d = currentDetails.get(row);
        int qty = (int) spnQtyRetur.getValue();
        String alasan = txtAlasan.getText().trim();

        if (qty > d.getJumlah()) {
            JOptionPane.showMessageDialog(this, "Qty retur (" + qty + ") melebihi qty pembelian (" + d.getJumlah() + ")!");
            return;
        }
        if (alasan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Alasan pengembalian wajib diisi!");
            return;
        }

        double refund = qty * d.getHargaSatuan();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Proses retur " + qty + "x " + d.getNamaBarang()
                        + "\nTotal Refund: Rp " + df.format(refund)
                        + "\nStok barang akan otomatis dikembalikan. Lanjutkan?",
                "Konfirmasi Retur", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        Pengembalian p = new Pengembalian();
        p.setIdTransaksi(currentTrx.getIdTransaksi());
        p.setIdUser(currentUser.getId());
        p.setAlasan(alasan);
        p.setTotalPengembalian(refund);

        DetailPengembalian dp = new DetailPengembalian();
        dp.setIdDetail(d.getIdDetail());
        dp.setIdBarang(d.getIdBarang());
        dp.setNamaBarang(d.getNamaBarang());
        dp.setJumlah(qty);
        dp.setSubTotal(refund);

        List<DetailPengembalian> detailList = new ArrayList<>();
        detailList.add(dp);

        if (returController.prosesPengembalian(p, detailList)) {
            JOptionPane.showMessageDialog(this, "Pengembalian berhasil diproses!\nStok barang telah dikembalikan.");
            txtAlasan.setText("");
            spnQtyRetur.setValue(1);
            refreshData();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal memproses retur: " + returController.getLastError(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnProsesReturActionPerformed

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCariTrx;
    private javax.swing.JButton btnProsesRetur;
    private javax.swing.JButton btnTutup;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblAlasan;
    private javax.swing.JLabel lblInfoTrx;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKodeTrx;
    private javax.swing.JLabel lblQty;
    private javax.swing.JLabel lblRiwayat;
    private javax.swing.JSpinner spnQtyRetur;
    private javax.swing.JTable tblDetailTrx;
    private javax.swing.JTable tblRiwayatRetur;
    private javax.swing.JTextField txtAlasan;
    private javax.swing.JTextField txtKodeTrx;
    // End of variables declaration//GEN-END:variables
}

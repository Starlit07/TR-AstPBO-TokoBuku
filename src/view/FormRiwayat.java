package view;

import controller.DetailTransaksiController;
import controller.PembayaranController;
import controller.TransaksiController;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.DetailTransaksi;
import model.Pembayaran;
import model.Transaksi;

public class FormRiwayat extends javax.swing.JFrame {

    private final TransaksiController trxController = new TransaksiController();
    private final DetailTransaksiController detailController = new DetailTransaksiController();
    private final PembayaranController pembayaranController = new PembayaranController();
    private final DecimalFormat df = new DecimalFormat("#,##0");
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    private List<Transaksi> trxList = new ArrayList<>();

    public FormRiwayat() {
        initComponents();
        setLocationRelativeTo(null);
        tblTrx.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblTrx.setRowHeight(24);
        tblDetail.setRowHeight(24);
        tblTrx.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedDetail();
            }
        });
        refreshData();
    }

    public final void refreshData() {
        loadTransaksi(txtCari.getText().trim());
    }

    private void loadTransaksi(String keyword) {
        trxList = trxController.cariTransaksi(keyword);
        DefaultTableModel trxModel = (DefaultTableModel) tblTrx.getModel();
        DefaultTableModel detailModel = (DefaultTableModel) tblDetail.getModel();
        trxModel.setRowCount(0);
        detailModel.setRowCount(0);
        for (Transaksi t : trxList) {
            trxModel.addRow(new Object[]{
                t.getKodeTransaksi(),
                t.getTanggalTransaksi() != null ? sdf.format(t.getTanggalTransaksi()) : "-",
                t.getNamaKasir(),
                "Rp " + df.format(t.getSubtotal()),
                "Rp " + df.format(t.getDiskonNominal()),
                "Rp " + df.format(t.getTotalBayar()),
                t.getMetodePembayaran()
            });
        }
    }

    private void loadSelectedDetail() {
        int row = tblTrx.getSelectedRow();
        DefaultTableModel detailModel = (DefaultTableModel) tblDetail.getModel();
        detailModel.setRowCount(0);
        if (row < 0) return;
        Transaksi t = trxList.get(row);
        List<DetailTransaksi> details = detailController.getByTransaksiId(t.getIdTransaksi());
        for (DetailTransaksi d : details) {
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
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        btnLihatStruk = new javax.swing.JButton();
        lblDaftarTrx = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTrx = new javax.swing.JTable();
        lblDetailTrx = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDetail = new javax.swing.JTable();
        btnTutup = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Riwayat Transaksi");

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblJudul.setText("Riwayat Transaksi");

        lblCari.setText("Cari Kode / Kasir:");

        txtCari.addActionListener(this::txtCariActionPerformed);

        btnCari.setText("Cari");
        btnCari.addActionListener(this::btnCariActionPerformed);

        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(this::btnRefreshActionPerformed);

        btnLihatStruk.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLihatStruk.setText("Lihat Struk");
        btnLihatStruk.addActionListener(this::btnLihatStrukActionPerformed);

        lblDaftarTrx.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblDaftarTrx.setText("Daftar Transaksi");

        tblTrx.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode Transaksi", "Tanggal", "Kasir", "Subtotal", "Diskon", "Total Bayar", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblTrx);

        lblDetailTrx.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblDetailTrx.setText("Detail Item Transaksi");

        tblDetail.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode Barang", "Nama Barang", "Harga Satuan", "Jumlah", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(tblDetail);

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
                    .addComponent(lblDaftarTrx, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
                    .addComponent(lblDetailTrx, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCari)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCari)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRefresh)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLihatStruk)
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
                    .addComponent(lblCari)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari)
                    .addComponent(btnRefresh)
                    .addComponent(btnLihatStruk))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDaftarTrx)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblDetailTrx)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTutup)
                .addGap(16, 16, 16))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        loadTransaksi(txtCari.getText().trim());
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        loadTransaksi(txtCari.getText().trim());
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        txtCari.setText("");
        loadTransaksi("");
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnLihatStrukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLihatStrukActionPerformed
        int row = tblTrx.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih transaksi dari tabel terlebih dahulu.");
            return;
        }
        Transaksi t = trxList.get(row);
        List<DetailTransaksi> details = detailController.getByTransaksiId(t.getIdTransaksi());
        Pembayaran p = pembayaranController.getByTransaksiId(t.getIdTransaksi());
        new FormStruk(t, details, p).setVisible(true);
    }//GEN-LAST:event_btnLihatStrukActionPerformed

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnLihatStruk;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnTutup;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblDaftarTrx;
    private javax.swing.JLabel lblDetailTrx;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JTable tblDetail;
    private javax.swing.JTable tblTrx;
    private javax.swing.JTextField txtCari;
    // End of variables declaration//GEN-END:variables
}

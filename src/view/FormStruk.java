package view;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import model.DetailTransaksi;
import model.Pembayaran;
import model.Transaksi;

public class FormStruk extends javax.swing.JFrame {

    private final DecimalFormat df = new DecimalFormat("#,##0");

    public FormStruk() {
        initComponents();
        setLocationRelativeTo(null);
    }

    public FormStruk(Transaksi trx, List<DetailTransaksi> details, Pembayaran pembayaran) {
        initComponents();
        setTitle("Struk Pembelian - " + trx.getKodeTransaksi());
        setLocationRelativeTo(null);
        txtStruk.setText(buildStrukText(trx, details, pembayaran));
        txtStruk.setCaretPosition(0);
    }

    private String buildStrukText(Transaksi trx, List<DetailTransaksi> details, Pembayaran pembayaran) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String tgl = trx.getTanggalTransaksi() != null ? sdf.format(trx.getTanggalTransaksi()) : "-";
        String kasir = trx.getNamaKasir() != null ? trx.getNamaKasir() : "Kasir";

        StringBuilder sb = new StringBuilder();

        // Bagian Header Toko
        sb.append("==========================================\n");
        sb.append("       TOKO BUKU & ALAT TULIS\n");
        sb.append("           JENDELA DUNIA\n");
        sb.append("==========================================\n");
        sb.append("\n");

        // Bagian Informasi Transaksi
        sb.append(String.format("No. Trx : %s\n", trx.getKodeTransaksi()));
        sb.append(String.format("Tanggal : %s\n", tgl));
        sb.append(String.format("Kasir   : %s\n", kasir));
        sb.append("\n");

        // Bagian Daftar Item Belanja
        sb.append("------------------------------------------\n");
        for (DetailTransaksi d : details) {
            String nama = d.getNamaBarang() != null ? d.getNamaBarang() : ("Barang #" + d.getIdBarang());
            if (nama.length() > 38) {
                nama = nama.substring(0, 38);
            }
            sb.append(nama).append("\n");
            sb.append(String.format("  %dx Rp %s %18s\n",
                    d.getJumlah(),
                    df.format(d.getHargaSatuan()),
                    "Rp " + df.format(d.getSubTotal())));
        }
        sb.append("------------------------------------------\n");
        sb.append("\n");

        // Bagian Ringkasan Total & Diskon
        sb.append(String.format("%-18s %23s\n", "Subtotal", "Rp " + df.format(trx.getSubtotal())));
        if (trx.getDiskonNominal() > 0) {
            sb.append(String.format("%-18s %23s\n",
                    String.format("Diskon (%.1f%%)", trx.getDiskonPersen()),
                    "-Rp " + df.format(trx.getDiskonNominal())));
        }
        sb.append(String.format("%-18s %23s\n", "TOTAL BAYAR", "Rp " + df.format(trx.getTotalBayar())));
        sb.append("\n");

        // Bagian Pembayaran
        sb.append("------------------------------------------\n");
        if (pembayaran != null) {
            sb.append(String.format("%-18s %23s\n", "Metode", pembayaran.getMetodePembayaran()));
            sb.append(String.format("%-18s %23s\n", "Dibayar", "Rp " + df.format(pembayaran.getJumlahBayar())));
            sb.append(String.format("%-18s %23s\n", "Kembalian", "Rp " + df.format(pembayaran.getKembalian())));
        }
        sb.append("==========================================\n");
        sb.append("\n");

        // Bagian Footer
        sb.append("    Terima kasih telah berbelanja di\n");
        sb.append("            JENDELA DUNIA!\n");
        sb.append("   Barang yang sudah dibeli dapat\n");
        sb.append("    diretur dengan membawa struk ini.\n");
        sb.append("==========================================\n");

        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblJudul = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtStruk = new javax.swing.JTextArea();
        btnTutup = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Struk Pembelian");

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblJudul.setText("Struk Pembelian");

        txtStruk.setEditable(false);
        txtStruk.setColumns(20);
        txtStruk.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        txtStruk.setRows(5);
        jScrollPane1.setViewportView(txtStruk);

        btnTutup.setText("Tutup");
        btnTutup.addActionListener(this::btnTutupActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblJudul, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 408, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnTutup, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTutup)
                .addGap(14, 14, 14))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnTutup;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JTextArea txtStruk;
    // End of variables declaration//GEN-END:variables
}

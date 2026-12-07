/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_toko_komputer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class DashboardController {

    private TokoKomputer toko;
    private Runnable onLogoutCallback;
    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML private Label lblJudulToko;
    @FXML private Label lblPetugasAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    @FXML private ToggleGroup tgJenisUnit;
    @FXML private RadioButton rbLaptop;
    @FXML private RadioButton rbPCDesktop;

    @FXML private TextField tfNama;
    @FXML private Label lblErrorNama;
    @FXML private TextField tfProcessor;
    @FXML private Label lblErrorProcessor;
    @FXML private TextField tfGpu;
    @FXML private Label lblErrorGpu;
    @FXML private ComboBox<String> cbKategori;
    @FXML private Label lblErrorKategori;
    @FXML private TextField tfRam;
    @FXML private Label lblErrorRam;
    @FXML private TextField tfSsd;
    @FXML private Label lblErrorSsd;
    @FXML private TextField tfHarga;
    @FXML private Label lblErrorHarga;
    @FXML private DatePicker dpTanggalMasuk;
    @FXML private Label lblErrorTanggal;
    @FXML private Label lblKhusus;
    @FXML private TextField tfKhusus;
    @FXML private Label lblErrorKhusus;
    @FXML private TextArea taCatatan;
    @FXML private CheckBox chkSiapJual;

    @FXML private TextField tfCariUnit;
    @FXML private ListView<String> lvUnit;

    @FXML private TextField tfIdPelanggan;
    @FXML private Label lblErrorIdPelanggan;
    @FXML private TextField tfNamaPelanggan;
    @FXML private Label lblErrorNamaPelanggan;
    @FXML private TextField tfEmail;
    @FXML private Label lblErrorEmail;
    @FXML private CheckBox chkSetuju;
    @FXML private Label lblErrorSetuju;
    @FXML private ListView<String> lvPelanggan;

    @FXML
    public void initialize() {
        cbKategori.getItems().addAll("Gaming", "Workstation", "Office", "Ultrabook", "Umum");
        dpTanggalMasuk.setValue(LocalDate.now());
    }

    public void initData(TokoKomputer toko, String namaOperator, Runnable onLogout) {
        this.toko = toko;
        this.onLogoutCallback = onLogout;

        lblJudulToko.setText(toko.getNamaToko().toUpperCase());
        lblPetugasAktif.setText("Operator: " + namaOperator);
        refreshSemuaTampilan();
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        if (rbLaptop.isSelected()) {
            lblKhusus.setText("Baterai (mAh):");
            tfKhusus.setPromptText("Contoh: 4500 (Enter)");
        } else {
            lblKhusus.setText("Tipe Casing:");
            tfKhusus.setPromptText("Contoh: ATX Mid Tower");
        }
        lblErrorKhusus.setText("");
        tfKhusus.setStyle("");
    }

    @FXML
    private void handleAksiUnit(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahUnit".equals(sumber.getId())) {
            prosesTambahUnit();
        } else if ("btnResetUnit".equals(sumber.getId())) {
            resetFormUnit();
            lblStatusBar.setText("Form unit dibersihkan.");
        }
    }

    @FXML
    private void handleKeyFormUnit(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahUnit();
        }
    }

    private void prosesTambahUnit() {
        bersihkanErrorUnit();
        boolean isValid = true;

        String nama = tfNama.getText().trim();
        String processor = tfProcessor.getText().trim();
        String gpu = tfGpu.getText().trim();
        String kategori = cbKategori.getValue();
        String teksRam = tfRam.getText().trim();
        String teksSsd = tfSsd.getText().trim();
        String teksHarga = tfHarga.getText().trim();
        LocalDate tanggalMasuk = dpTanggalMasuk.getValue();
        String teksKhusus = tfKhusus.getText().trim();

        if (nama.isEmpty()) {
            setErrorField(tfNama, lblErrorNama, "Nama unit wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNama, lblErrorNama, "Nama minimal 3 karakter.");
            isValid = false;
        }

        if (processor.isEmpty()) {
            setErrorField(tfProcessor, lblErrorProcessor, "Processor wajib diisi.");
            isValid = false;
        }

        if (gpu.isEmpty()) {
            setErrorField(tfGpu, lblErrorGpu, "Kartu grafis wajib diisi.");
            isValid = false;
        }

        if (kategori == null) {
            cbKategori.setStyle("-fx-border-color: #dc2626;");
            lblErrorKategori.setText("Pilih salah satu kategori.");
            isValid = false;
        }

        if (teksRam.isEmpty()) {
            setErrorField(tfRam, lblErrorRam, "RAM wajib diisi.");
            isValid = false;
        }

        if (teksSsd.isEmpty()) {
            setErrorField(tfSsd, lblErrorSsd, "SSD wajib diisi.");
            isValid = false;
        }

        if (teksHarga.isEmpty()) {
            setErrorField(tfHarga, lblErrorHarga, "Harga wajib diisi.");
            isValid = false;
        }

        if (tanggalMasuk == null) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal masuk wajib dipilih.");
            isValid = false;
        } else if (tanggalMasuk.isAfter(LocalDate.now())) {
            dpTanggalMasuk.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal tidak boleh melebihi hari ini.");
            isValid = false;
        }

        if (teksKhusus.isEmpty()) {
            setErrorField(tfKhusus, lblErrorKhusus, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Unit Belum Lengkap",
                    "Periksa kolom bertanda merah sebelum menyimpan.");
            return;
        }

        try {
            int ram = Integer.parseInt(teksRam);
            int ssd = Integer.parseInt(teksSsd);
            double harga = Double.parseDouble(teksHarga);

            Komputer unitBaru;
            if (rbLaptop.isSelected()) {
                int baterai = Integer.parseInt(teksKhusus);
                unitBaru = new Laptop(nama, processor, gpu, ram, ssd, harga, baterai);
            } else {
                unitBaru = new PCDesktop(nama, processor, gpu, ram, ssd, harga, teksKhusus);
            }

            unitBaru.setKategori(kategori);
            unitBaru.setTanggalMasuk(tanggalMasuk);
            unitBaru.setCatatan(taCatatan.getText().trim());
            unitBaru.setSiapJual(chkSiapJual.isSelected());

            toko.tambahKomputer(unitBaru);
            resetFormUnit();
            refreshSemuaTampilan();

            lblStatusBar.setText("Unit \"" + nama + "\" ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Unit berhasil ditambahkan ke " + toko.getNamaToko() + ".");
        } catch (NumberFormatException e) {
            setErrorField(tfHarga, lblErrorHarga, "Pastikan RAM, SSD, harga, dan baterai berupa angka.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "RAM, SSD, harga, dan kapasitas baterai harus berupa angka.");
        } catch (IllegalArgumentException e) {
            setErrorField(tfHarga, lblErrorHarga, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Nilai di Luar Rentang", e.getMessage());
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Menambahkan Unit", e.getMessage());
        }
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListUnit(tfCariUnit.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariUnit.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarUnit(MouseEvent event) {
        int idxList = lvUnit.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) return;

        Komputer terpilih = toko.getKomputer(indeksTampil.get(idxList));

        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Unit",
                    terpilih.getNama(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f).",
                    terpilih.getNama(), event.getX(), event.getY()));
        }
    }

    @FXML
    private void handleCariExact(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Unit (Exact)", "Pencarian Nama Tepat",
                "Masukkan nama lengkap unit:", "");

        hasil.ifPresent(kata -> {
            if (kata.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong",
                        "Nama pencarian tidak boleh kosong.");
                return;
            }
            try {
                Komputer ditemukan = toko.cariKomputerObjek(kata);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Unit Ditemukan",
                        ditemukan.getNama(), ditemukan.getDetailLengkap());
            } catch (ProdukTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }

    @FXML
    private void handleUpgradeRam(ActionEvent event) {
        try {
            int idxList = lvUnit.getSelectionModel().getSelectedIndex();
            if (idxList < 0) {
                throw new NullPointerException("Pilih satu unit pada daftar sebelum upgrade RAM.");
            }
            Komputer terpilih = toko.getKomputer(indeksTampil.get(idxList));

            if (!(terpilih instanceof DapatDiupgrade)) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Didukung",
                        "\"" + terpilih.getNama() + "\" tidak mendukung upgrade RAM.");
                return;
            }

            List<Integer> opsiRam = List.of(8, 16, 32);
            Optional<Integer> pilihan = DialogHelper.tampilkanPilihan(
                    "Upgrade RAM", "Unit: " + terpilih.getNama(),
                    "Tambah kapasitas RAM (GB):", 8, opsiRam);

            pilihan.ifPresent(tambah -> {
                ((DapatDiupgrade) terpilih).upgradeRAM(tambah);
                refreshSemuaTampilan();
                lblStatusBar.setText("RAM \"" + terpilih.getNama() + "\" ditambah +" + tambah + " GB.");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Upgrade Berhasil",
                        "RAM " + terpilih.getNama() + " sekarang " + terpilih.getRam() + " GB.");
            });
        } catch (NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan", e.getMessage());
        }
    }

    @FXML
    private void handleHapusUnit(ActionEvent event) {
        int idxList = lvUnit.getSelectionModel().getSelectedIndex();
        if (idxList < 0) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih unit yang ingin dihapus terlebih dahulu.");
            return;
        }

        int idxAsli = indeksTampil.get(idxList);
        Komputer target = toko.getKomputer(idxAsli);

        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Unit: " + target.getNama(),
                "Yakin menghapus unit ini secara permanen?");

        if (setuju) {
            toko.hapusKomputer(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Unit \"" + target.getNama() + "\" dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus", "Data unit berhasil dihapus.");
        }
    }

    @FXML
    private void handleAksiPelanggan(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetPelanggan".equals(sumber.getId())) {
            resetFormPelanggan();
            return;
        }

        bersihkanErrorPelanggan();
        boolean isValid = true;

        String id = tfIdPelanggan.getText().trim().toUpperCase();
        String nama = tfNamaPelanggan.getText().trim();
        String email = tfEmail.getText().trim();

        if (id.isEmpty()) {
            setErrorField(tfIdPelanggan, lblErrorIdPelanggan, "ID pelanggan wajib diisi.");
            isValid = false;
        } else if (!id.matches("^P\\d{2,4}$")) {
            setErrorField(tfIdPelanggan, lblErrorIdPelanggan, "Format harus P diikuti 2-4 digit (mis. P03).");
            isValid = false;
        } else if (toko.isIdPelangganTerdaftar(id)) {
            setErrorField(tfIdPelanggan, lblErrorIdPelanggan, "ID " + id + " sudah terdaftar.");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaPelanggan, lblErrorNamaPelanggan, "Nama lengkap wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaPelanggan, lblErrorNamaPelanggan, "Nama minimal 3 karakter.");
            isValid = false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            setErrorField(tfEmail, lblErrorEmail, "Format email tidak valid (cth: nama@domain.com).");
            isValid = false;
        }

        if (!chkSetuju.isSelected()) {
            lblErrorSetuju.setText("Wajib menyetujui ketentuan garansi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Pelanggan Gagal",
                    "Periksa kembali ID, nama, email, dan persetujuan.");
            return;
        }

        toko.tambahPelanggan(new Pelanggan(id, nama, email));
        resetFormPelanggan();
        refreshSemuaTampilan();
        lblStatusBar.setText("Pelanggan baru terdaftar: " + nama + " (" + id + ").");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                "Pelanggan " + nama + " berhasil disimpan ke HashMap.");
    }

    @FXML
    private void handleUbahNamaToko(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Toko", "Pembaruan Identitas Toko",
                "Masukkan nama toko baru:", toko.getNamaToko());

        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama toko minimal 3 karakter.");
            } else {
                toko.setNamaToko(namaBaru.trim());
                lblJudulToko.setText(toko.getNamaToko().toUpperCase());
                lblStatusBar.setText("Nama toko diubah menjadi: " + namaBaru.trim());
            }
        });
    }

    @FXML
    public void handleSimpanData() {
        toko.simpanDataKeFile();
        lblStatusBar.setText("Data disimpan ke data_toko.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                "Seluruh data unit dan pelanggan telah diserialisasi ke data_toko.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data disimpan otomatis sebelum kembali ke Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            toko.simpanDataKeFile();
            onLogoutCallback.run();
        }
    }

    private void refreshSemuaTampilan() {
        muatListUnit(tfCariUnit.getText());

        lvPelanggan.getItems().clear();
        for (Pelanggan p : toko.getDaftarPelangganList()) {
            lvPelanggan.getItems().add(p.getIdPelanggan() + " - " + p.getNama() + " (" + p.getEmail() + ")");
        }

        lblStatistik.setText("Unit: " + toko.getJumlahKomputer() + " | Pelanggan: " + toko.getJumlahPelanggan());
    }

    private void muatListUnit(String filter) {
        lvUnit.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<Komputer> semua = toko.getDaftarKomputer();

        for (int i = 0; i < semua.size(); i++) {
            Komputer k = semua.get(i);
            if (kunci.isEmpty() || k.getNama().toLowerCase().contains(kunci)) {
                lvUnit.getItems().add((indeksTampil.size() + 1) + ". " + k.getInfoTeks()
                        + " [" + k.getKategori() + "]");
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
        labelError.setText(pesan);
    }

    private void bersihkanErrorUnit() {
        tfNama.setStyle(""); lblErrorNama.setText("");
        tfProcessor.setStyle(""); lblErrorProcessor.setText("");
        tfGpu.setStyle(""); lblErrorGpu.setText("");
        cbKategori.setStyle(""); lblErrorKategori.setText("");
        tfRam.setStyle(""); lblErrorRam.setText("");
        tfSsd.setStyle(""); lblErrorSsd.setText("");
        tfHarga.setStyle(""); lblErrorHarga.setText("");
        dpTanggalMasuk.setStyle(""); lblErrorTanggal.setText("");
        tfKhusus.setStyle(""); lblErrorKhusus.setText("");
    }

    private void resetFormUnit() {
        bersihkanErrorUnit();
        rbLaptop.setSelected(true);
        handlePilihJenis(null);
        tfNama.clear();
        tfProcessor.clear();
        tfGpu.clear();
        cbKategori.setValue(null);
        tfRam.clear();
        tfSsd.clear();
        tfHarga.clear();
        dpTanggalMasuk.setValue(LocalDate.now());
        tfKhusus.clear();
        taCatatan.clear();
        chkSiapJual.setSelected(true);
    }

    private void bersihkanErrorPelanggan() {
        tfIdPelanggan.setStyle(""); lblErrorIdPelanggan.setText("");
        tfNamaPelanggan.setStyle(""); lblErrorNamaPelanggan.setText("");
        tfEmail.setStyle(""); lblErrorEmail.setText("");
        lblErrorSetuju.setText("");
    }

    private void resetFormPelanggan() {
        bersihkanErrorPelanggan();
        tfIdPelanggan.clear();
        tfNamaPelanggan.clear();
        tfEmail.clear();
        chkSetuju.setSelected(false);
    }
}
package com.mycompany.sistem_toko_komputer;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Sistem_Toko_Komputer extends Application {

    private TokoKomputer toko;
    private Stage primaryStage;
    private Scene sceneLogin;
    private Scene sceneDashboard;

    private Label lblPetugasAktif;
    private Label lblStatistik;
    private Label lblStatusBar;
    private TextArea taDaftarKomputer;
    private TextField tfCari;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        toko = new TokoKomputer("Smart Computer Store Unila");
        toko.bukaToko();
        toko.muatDataDariFile();

        sceneLogin = buatSceneLogin();
        sceneDashboard = buatSceneDashboard();

        primaryStage.setTitle("Sistem Toko Komputer - Login");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> toko.simpanDataKeFile());

        primaryStage.show();
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(15);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #121218;");

        Label lblJudul = new Label("SISTEM TOKO KOMPUTER");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #f4f4f8;");
        Label lblSubjudul = new Label("Masuk dengan akun operator (admin / 1234)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #b4b4c4;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(10);
        gridForm.setAlignment(Pos.CENTER);

        Label lblUser = new Label("Username:");
        lblUser.setStyle("-fx-text-fill: #e8e8f0;");
        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);

        Label lblPass = new Label("Password:");
        lblPass.setStyle("-fx-text-fill: #e8e8f0;");
        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);

        gridForm.add(lblUser, 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblPass, 0, 1);
        gridForm.add(pfPassword, 1, 1);

        Label lblInfoLogin = new Label("Enter untuk masuk, ESC untuk bersihkan form.");
        lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #9b9bb0;");

        Button btnMasuk = new Button("Masuk");
        btnMasuk.setStyle("-fx-background-color: #7c3aed; -fx-text-fill: white; -fx-font-weight: bold;");
        btnMasuk.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #2a2a38; -fx-text-fill: #f4f4f8;");
        btnReset.setPrefWidth(100);

        HBox boxTombol = new HBox(10, btnMasuk, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblInfoLogin);
        Scene scene = new Scene(rootLogin, 420, 320);

        Runnable aksiLogin = () -> {
            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                lblPetugasAktif.setText("Operator: " + user);
                perbaruiTampilanKomputer();
                lblStatusBar.setText("Login berhasil sebagai " + user + ".");

                primaryStage.setTitle("Sistem Toko Komputer - Dashboard Inventaris");
                primaryStage.setScene(sceneDashboard);
                primaryStage.setResizable(true);
                primaryStage.setMinWidth(860);
                primaryStage.setMinHeight(560);
                primaryStage.setWidth(920);
                primaryStage.setHeight(600);
                primaryStage.centerOnScreen();

                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Enter untuk masuk, ESC untuk bersihkan form.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #9b9bb0;");
            } else {
                lblInfoLogin.setText("Login gagal. Gunakan admin dan 1234.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #f87171;");
            }
        };

        btnMasuk.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login dibersihkan.");
            lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #9b9bb0;");
        });

        btnMasuk.setOnMouseEntered(event ->
                btnMasuk.setStyle("-fx-background-color: #6d28d9; -fx-text-fill: white; -fx-font-weight: bold;"));
        btnMasuk.setOnMouseExited(event ->
                btnMasuk.setStyle("-fx-background-color: #7c3aed; -fx-text-fill: white; -fx-font-weight: bold;"));

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Shortcut ESC: form direset.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #c084fc;");
            }
        });

        return scene;
    }

    private Scene buatSceneDashboard() {
        BorderPane rootDashboard = new BorderPane();
        rootDashboard.setStyle("-fx-background-color: #16161f;");

        HBox navbar = new HBox(15);
        navbar.setPadding(new Insets(12, 20, 12, 20));
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #1e1b2e;");

        Label lblAppTitle = new Label("SISTEM TOKO KOMPUTER");
        lblAppTitle.setStyle("-fx-text-fill: #f4f4f8; -fx-font-size: 16px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        lblPetugasAktif = new Label("Operator: -");
        lblPetugasAktif.setStyle("-fx-text-fill: #d8b4fe; -fx-font-size: 13px;");

        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #dc2626; -fx-text-fill: white; -fx-font-weight: bold;");

        navbar.getChildren().addAll(lblAppTitle, spacer, lblPetugasAktif, btnLogout);
        rootDashboard.setTop(navbar);

        VBox sidebar = new VBox(12);
        sidebar.setPadding(new Insets(15));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #1c1c28; -fx-border-color: #2f2f42; -fx-border-width: 0 1 0 0;");

        Label lblPanel = new Label("RINGKASAN TOKO");
        lblPanel.setStyle("-fx-font-weight: bold; -fx-text-fill: #c084fc;");

        lblStatistik = new Label();
        lblStatistik.setWrapText(true);
        lblStatistik.setStyle("-fx-font-size: 12px; -fx-text-fill: #e8e8f0;");

        Button btnSimpanFile = new Button("Simpan Data (.dat)");
        btnSimpanFile.setMaxWidth(Double.MAX_VALUE);
        btnSimpanFile.setStyle("-fx-background-color: #7c3aed; -fx-text-fill: white; -fx-font-weight: bold;");

        Button btnRefresh = new Button("Muat Ulang Daftar");
        btnRefresh.setMaxWidth(Double.MAX_VALUE);
        btnRefresh.setStyle("-fx-background-color: #2a2a38; -fx-text-fill: #f4f4f8;");

        Label lblHint = new Label("Klik ganda daftar unit untuk menyegarkan tampilan.");
        lblHint.setWrapText(true);
        lblHint.setStyle("-fx-font-size: 11px; -fx-text-fill: #9b9bb0;");

        sidebar.getChildren().addAll(lblPanel, lblStatistik, btnSimpanFile, btnRefresh, lblHint);
        rootDashboard.setLeft(sidebar);

        VBox kontenUtama = new VBox(12);
        kontenUtama.setPadding(new Insets(16));

        Label lblFormHeader = new Label("Tambah Unit Komputer");
        lblFormHeader.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #f4f4f8;");

        GridPane gridUnit = new GridPane();
        gridUnit.setHgap(10);
        gridUnit.setVgap(8);

        ComboBox<String> cbJenis = new ComboBox<>();
        cbJenis.getItems().addAll("Laptop", "PC Desktop");
        cbJenis.setValue("Laptop");
        cbJenis.setPrefWidth(220);

        TextField tfNama = new TextField();
        tfNama.setPromptText("Contoh: Asus TUF A15");
        tfNama.setPrefWidth(220);

        TextField tfProcessor = new TextField();
        tfProcessor.setPromptText("Contoh: Core i5 Gen 12");
        tfProcessor.setPrefWidth(220);

        TextField tfGpu = new TextField();
        tfGpu.setPromptText("Contoh: RTX 3060");
        tfGpu.setPrefWidth(220);

        TextField tfRam = new TextField();
        tfRam.setPromptText("Contoh: 16");
        tfRam.setPrefWidth(220);

        TextField tfSsd = new TextField();
        tfSsd.setPromptText("Contoh: 512");
        tfSsd.setPrefWidth(220);

        TextField tfHarga = new TextField();
        tfHarga.setPromptText("Contoh: 12500000");
        tfHarga.setPrefWidth(220);

        Label lblKhusus = new Label("Kapasitas Baterai (mAh):");
        lblKhusus.setStyle("-fx-text-fill: #e8e8f0;");
        TextField tfKhusus = new TextField();
        tfKhusus.setPromptText("Contoh: 4500");
        tfKhusus.setPrefWidth(220);

        Button btnTambah = new Button("Tambah Unit");
        btnTambah.setStyle("-fx-background-color: #7c3aed; -fx-text-fill: white; -fx-font-weight: bold;");

        Label lblJenis = new Label("Jenis:");
        lblJenis.setStyle("-fx-text-fill: #e8e8f0;");
        Label lblNama = new Label("Nama/Merk:");
        lblNama.setStyle("-fx-text-fill: #e8e8f0;");
        Label lblProcessor = new Label("Processor:");
        lblProcessor.setStyle("-fx-text-fill: #e8e8f0;");
        Label lblGpu = new Label("Kartu Grafis:");
        lblGpu.setStyle("-fx-text-fill: #e8e8f0;");
        Label lblRam = new Label("RAM (GB):");
        lblRam.setStyle("-fx-text-fill: #e8e8f0;");
        Label lblSsd = new Label("SSD (GB):");
        lblSsd.setStyle("-fx-text-fill: #e8e8f0;");
        Label lblHarga = new Label("Harga (Rp):");
        lblHarga.setStyle("-fx-text-fill: #e8e8f0;");

        gridUnit.add(lblJenis, 0, 0);
        gridUnit.add(cbJenis, 1, 0);
        gridUnit.add(lblNama, 2, 0);
        gridUnit.add(tfNama, 3, 0);

        gridUnit.add(lblProcessor, 0, 1);
        gridUnit.add(tfProcessor, 1, 1);
        gridUnit.add(lblGpu, 2, 1);
        gridUnit.add(tfGpu, 3, 1);

        gridUnit.add(lblRam, 0, 2);
        gridUnit.add(tfRam, 1, 2);
        gridUnit.add(lblSsd, 2, 2);
        gridUnit.add(tfSsd, 3, 2);

        gridUnit.add(lblHarga, 0, 3);
        gridUnit.add(tfHarga, 1, 3);
        gridUnit.add(lblKhusus, 2, 3);
        gridUnit.add(tfKhusus, 3, 3);

        gridUnit.add(btnTambah, 3, 4);

        HBox barCari = new HBox(10);
        barCari.setAlignment(Pos.CENTER_LEFT);
        Label lblCari = new Label("Cari Unit:");
        lblCari.setStyle("-fx-text-fill: #e8e8f0;");
        tfCari = new TextField();
        tfCari.setPromptText("Ketik nama/merk untuk live search...");
        HBox.setHgrow(tfCari, Priority.ALWAYS);
        barCari.getChildren().addAll(lblCari, tfCari);

        taDaftarKomputer = new TextArea();
        taDaftarKomputer.setEditable(false);
        taDaftarKomputer.setPrefRowCount(9);
        taDaftarKomputer.setStyle("-fx-font-family: 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(taDaftarKomputer, Priority.ALWAYS);

        kontenUtama.getChildren().addAll(lblFormHeader, gridUnit, barCari, taDaftarKomputer);
        rootDashboard.setCenter(kontenUtama);

        HBox statusBar = new HBox();
        statusBar.setPadding(new Insets(8, 15, 8, 15));
        statusBar.setStyle("-fx-background-color: #1e1b2e; -fx-border-color: #2f2f42; -fx-border-width: 1 0 0 0;");
        lblStatusBar = new Label("Siap digunakan.");
        lblStatusBar.setStyle("-fx-font-size: 12px; -fx-text-fill: #e8e8f0;");
        statusBar.getChildren().add(lblStatusBar);
        rootDashboard.setBottom(statusBar);

        cbJenis.setOnAction(event -> {
            String jenis = cbJenis.getValue();
            if ("Laptop".equals(jenis)) {
                lblKhusus.setText("Kapasitas Baterai (mAh):");
                tfKhusus.setPromptText("Contoh: 4500");
            } else {
                lblKhusus.setText("Tipe Casing:");
                tfKhusus.setPromptText("Contoh: ATX Mid Tower");
            }
        });

        btnTambah.setOnAction(event -> {
            try {
                String jenis = cbJenis.getValue();
                String nama = tfNama.getText().trim();
                String processor = tfProcessor.getText().trim();
                String gpu = tfGpu.getText().trim();
                String khusus = tfKhusus.getText().trim();

                if (nama.isEmpty() || processor.isEmpty() || gpu.isEmpty() || khusus.isEmpty()) {
                    lblStatusBar.setText("Gagal: semua kolom teks wajib diisi.");
                    return;
                }

                int ram = Integer.parseInt(tfRam.getText().trim());
                int ssd = Integer.parseInt(tfSsd.getText().trim());
                double harga = Double.parseDouble(tfHarga.getText().trim());

                if ("Laptop".equals(jenis)) {
                    int baterai = Integer.parseInt(khusus);
                    toko.tambahKomputer(new Laptop(nama, processor, gpu, ram, ssd, harga, baterai));
                } else {
                    toko.tambahKomputer(new PCDesktop(nama, processor, gpu, ram, ssd, harga, khusus));
                }

                tfNama.clear();
                tfProcessor.clear();
                tfGpu.clear();
                tfRam.clear();
                tfSsd.clear();
                tfHarga.clear();
                tfKhusus.clear();
                perbaruiTampilanKomputer();
                lblStatusBar.setText("Unit \"" + nama + "\" ditambahkan.");
            } catch (NumberFormatException e) {
                lblStatusBar.setText("Error: RAM, SSD, harga, dan baterai harus angka.");
            } catch (Exception e) {
                lblStatusBar.setText("Error: " + e.getMessage());
            }
        });

        btnSimpanFile.setOnAction(event -> {
            toko.simpanDataKeFile();
            lblStatusBar.setText("Data disimpan ke data_toko.dat.");
        });

        btnRefresh.setOnAction(event -> {
            tfCari.clear();
            perbaruiTampilanKomputer();
            lblStatusBar.setText("Daftar unit dimuat ulang.");
        });

        btnLogout.setOnAction(event -> {
            toko.simpanDataKeFile();
            primaryStage.setTitle("Sistem Toko Komputer - Login");
            primaryStage.setScene(sceneLogin);
            primaryStage.setResizable(false);
            primaryStage.setMinWidth(420);
            primaryStage.setMinHeight(320);
            primaryStage.setWidth(420);
            primaryStage.setHeight(350);
            primaryStage.centerOnScreen();
        });

        tfCari.setOnKeyReleased(event -> {
            String kataKunci = tfCari.getText();
            taDaftarKomputer.setText(toko.cariKomputerLiveTeks(kataKunci));
            lblStatusBar.setText("Filter aktif: \"" + kataKunci + "\"");
        });

        btnTambah.setOnMouseEntered(event -> {
            btnTambah.setStyle("-fx-background-color: #6d28d9; -fx-text-fill: white; -fx-font-weight: bold;");
            lblStatusBar.setText("Klik untuk menambahkan unit ke inventaris.");
        });
        btnTambah.setOnMouseExited(event ->
                btnTambah.setStyle("-fx-background-color: #7c3aed; -fx-text-fill: white; -fx-font-weight: bold;"));

        taDaftarKomputer.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                tfCari.clear();
                perbaruiTampilanKomputer();
                lblStatusBar.setText("Klik ganda: daftar disegarkan.");
            }
        });

        return new Scene(rootDashboard, 920, 600);
    }

    private void perbaruiTampilanKomputer() {
        taDaftarKomputer.setText(toko.getSemuaKomputerTeks());
        lblStatistik.setText(
                "Toko: " + toko.getNamaToko() + "\n"
                + "Total Unit: " + toko.getJumlahKomputer() + "\n"
                + "Total Pelanggan: " + toko.getJumlahPelanggan()
        );
    }

    public static void main(String[] args) {
        launch(args);
    }
}
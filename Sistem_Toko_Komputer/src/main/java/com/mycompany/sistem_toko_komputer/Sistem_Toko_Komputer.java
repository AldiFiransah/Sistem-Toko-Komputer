package com.mycompany.sistem_toko_komputer;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Sistem_Toko_Komputer extends Application {

    private TokoKomputer toko;
    private Stage primaryStage;
    private Scene sceneLogin;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        toko = new TokoKomputer("Smart Computer Store Unila");
        toko.bukaToko();
        toko.muatDataDariFile();

        sceneLogin = buatSceneLogin();

        primaryStage.setTitle("Sistem Toko Komputer - Login");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            boolean simpanDanTutup = DialogHelper.tampilkanKonfirmasi(
                    "Tutup Aplikasi", "Keluar dari Sistem Toko Komputer",
                    "Simpan data ke data_toko.dat sebelum menutup jendela?");
            if (simpanDanTutup) {
                toko.simpanDataKeFile();
            } else {
                event.consume();
            }
        });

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

            if (user.isEmpty() || pass.isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Login",
                        "Username dan password wajib diisi.");
                return;
            }

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                tfUsername.clear();
                pfPassword.clear();
                bukaDashboardFXML(user);
            } else {
                lblInfoLogin.setText("Login gagal. Gunakan admin dan 1234.");
                lblInfoLogin.setStyle("-fx-font-size: 11px; -fx-text-fill: #f87171;");
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Login Gagal",
                        "Username atau password salah.");
            }
        };

        btnMasuk.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            lblInfoLogin.setText("Form login dibersihkan.");
        });

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                tfUsername.clear();
                pfPassword.clear();
                lblInfoLogin.setText("Shortcut ESC: form direset.");
            }
        });

        return scene;
    }

    private void bukaDashboardFXML(String operator) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    Sistem_Toko_Komputer.class.getResource("/com/mycompany/sistem_toko_komputer/DashboardView.fxml")
            );
            Scene sceneDashboard = new Scene(loader.load(), 980, 660);

            DashboardController controller = loader.getController();
            controller.initData(toko, operator, this::kembaliKeLogin);

            sceneDashboard.setOnKeyPressed(event -> {
                if (event.isControlDown() && event.getCode() == KeyCode.S) {
                    controller.handleSimpanData();
                }
            });

            primaryStage.setTitle("Sistem Toko Komputer - Dashboard FXML");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(900);
            primaryStage.setMinHeight(600);
            primaryStage.centerOnScreen();
        } catch (IOException | RuntimeException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat FXML",
                    "DashboardView.fxml gagal dimuat", e.getMessage());
        }
    }

    private void kembaliKeLogin() {
        primaryStage.setTitle("Sistem Toko Komputer - Login");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(320);
        primaryStage.setWidth(420);
        primaryStage.setHeight(350);
        primaryStage.centerOnScreen();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
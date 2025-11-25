package cine.controllers;

import cine.modelo.Cine;
import cine.modelo.Cliente;
import persistencia.PersistenciaDatos;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class LoginController {
    @FXML private TextField tfNombre, tfEmail;
    @FXML private PasswordField pfPassword;
    @FXML private Label lblMsg;

    private Cine cine;
    public void setCine(Cine cine){
        this.cine = cine;
    }

    @FXML
    private void handleRegister(){
        String nombre = tfNombre.getText().trim();
        String email = tfEmail.getText().trim();
        String pass = pfPassword.getText();

        if (nombre.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            lblMsg.setText("Complete todos los campos para registrarse.");
            return;
        }
        
        if (!email.toLowerCase().endsWith("@gmail.com")) {  
            lblMsg.setText("El email debe terminar en @gmail.com");
            return;
        }
        if (cine.buscarClientePorEmail(email) != null){
            lblMsg.setText("Email ya registrado.");
            return;
        }
        Cliente c = new Cliente(nombre, email, pass);
        cine.agregarCliente(c);
        lblMsg.setText("Registrado. Ahora inicie sesión.");
    }

    @FXML
    private void handleLogin(){
        String email = tfEmail.getText().trim();
        String pass = pfPassword.getText();
        Cliente c = cine.buscarClientePorEmail(email);
        if (c == null || !c.getPassword().equals(pass)) {
            lblMsg.setText("Credenciales incorrectas.");
            return;
        }
        
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cine/vista/Sala.fxml"));
            Parent root = loader.load();
            SalaController controller = loader.getController();
            controller.setCine(cine);
            controller.setCliente(c);

            Stage stage = (Stage) tfEmail.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (Exception ex) {
            ex.printStackTrace();
            lblMsg.setText("Error al abrir la sala.");
        }
    }
}

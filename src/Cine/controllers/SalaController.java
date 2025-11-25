package cine.controllers;

import cine.modelo.*;
import persistencia.PersistenciaDatos;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.geometry.Pos;


public class SalaController {
    @FXML private ComboBox<Sala> cbSalas;
    @FXML private Label lblPelicula, lblCliente, lblStatus;
    @FXML private GridPane gpButacas;

    private Cine cine;
    private Cliente cliente;
    private Sala salaSeleccionada;

    public void setCine(Cine cine){
        this.cine = cine;
        cbSalas.getItems().addAll(cine.getSalas());
    }

    public void setCliente(Cliente c){
        this.cliente = c;
        lblCliente.setText("Cliente: " + c.getNombre());
    }

    @FXML
    private void onSalaSelected(){
        salaSeleccionada = cbSalas.getValue();
        if (salaSeleccionada == null) return;
        lblPelicula.setText("Película: " + salaSeleccionada.getPelicula());
        dibujarButacas();
    }

    private void dibujarButacas(){
        gpButacas.getChildren().clear();
        Butaca[][] butacas = salaSeleccionada.getButacas();
        for (int f=0; f<salaSeleccionada.filas(); f++){
            for (int c=0; c<salaSeleccionada.columnas(); c++){
                Butaca b = butacas[f][c];
                Button btn = new Button(b.getFila() + "-" + b.getNumero());
                btn.setMinSize(50, 30);
                if (b.isOcupada()){
                    
                    Entrada e = cine.buscarEntradaPorSalaYButaca(salaSeleccionada, b);
                    if (e != null && e.getCliente() != null && e.getCliente().equals(cliente)) {
                        
                        btn.setStyle("-fx-background-color: #85C1FF;"); 
                        btn.setOnAction(evt -> cancelarButaca(e, btn));
                    } else {
                        
                        btn.setDisable(true);
                        btn.setStyle("-fx-background-color: #ff4d4d;");
                    }
                } else {
                    
                    btn.setStyle("-fx-background-color: #80ff80;");
                    btn.setOnAction(e -> comprarButaca(b, btn));
                }
                gpButacas.add(btn, c, f); 
            }
        }
        
        gpButacas.setAlignment(Pos.CENTER);
        lblStatus.setText("Seleccione una butaca libre para comprar o una celeste para cancelar su compra.");
    }

    private void comprarButaca(Butaca b, Button btn) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Deseás comprar la butaca " + b + "?",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);

        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {

                Entrada entrada = new Entrada(cliente, salaSeleccionada, b);
                cine.agregarEntrada(entrada);
                b.setOcupada(true);

                
                try {
                    PersistenciaDatos.guardar(cine);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                lblStatus.setText("Butaca comprada: " + b);
                
                dibujarButacas();
            }
        });
    }

    @FXML
    private void handleGuardarSalir(){
        try {
            PersistenciaDatos.guardar(cine);
            
            gpButacas.getScene().getWindow().hide();
        } catch (Exception ex){
            ex.printStackTrace();
            lblStatus.setText("Error al guardar: " + ex.getMessage());
        }
    }
    


    
    private void cancelarButaca(Entrada entrada, Button btn) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Deseás cancelar tu entrada para " + entrada.getButaca() + "?\nSe liberará la butaca.",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                boolean removed = cine.removerEntrada(entrada);
                if (removed) {
                    
                    try {
                        PersistenciaDatos.guardar(cine);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    
                    btn.setDisable(false);
                    btn.setStyle("-fx-background-color: #80ff80;"); // verde
                    
                    Butaca b = entrada.getButaca();
                    btn.setOnAction(e -> comprarButaca(b, btn));
                    lblStatus.setText("Entrada cancelada: " + entrada.getButaca());
                } else {
                    lblStatus.setText("No se pudo cancelar la entrada.");
                }
            }
        });
    }
}

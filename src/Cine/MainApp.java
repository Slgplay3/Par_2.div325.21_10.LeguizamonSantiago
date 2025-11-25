package cine;

import cine.modelo.Cine;
import cine.modelo.Sala;
import persistencia.PersistenciaDatos;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import cine.controllers.LoginController; 

public class MainApp extends Application {
    private Cine cine;

    @Override
    public void start(Stage primaryStage) throws Exception {
        
        try {
            Cine cargado = PersistenciaDatos.cargar();
            if (cargado != null) cine = cargado;
            else cine = crearCineDemo();
        } catch (Exception ex) {
            ex.printStackTrace();
            cine = crearCineDemo();
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/cine/vista/Login.fxml"));
        Parent root = loader.load();
        
        LoginController ctrl = loader.getController();
        ctrl.setCine(cine);

        primaryStage.setTitle("Cine - Parcial");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    private Cine crearCineDemo(){
        Cine c = new Cine();
        c.agregarSala(new Sala(1, "Matrix", 5, 8));
        c.agregarSala(new Sala(2, "Inception", 6, 9));
        return c;
    }

    @Override
    public void stop() throws Exception {
        
        try {
            PersistenciaDatos.guardar(cine);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        super.stop();
    }

    public static void main(String[] args){
        launch(args);
    }
}

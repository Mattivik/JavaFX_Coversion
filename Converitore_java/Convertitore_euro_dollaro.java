import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.layout.FlowPane;
public class Convertitore extends Application{
    public void start(Stage stage){
        TextField euro = new TextField();
        TextField Dollar = new TextField();
        Button btnE = new Button("da Euro");
        Button btnD = new Button("a Dollaro");
        FlowPane flow=new FlowPane();
        flow.setHgap(10);
        flow.setVgap(10);
        flow.getChildren().add(euro);
        flow.getChildren().add(btnD);
        flow.getChildren().add(Dollar);
        flow.getChildren().add(btnE);
        Scene scene = new Scene(flow, 300, 200);
        stage.setTitle("Esempio FlowPane");
        stage.setScene(scene);
        stage.show();
        btnE.setOnAction(e->euro.setText(""+Integer.parseInt(Dollar.getText())*0.86));
        btnD.setOnAction(e->Dollar.setText(""+Integer.parseInt(euro.getText())*1.17));
    }
    public static void main(String[] args) {
        launch();
    }
}
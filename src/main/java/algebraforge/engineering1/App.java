package algebraforge.engineering1;

import algebraforge.engineering1.main.MainController;
import devtoolsfx.gui.GUI;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        MainController main = new MainController();

        Scene scene = new Scene(main.getView(), 320, 240);
        scene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("application.css")).toExternalForm());

        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();

        //GUI.openToolStage(stage, getHostServices());
    }

    public static void main(String[] args) {
        launch();
    }
}
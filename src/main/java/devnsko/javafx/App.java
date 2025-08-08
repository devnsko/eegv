package devnsko.javafx;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    private static ArrayList<Rectangle> cubes = new ArrayList<>();
    final Group root = new Group();

    final ArrayList<String> cubeLabels = new ArrayList<>();

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(root, 640, 480);

        stage.setTitle("EEG Visualization");

        // Load data from CSV
        List<RowData> rowDataList = ParseData.parseRowData("data/auditory-evoked-potential-eeg-biometric-dataset-1.0.0/Filtered_Data/s01_ex01_s01.csv");
        if (rowDataList.isEmpty()) {
            System.err.println("No data found in the CSV file.");
            return;
        }
        SignalEnum[] signalLocations = rowDataList.get(0).getSignalLocations();
        for (SignalEnum signal : signalLocations) {
            cubeLabels.add(signal.name());
        }
        
        for (int i = 1; i <= cubeLabels.size(); i++) {
            Rectangle cube = new Rectangle(50, 50);
            cube.setX(10 + (i - 1) * 60);
            cube.setY(200);
            cube.setArcWidth(10);
            cube.setArcHeight(10);
            cube.setStyle("-fx-fill: lightblue; -fx-stroke: black; -fx-stroke-width: 2;");
            Text label = new Text(cubeLabels.get(i - 1));
            label.setX(cube.getX() + 15);
            label.setY(cube.getY() + 30);
            label.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

            cubes.add(cube);

            root.getChildren().addAll(cube, label);
        }

        
        stage.setScene(scene);
        stage.show();

        for (RowData rowData : rowDataList) {
            cubes.forEach(cube -> {
                String value = rowData.getSignalValues()[cubes.indexOf(cube)];
                cube.setStyle("-fx-fill: " + value + "; -fx-stroke: black; -fx-stroke-width: 2;");
            });
            scene.getWindow().getScene().getRoot().requestLayout();
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        launch();
    }

}
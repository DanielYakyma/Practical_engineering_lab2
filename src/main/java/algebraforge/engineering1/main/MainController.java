package algebraforge.engineering1.main;

import algebraforge.engineering1.util.ProcessorData;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.chart.XYChart;
import javafx.scene.input.MouseEvent;

public class MainController {
    static ProcessorData numberProcessor = new ProcessorData("має бути числом") {

        @Override
        public Number process(String input) {
            return Double.parseDouble(input);
        }
    };

    static ProcessorData positiveProcessor = new ProcessorData("має бути додатнім числом") {
        @Override
        public Number process(String input) {
            double output = Double.parseDouble(input);

            if (output < 0)
                throw new RuntimeException();

            return output;
        }
    };

    static ProcessorData colorProcessor = new ProcessorData("має бути цілим числом у діапазоні [0, 255]") {
        @Override
        public Number process(String input) {
            int value = Integer.parseInt(input);

            if (value < 0 || value > 255)
                throw new RuntimeException();

            return value;
        }
    };

    public Parent getView() {
        return view;
    }


    private final View view;

    public MainController() {
        view = new View();


        view.getCreateButton().setOnMouseClicked(this::createGraph);
        view.getClearButton().setOnMouseClicked(this::clearGraph);
    }

    private void createGraph(MouseEvent e) {
        if (!view.isInputOk())
            return;

        XYChart.Series<Number, Number> series = new XYChart.Series<>();

        double rad = Math.toRadians(view.getAngle());
        double cos = Math.cos(rad);
        double sin = Math.sin(rad);

        double vy = view.getVelocity() * sin;
        double vx = view.getVelocity() * cos;

        double deltaT = 0;
        double currentY = 0;

        while (currentY >= 0 && deltaT < 10) {
            currentY = calculatePosition(view.getY(), vy, -view.getGravity(), deltaT);

            XYChart.Data<Number, Number> point = new XYChart.Data<>(
                    calculatePosition(view.getX(), vx, 0, deltaT),
                    currentY
            );

            deltaT += 0.1;

            Platform.runLater(() -> point.getNode().setStyle("-fx-background-color: rgb(" + view.getR() + "," + view.getG() + ", " + view.getB() + ");"));
            series.getData().add(point);
        }

        view.getScatterChart().getData().add(series);

        if (view.getGravity() <= 0) {
            clearExtraData();
            return;
        }

        double middleT = vy < 0 ? 0 : vy / view.getGravity();
        view.setTextHeight(calculatePosition(view.getY(), vy, -view.getGravity(), middleT));

        double D = Math.sqrt(vy * vy + 2 * view.getGravity() * view.getY());
        double fullT = (-vy - D) / -view.getGravity();

        view.setTextTime(fullT);
        view.setTextDistance(calculatePosition(view.getX(), vx, 0, fullT));
    }

    private double calculatePosition(double position, double velocity, double acceleration, double time) {
        return acceleration * time * time / 2d + velocity * time + position;
    }

    private void clearExtraData() {
        view.setTextDistance(Double.NaN);
        view.setTextTime(Double.NaN);
        view.setTextHeight(Double.NaN);
    }

    private void clearGraph(MouseEvent e) {
        clearExtraData();

        view.getScatterChart().getData().clear();
    }
}

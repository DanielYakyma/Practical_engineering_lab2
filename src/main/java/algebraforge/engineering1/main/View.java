package algebraforge.engineering1.main;

import algebraforge.engineering1.components.InputProcessor;
import algebraforge.engineering1.components.NormalText;
import algebraforge.engineering1.components.SecondaryButton;
import algebraforge.engineering1.util.Style;
import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.ScatterChart;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

import java.util.ArrayList;
import java.util.List;

import static algebraforge.engineering1.main.MainController.*;

class View extends HBox {
    private final NumberAxis xAxis = new NumberAxis();

    {
        xAxis.setLabel("X, м");
        xAxis.setAutoRanging(false);
        xAxis.setLowerBound(0);
        xAxis.setUpperBound(10);
        xAxis.setTickUnit(1);
        xAxis.setForceZeroInRange(false);
    }


    private final NumberAxis yAxis = new NumberAxis();

    {
        yAxis.setLabel("Y, м");
        yAxis.setAutoRanging(false);
        yAxis.setLowerBound(0);
        yAxis.setUpperBound(10);
        yAxis.setTickUnit(1);
        yAxis.setForceZeroInRange(false);
    }


    private final ScatterChart<Number, Number> scatterChart = new ScatterChart<>(xAxis, yAxis);

    {
        scatterChart.setTitle("Графік руху");
        scatterChart.setLegendVisible(false);

        Platform.runLater(() -> {
            scatterChart.setMaxWidth(scatterChart.getHeight());
            scatterChart.setMinWidth(scatterChart.getHeight());
        });
    }


    public Button getCreateButton() {
        return createButton;
    }

    private final SecondaryButton createButton = new SecondaryButton("Створити");


    public Button getClearButton() {
        return clearButton;
    }

    private final SecondaryButton clearButton = new SecondaryButton("Очистити");

    {
        GridPane.setHalignment(clearButton, HPos.RIGHT);
    }


    public ScatterChart<Number, Number> getScatterChart() {
        return scatterChart;
    }

    public boolean isInputOk() {
        return xInput.isOk() && yInput.isOk() && velocityInput.isOk() && gravityInput.isOk() && angleInput.isOk() &&
                RInput.isOk() && GInput.isOk() && BInput.isOk();
    }

    public double getX() {
        return xInput.getDoubleValue();
    }

    public double getY() {
        return yInput.getDoubleValue();
    }

    private final InputProcessor xInput = new InputProcessor(positiveProcessor);
    private final InputProcessor yInput = new InputProcessor(positiveProcessor);

    public double getVelocity() {
        return velocityInput.getDoubleValue();
    }

    public double getGravity() {
        return gravityInput.getDoubleValue();
    }

    public double getAngle() {
        return angleInput.getDoubleValue();
    }

    private final InputProcessor velocityInput = new InputProcessor(numberProcessor);
    private final InputProcessor gravityInput = new InputProcessor(numberProcessor);
    private final InputProcessor angleInput = new InputProcessor(numberProcessor);


    public int getR() {
        return RInput.getIntegerValue();
    }

    public int getG() {
        return GInput.getIntegerValue();
    }

    public int getB() {
        return BInput.getIntegerValue();
    }

    private final InputProcessor RInput = new InputProcessor(colorProcessor);
    private final InputProcessor GInput = new InputProcessor(colorProcessor);
    private final InputProcessor BInput = new InputProcessor(colorProcessor);


    private final Region filler = new Region();

    {
        GridPane.setVgrow(filler, Priority.ALWAYS);
    }

    private String formatDouble(String name, double input) {
        return Double.isNaN(input) ? name : String.format(name + " %.3f", input);
    }

    public void setTextTime(double time) {
        this.time.setText(formatDouble("Час польоту:", time));
    }

    public void setTextDistance(double distance) {
        this.distance.setText(formatDouble("Дальність польоту:", distance));
    }

    public void setTextHeight(double height) {
        this.height.setText(formatDouble("Найбільша висота:", height));
    }

    private final NormalText time = new NormalText("Час польоту: 0");
    private final NormalText distance = new NormalText("Дальність польоту: 0");
    private final NormalText height = new NormalText("Найбільша висота: 0");

    private final HBox extraData = new HBox();

    {
        Region region1 = new Region();
        Region region2 = new Region();
        HBox.setHgrow(region1, Priority.ALWAYS);
        HBox.setHgrow(region2, Priority.ALWAYS);

        extraData.getChildren().addAll(time, region1, distance, region2, height);
    }

    private final List<List<Node>> gridElements = new ArrayList<>(List.of(
            List.of(new NormalText("X:"), xInput),
            List.of(new NormalText("Y:"), yInput),
            List.of(new NormalText("Початкова швидкість:"), velocityInput),
            List.of(new NormalText("Прискорення падіння:"), gravityInput),
            List.of(new NormalText("Кут:"), angleInput),
            List.of(new NormalText("Колір траєкторії:")),
            List.of(new NormalText("R:"), RInput),
            List.of(new NormalText("G:"), GInput),
            List.of(new NormalText("B:"), BInput)
    ));


    private final GridPane controlPanel = new GridPane();

    {
        for (int i = 0; i < gridElements.size(); i++) {
            controlPanel.addRow(i, gridElements.get(i).toArray(new Node[0]));

            for (var element : gridElements.get(i)) {
                GridPane.setValignment(element, VPos.TOP);
            }
        }

        controlPanel.addRow(gridElements.size(), filler);
        controlPanel.add(extraData, 0, gridElements.size(), 2, 1);
        controlPanel.addRow(gridElements.size() + 1, createButton, clearButton);

        controlPanel.setPadding(new Insets(32));
        controlPanel.setVgap(16);
        controlPanel.setHgap(16);
    }

    public View() {
        setBackground(Style.pageBackground);

        HBox.setHgrow(scatterChart, Priority.ALWAYS);
        HBox.setHgrow(controlPanel, Priority.ALWAYS);

        getChildren().addAll(scatterChart, controlPanel);
    }
}

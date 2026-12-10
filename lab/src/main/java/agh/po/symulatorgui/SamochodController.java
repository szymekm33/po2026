package agh.po.symulatorgui;

import agh.po.symulator.Car;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {
    public ComboBox carComboBox;
    public TextField modelTextField;
    public TextField registrationTextField;
    public TextField weightTextField;
    public TextField speedTextField;
    public Button startButton;
    public Button stopButton;
    public TextField rpmTextField;
    public Button speedupButton;
    public Button speeddownButton;
    public TextField gearTextField;
    public Button gearupButton;
    public Button geardownButton;
    public TextField clutchTextField;
    public Button pressButton;
    public Button releaseButton;
    public Pane mapPane;
    public ImageView carImageView;

    private Car car = new Car(1000, "tdi", 5, 0, 0);

    @FXML
    private void onStartButton() {
        car.turnOn();
    }
    @FXML
    private void onStopButton() {
        car.turnOff();
    }
    @FXML
    private void onGearupButton() {
        car.gearUp();
    }
    @FXML
    private void onGearDownButton() {
        car.gearDown();
    }
    @FXML
    private void onSpeedUpButton() {
        car.engUp();
    }
    @FXML
    private void eonSpeedDownButton() {
        car.engDown();
    }
    @FXML
    private void onPressButton() {
        car.clutchPress();
    }
    @FXML
    private void onReleaseButton() {
        car.clutchRelease();
    }
    private void refresh() {
        clutchTextField.setText(String.valueOf(car.clutchState()));
    }





}

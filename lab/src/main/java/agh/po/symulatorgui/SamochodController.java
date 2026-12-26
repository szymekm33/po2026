package agh.po.symulatorgui;

import agh.po.symulator.CarListener;
import javafx.scene.control.Alert;
import agh.po.symulator.Car;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SamochodController implements CarListener {

    @Override
    public void update() {
        refresh();
    }



    @FXML private ComboBox<Car> carComboBox;
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;
    @FXML private Button driveButton;
    @FXML private Button deleteButton;
    @FXML private TextField rpmTextField;
    @FXML private Button speedupButton;
    @FXML private Button speeddownButton;
    @FXML private TextField gearTextField;
    @FXML private Button gearupButton;
    @FXML private Button geardownButton;
    @FXML private TextField clutchTextField;
    @FXML private Button pressButton;
    @FXML private Button releaseButton;
    @FXML private TextField engineModelTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField gearboxModelTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField clutchModelTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    private Car car;
    private ObservableList<Car> cars = FXCollections.observableArrayList();

    private void setActiveCar(Car newCar) {
        if (car != null) {
            car.removeListener(this);
        }
        car = newCar;
        if (car != null) {
            car.addListener(this);
        }
        refresh();
    }

    @FXML
    private void initialize() {
        cars.add(new Car("Golf V", "KNS1234",
                1600, 1000, "1.9 TDI", 5, 0, 0));
        cars.add(new Car("BMW E46", "KR5678",
                1500, 900, "2.0 Diesel", 6, 0, 0));

        carComboBox.setItems(cars);
        carComboBox.getSelectionModel().selectFirst();
        setActiveCar(carComboBox.getSelectionModel().getSelectedItem());

        carComboBox.setOnAction(event -> {
            setActiveCar(carComboBox.getSelectionModel().getSelectedItem());
            refresh();
        });
        refresh();
    }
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
        try {
            car.gearUp();
        } catch (Exception e) {
            showError(e.getMessage());
        }

    }
    @FXML
    private void onGearDownButton() {
        try {
            car.gearDown();
        } catch (Exception e) {
            showError(e.getMessage());
        }

    }
    @FXML
    private void onSpeedUpButton() {
        car.increaseEngineSpeed();
    }
    @FXML
    private void eonSpeedDownButton() {
        car.decreaseEngineSpeed();
    }
    @FXML
    private void onPressButton() {
        car.clutchPress();
    }
    @FXML
    private void onReleaseButton() {
        car.clutchRelease();
    }
    @FXML
    private void onDriveButton() {
        for (int i = 0; i < 5; i++) {
            car.driveTo(200, 150, 0.5);
        }

    }

    @FXML
    private void onDeleteButton() {
        cars.remove(car);
        if (cars.isEmpty()) {
            carComboBox.getSelectionModel().clearSelection();
            carComboBox.setValue(null);
        } else {
            carComboBox.getSelectionModel().selectFirst();
        }
        setActiveCar(carComboBox.getSelectionModel().getSelectedItem());

    }

    private void refresh() {
        boolean noCar = car == null;
        startButton.setDisable(noCar);
        stopButton.setDisable(noCar);
        speedupButton.setDisable(noCar);
        speeddownButton.setDisable(noCar);
        gearupButton.setDisable(noCar);
        geardownButton.setDisable(noCar);
        pressButton.setDisable(noCar);
        releaseButton.setDisable(noCar);
        driveButton.setDisable(noCar);
        deleteButton.setDisable(noCar);
        carImageView.setVisible(!noCar);

        if (noCar) {
            modelTextField.clear();
            registrationTextField.clear();
            weightTextField.clear();
            rpmTextField.clear();
            speedTextField.clear();
            gearTextField.clear();
            clutchTextField.clear();
            engineModelTextField.clear();
            engineWeightTextField.clear();
            enginePriceTextField.clear();
            gearboxModelTextField.clear();
            gearboxWeightTextField.clear();
            gearboxPriceTextField.clear();
            clutchModelTextField.clear();
            clutchWeightTextField.clear();
            clutchPriceTextField.clear();
            return;
        }

        modelTextField.setText(String.valueOf(car.getModel()));
        registrationTextField.setText(String.valueOf(car.getRegistration()));
        weightTextField.setText(String.valueOf(car.getWeight() ));
        rpmTextField.setText(String.valueOf(car.getEngine().getRpm()));
        speedTextField.setText(String.valueOf(car.getActualSpeed()));
        gearTextField.setText(String.valueOf(car.getGearbox().getCurrentGear()));
        clutchTextField.setText(String.valueOf(car.getClutch().getClutchState() ? "Wciśnięte" : "Zwolnione"));
        engineModelTextField.setText(car.getEngine().getModel());
        engineWeightTextField.setText(car.getEngine().getWeight() + " kg");
        enginePriceTextField.setText(car.getEngine().getPrice() + " zł");

        gearboxModelTextField.setText(car.getGearbox().getModel());
        gearboxWeightTextField.setText(car.getGearbox().getWeight() + " kg");
        gearboxPriceTextField.setText(car.getGearbox().getPrice() + " zł");

        clutchModelTextField.setText(car.getClutch().getModel());
        clutchWeightTextField.setText(car.getClutch().getWeight() + " kg");
        clutchPriceTextField.setText(car.getClutch().getPrice() + " zł");

        carImageView.setTranslateX(car.getPosition().getX());
        carImageView.setTranslateY(car.getPosition().getY());
    }
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText("Nie można zmienić biegu");
        alert.setContentText(message);
        alert.showAndWait();
    }






}

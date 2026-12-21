package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Car extends Thread {
    private volatile Position target;
    private final List<CarListener> listeners = new ArrayList<>();
    private String model;
    private String registration;
    private int weight;
    final Engine engine;
    final Gearbox gearbox;
    final Clutch clutch;
    final Position position;

    public Car(int speed, String engineModel, int count, double x, double y) {
        this("Unknown", "UNREGISTERED", 1000, speed, engineModel, count, x, y);
    }

    public Car(String model, String registration, int weight, int speed, String engineModel, int count, double x, double y) {
        this(model, registration, weight, new Engine(speed, engineModel), new Gearbox(count), new Clutch(), new Position(x, y));
    }

    public Car(String model, String registration, int weight, Engine e, Gearbox g, Clutch c, Position p) {
        if (e == null || g == null || c == null || p == null || model == null  || model.isBlank()|| registration == null || registration.isBlank() || weight <=0) {
            throw new IllegalArgumentException("Car requires all four components.");
        }
        engine = e;
        gearbox = g;
        clutch = c;
        position = p;
        gearbox.clutch = clutch;
        this.model = model;
        this.registration = registration;
        this.weight = weight;
        setDaemon(true);
        start();
    }
    public String getModel() {
        return model;
    }
    public String getRegistration() {
        return registration;
    }
    public int getWeight() {
        return weight;
    }
    public Engine getEngine() {
        return engine;
    }
    public Clutch getClutch() {
        return clutch;
    }
    public Gearbox getGearbox() {
        return gearbox;
    }
    public Position getPosition() {
        return position;
    }

    public void gearUp() throws Exception {
        gearbox.gearUp();
        notifyListeners();
    }
    public void gearDown() throws Exception {
        gearbox.gearDown();
        notifyListeners();
    }
    public void increaseEngineSpeed() {
        engine.increaseSpeed();
        notifyListeners();
    }
    public void decreaseEngineSpeed() {
        engine.decreaseSpeed();
        notifyListeners();
    }
    public void clutchPress() {
        clutch.press();
        notifyListeners();
    }
    public void clutchRelease() {
        clutch.release();
        notifyListeners();
    }


    public void turnOn() {
        engine.start();
        notifyListeners();
    }

    public void turnOff() {
        engine.stop();
        gearbox.resetGear();
        notifyListeners();
    }

    public double getActualSpeed() {
        if (clutch.getClutchState()) {
            return 0;
        }
        return engine.getRpm() * gearbox.getCurrentRatio();
    }

    public void addListener(CarListener l) {
        listeners.add(l);
    }

    public void removeListener(CarListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (CarListener l : listeners) {
            l.update();
        }
    }

    public void driveTo(double targetX, double targetY, double deltaT) {
        double speed = getActualSpeed();
        position.move(deltaT, speed, new Position(targetX, targetY));
        notifyListeners();
    }

    public void driveTo(Position newTarget) {
        this.target = newTarget;
    }

    @Override
    public void run() {
        double dt = 0.1;

        while (true) {
            Position destination = target;

            if (destination != null && !position.samePosition(destination)) {
                position.move(dt, getActualSpeed(), destination);
                notifyListeners();
            }

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    @Override
    public String toString() {
        return model + " (" + registration + ")";
    }




    public static void main(String[] args) throws Exception {
        Car car = new Car("golf", "KNS8473N",1617, 900, "1.9 TDI", 5, 0, 0);
        car.turnOn();
        car.clutch.press();
        car.gearbox.gearUp();
        car.clutch.release();
        car.engine.increaseSpeed();
        car.driveTo(new Position(30, 0));
        for (int i = 0; i < 10; i++) {
            System.out.println(car.getPosition().getPosition());
        }
    }

    public void displayStatus() {
        System.out.println(position.getPosition());
        System.out.println("current gear is: " + gearbox.currentGear);
        System.out.println("Engine: " + engine.getModel());
        System.out.println("Engine speed: " + engine.rpm);
        System.out.println("Clutch state: " + clutch.clutchState);
    }
}

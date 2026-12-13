package agh.po.symulator;

public class Car {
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
    }
    public void gearDown() throws Exception {
        gearbox.gearDown();
    }
    public void increaseEngineSpeed() {
        engine.increaseSpeed();
    }
    public void decreaseEngineSpeed() {
        engine.decreaseSpeed();
    }
    public void clutchPress() {
        clutch.press();
    }
    public void clutchRelease() {
        clutch.release();
    }


    public void turnOn() {
        engine.start();
    }

    public void turnOff() {
        engine.stop();
        gearbox.resetGear();
    }

    public double getActualSpeed() {
        if (clutch.getClutchState()) {
            return 0;
        }
        return engine.getRpm() * gearbox.getCurrentRatio();
    }

    public void driveTo(double targetX, double targetY, double deltaT) {
        double speed = getActualSpeed();
        position.move(deltaT, speed, new Position(targetX, targetY));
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

        System.out.println("Speed: " + car.getActualSpeed());
        car.driveTo(30, 0, 1);
        System.out.println(car.position.getPosition());
        car.turnOff();
    }

    public void displayStatus() {
        System.out.println(position.getPosition());
        System.out.println("current gear is: " + gearbox.currentGear);
        System.out.println("Engine: " + engine.getModel());
        System.out.println("Engine speed: " + engine.rpm);
        System.out.println("Clutch state: " + clutch.clutchState);
    }
}

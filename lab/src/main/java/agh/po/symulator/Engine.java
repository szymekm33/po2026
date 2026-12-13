package agh.po.symulator;

public class Engine extends Component {
    final int maxRpm = 5000;
    int rpm;
    final int defaultRpm;

    public Engine(int speed, String engineModel) {
    super( "producentx", engineModel, 150, 5000);
        if (speed < 1) {
            speed = 1;
        } else if (speed > maxRpm) {
            speed = maxRpm;
        }
        defaultRpm = speed;

    }

    public void start() {
        rpm = defaultRpm;
    }

    public void stop() {
        rpm = 0;
    }

    public void increaseSpeed() {
        if (rpm == 0) {
            return;
        }
        rpm += 100;
        if (rpm > maxRpm) {
            rpm = maxRpm;
        }
    }

    public void decreaseSpeed() {
        if (rpm == 0) {
            return;
        }
        rpm -= 100;
        if (rpm < defaultRpm) {
            rpm = defaultRpm;
        }
    }
    public int getRpm() {
        return rpm;
    }
}

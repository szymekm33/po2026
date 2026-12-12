package agh.po.symulator;

public class Gearbox extends Component {
    int currentGear;
    final int gearCount;
    Clutch clutch;
    final double[] ratios;

    public Gearbox(int count) {
        super("skrzynia", "skrzynia", 300, 5000);
        if (count <= 0) {
            throw new IllegalArgumentException("Gear count must be positive.");
        }
        gearCount = count;
        ratios = new double[count + 1]; // Index 0 is neutral and stays at 0.0.
        for (int i = 1; i <= count; i++) {
            ratios[i] = i * 0.01;
        }
    }

    public void gearUp() throws Exception {
        if (clutch == null || !clutch.getClutchState()) {
            throw new Exception("Najpierw wciśnij sprzęgło!");
        }

        if (currentGear < gearCount) {
            currentGear++;
        }
    }

    public void gearDown() throws Exception {
        if (clutch == null || !clutch.getClutchState()) {
            throw new Exception("Najpierw wciśnij sprzęgło!");
        }

        if (currentGear > 0) {
            currentGear--;
        }
    }

    public void resetGear() {
        currentGear = 0;
    }

    public double getCurrentRatio() {
        return ratios[currentGear];
    }
    public int getCurrentGear() {
        return currentGear;
    }
}

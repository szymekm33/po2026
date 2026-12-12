package agh.po.symulator;

public class Clutch extends Component {
    boolean clutchState;

    public void press() {
        clutchState = true;
    }

    public void release() {
        clutchState = false;
    }
    public boolean getClutchState() {
        return clutchState;
    }
    public Clutch() {
        super("sprzeglo", "dwumasa", 20, 800);
        this.clutchState = false;
    }

}

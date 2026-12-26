package symulator.symulacja;

import symulator.topologia.Lacze;

public class ZdarzenieZmianyLacza extends Zdarzenie{
    private final Lacze lacze;
    private  final boolean wlaczone;
    public ZdarzenieZmianyLacza(Lacze lacze, boolean wlaczone) {
        if (lacze == null ) {
            throw new IllegalArgumentException("Brak zdarzenia");
        }
        this.lacze = lacze;
        this.wlaczone = wlaczone;
    }
    @Override
    public void wykonaj(SilnikSymulacji silnik) {
        lacze.ustawStan(wlaczone);
    }

}

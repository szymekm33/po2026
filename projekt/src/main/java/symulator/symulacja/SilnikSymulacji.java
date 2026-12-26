package symulator.symulacja;

import symulator.topologia.Lacze;
import symulator.topologia.Topologia;

public class SilnikSymulacji {
    private TrybSymulacji tryb = TrybSymulacji.KROKOWY;
    private long czasSymulacjiMs;
    private long numerKolejny;
    private boolean uruchomiony;
    private Topologia topologia;
    private final KolejkaZdarzen kolejka = new KolejkaZdarzen();

    public SilnikSymulacji(Topologia topologia) {
        if (topologia == null) {
            throw new IllegalArgumentException("Brak topologii");
        }
        this.topologia = topologia;
        this.czasSymulacjiMs = 0;
        this.numerKolejny = 0;
        this.uruchomiony = false;
    }
    public void zaplanuj(Zdarzenie zdarzenie, long opoznienieMs) {
        if (zdarzenie == null || opoznienieMs <0)  {
            throw new IllegalArgumentException("Brak zdarzenia");
        }
        zdarzenie.ustawTermin(czasSymulacjiMs + opoznienieMs, numerKolejny);
        numerKolejny ++;
        kolejka.dodaj(zdarzenie);
    }
    public boolean wykonajKrok() {
        Zdarzenie najblizsze = kolejka.pobierzNajblizsze();
        if (najblizsze == null) {
            return false;
        }
        czasSymulacjiMs = najblizsze.getCzasMs();
        najblizsze.wykonaj(this);
        return true;
    }
    public long getCzasSymulacjiMs() {
        return czasSymulacjiMs;
    }
    public void wybierzTryb(TrybSymulacji tryb) {
        if (tryb == null) {
            throw new IllegalArgumentException("Brak trybu symulacji");
        }
        this.tryb = tryb;
    }
    public TrybSymulacji getTryb() {
        return tryb;
    }
    public void uruchom() {
        this.uruchomiony = true;
    }
    public void wstrzymaj() {
        this.uruchomiony = false;
    }
    public boolean getUruchomiony() {
        return uruchomiony;
    }
    public Topologia getTopologia() {
        return topologia;
    }
    public void zastapTopologie(Topologia topologia) {
        if (topologia == null) {
            throw new IllegalArgumentException("Brak topologii");
        }

        this.topologia = topologia;
        resetuj();
    }

    public  void resetuj() {
        this.kolejka.wyczysc();
        this.uruchomiony = false;
        this.czasSymulacjiMs = 0;
        this.numerKolejny = 0;
        for (Lacze l : topologia.getLacza()) {
            l.resetujStanTransmisji();
        }
    }

}
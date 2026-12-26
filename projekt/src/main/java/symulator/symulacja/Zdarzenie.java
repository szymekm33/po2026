package symulator.symulacja;

public abstract class Zdarzenie {
    private long czasMs;
    private long kolejnosc;




    public long getKolejnosc() {
        return kolejnosc;
    }
    void ustawTermin(long czasMs, long kolejnosc) {
        this.czasMs = czasMs;
        this.kolejnosc = kolejnosc;
    }

    public abstract void wykonaj(SilnikSymulacji silnik);
    public long getCzasMs() {
        return czasMs;
    }
}

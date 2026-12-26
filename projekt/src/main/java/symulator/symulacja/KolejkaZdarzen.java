package symulator.symulacja;

import java.util.PriorityQueue;

public class KolejkaZdarzen {
    private final PriorityQueue<Zdarzenie> kolejka;

    public KolejkaZdarzen() {
        kolejka = new PriorityQueue<>((a, b) -> {
            int wynik = Long.compare(a.getCzasMs(), b.getCzasMs());

            if (wynik != 0) {
                return wynik;
            }

            return Long.compare(a.getKolejnosc(), b.getKolejnosc());
        });
    }


    public void dodaj(Zdarzenie zdarzenie) {
        kolejka.add(zdarzenie);
    }

    public Zdarzenie pobierzNajblizsze() {
        return kolejka.poll();
    }

    public void wyczysc() {
        kolejka.clear();
    }

}
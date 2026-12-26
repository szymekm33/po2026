package symulator.topologia;

import symulator.transmisja.RamkaEthernet;

import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

public abstract class Urzadzenie {
    private final UUID id;
    private String nazwa;
    private boolean wlaczone;
    private double x;
    private double y;
    private final List<Interfejs> interfejsy = new ArrayList<>();

    protected Urzadzenie(UUID id, String nazwa, double x, double y) {
        if (id == null) {
            throw new IllegalArgumentException("Brak identyfikatora urzadzenia");
        }

        if (nazwa == null || nazwa.isBlank()) {
            throw new IllegalArgumentException("Niepoprawna nazwa urzadzenia");
        }

        this.id = id;
        this.nazwa = nazwa;
        this.wlaczone = true;
        this.x = x;
        this.y = y;
    }

    public UUID getId() {
        return id;
    }

    public String getNazwa() {
        return nazwa;
    }

    public boolean getWlaczone() {
        return wlaczone;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public List<Interfejs> getInterfejsy() {
        return List.copyOf(interfejsy);
    }

    public void setNazwa(String nazwa) {
        if (nazwa == null || nazwa.isBlank()) {
            throw new IllegalArgumentException("Niepoprawna nazwa urzadzenia");
        }

        this.nazwa = nazwa;
    }

    public void setWlaczone(boolean wlaczone) {
        this.wlaczone = wlaczone;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public void dodajInterfejs(Interfejs interfejs) {
        if (interfejs == null) {
            throw new IllegalArgumentException("Brak interfejsu");
        }

        for (Interfejs istniejacy : interfejsy) {
            if (istniejacy.getId().equals(interfejs.getId())) {
                throw new IllegalArgumentException("Interfejs juz istnieje");
            }
        }

        interfejsy.add(interfejs);
    }
   // public abstract void odbierzRamke(
     //       Interfejs port,
       //     RamkaEthernet ramka,
         //   SilnikSymulacji silnik
    //);
}
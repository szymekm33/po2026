package symulator.topologia;

import java.util.UUID;

public class Lacze {
    private final UUID id;
    private final Interfejs portA;
    private final Interfejs portB;
    private int przepustowoscMbps;
    private long opoznienieMs;
    private boolean wlaczone;
    private Integer kosztReczny;
    private long wersjaStanu;
    private long wolneOdMs;

    public Lacze(UUID id, Interfejs portA, Interfejs portB,
                 int przepustowoscMbps, long opoznienieMs) {

        if (id == null || portA == null || portB == null) {
            throw new IllegalArgumentException(
                    "Brak identyfikatora lub portu lacza"
            );
        }

        if (portA.getId().equals(portB.getId())) {
            throw new IllegalArgumentException(
                    "Lacze musi polaczyc dwa rozne porty"
            );
        }

        if (przepustowoscMbps <= 0) {
            throw new IllegalArgumentException(
                    "Przepustowosc musi byc dodatnia"
            );
        }

        if (opoznienieMs < 0) {
            throw new IllegalArgumentException(
                    "Opoznienie nie moze byc ujemne"
            );
        }

        this.id = id;
        this.portA = portA;
        this.portB = portB;
        this.przepustowoscMbps = przepustowoscMbps;
        this.opoznienieMs = opoznienieMs;
        this.wlaczone = true;
        this.kosztReczny = null;
        this.wersjaStanu = 0;
        this.wolneOdMs = 0;
    }
    public Interfejs getPortA() {
        return portA;
    }

    public Interfejs getPortB() {
        return portB;
    }

    public UUID getId() {
        return id;
    }

    public void setPrzepustowoscMbps(int przepustowoscMbps) {
        if (przepustowoscMbps <=0) {
            throw new IllegalArgumentException("Przepustowosc musi byc dodatnia");
        }
        this.przepustowoscMbps = przepustowoscMbps;

    }

    public void setOpoznienieMs(long opoznienieMs) {
        if (opoznienieMs <0) {
            throw new IllegalArgumentException("Opoznienie nie moze byc ujemne");
            }

        this.opoznienieMs = opoznienieMs;
    }

    public void setKosztReczny(Integer kosztReczny) {
        if (kosztReczny !=null && kosztReczny <= 0  ) {
            throw new IllegalArgumentException("Koszt musi być dodatni");
        }
        this.kosztReczny = kosztReczny;
    }

    public void ustawStan(boolean wlaczone) {
        if (this.wlaczone != wlaczone) {
            this.wlaczone = wlaczone;
            this.wersjaStanu++;
        }
    }
    public int koszt() {
        if (kosztReczny == null) {
            int koszt = 1000 / przepustowoscMbps;
            return Math.max(1, koszt);
        } else {
            return kosztReczny;
        }

    }

    public long obliczCzasDostarczenia(long terazMs, int rozmiarB) {
        if (terazMs < 0 || rozmiarB <= 0) {
            throw new IllegalArgumentException("Niepoprawne parametry transmisji");
        }

        long czasTransmisji = (long) Math.ceil(
                (rozmiarB * 8.0) / (przepustowoscMbps * 1000.0)
        );

        long rozpoczecieMs = Math.max(terazMs, wolneOdMs);

        wolneOdMs = rozpoczecieMs + czasTransmisji;

        return wolneOdMs + opoznienieMs;
    }
    public boolean getWlaczone() {
        return wlaczone;
    }

    public long getWersjaStanu() {
        return wersjaStanu;
    }
    public  void resetujStanTransmisji() {
        this.wolneOdMs = 0;
        this.wersjaStanu = 0;
    }




}
package symulator.topologia;

import symulator.adresacja.AdresMAC;
import java.util.UUID;

public class Interfejs {
    private final String nazwa;
    private final UUID id;
    private final AdresMAC mac;
    private boolean wlaczony;
    private KonfiguracjaIPv4 adresacja;

    public Interfejs(UUID id, String nazwa, AdresMAC mac) {
        if (nazwa == null || mac == null || id == null) {
            throw new IllegalArgumentException(
                    "Niepoprawnie skonfigurowany interfejs!"
            );
        }

        this.nazwa = nazwa;
        this.id = id;
        this.mac = mac;
        this.wlaczony = false;
    }

    public String getNazwa() {
        return nazwa;
    }

    public UUID getId() {
        return id;
    }

    public AdresMAC getMac() {
        return mac;
    }

    public boolean getWlaczony() {
        return wlaczony;
    }

    public KonfiguracjaIPv4 getAdresacja() {
        return adresacja;
    }

    public void setWlaczony(boolean wlaczony) {
        this.wlaczony = wlaczony;
    }

    public void setAdresacja(KonfiguracjaIPv4 adresacja) {
        this.adresacja = adresacja;
    }
}
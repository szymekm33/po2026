package symulator.topologia;

import symulator.adresacja.IPv4;

public class KonfiguracjaIPv4 {
    private final IPv4 adres;
    private final int dlugoscPrefiksu;

    public KonfiguracjaIPv4(IPv4 adres, int dlugoscPrefiksu) {
        if (adres == null) {
            throw new IllegalArgumentException("Brak adresu IPv4");
        }

        if (dlugoscPrefiksu < 0 || dlugoscPrefiksu > 32) {
            throw new IllegalArgumentException("Niepoprawna dlugosc prefiksu");
        }

        this.adres = adres;
        this.dlugoscPrefiksu = dlugoscPrefiksu;
    }

    public IPv4 getAdres() {
        return adres;
    }

    public int getDlugoscPrefiksu() {
        return dlugoscPrefiksu;
    }
}
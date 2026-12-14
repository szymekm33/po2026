package symulator.adresacja;

import java.util.Locale;

public class AdresMAC {
    private final String adres;

    public AdresMAC(String adres) {
        if (!czyPoprawny(adres)) {
            throw new IllegalArgumentException("Niepoprawny adres MAC: " + adres);
        }
        this.adres = adres.toUpperCase();
    }

    public String getAdres() {
        return adres;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof AdresMAC innyMAC) {
            return this.adres.equals(innyMAC.adres);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return adres.hashCode();
    }

    private boolean czyPoprawny(String adres) {
        if (adres == null) {
            return false;
        }

        return adres.matches("[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){5}");
    }



}


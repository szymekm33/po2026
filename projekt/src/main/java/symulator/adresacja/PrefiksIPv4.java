package symulator.adresacja;

import java.util.Objects;

public class PrefiksIPv4 {
    private final IPv4 adresSieci;
    private final int dlugoscPrefiksu;

    public PrefiksIPv4(IPv4 adresSieci, int dlugoscPrefiksu) {
        if (adresSieci == null) {
            throw new IllegalArgumentException("Brak adresu sieci");
        }
        if (dlugoscPrefiksu < 0 || dlugoscPrefiksu > 32) {
            throw new IllegalArgumentException("Niepoprawna dlugosc prefiksu: " + dlugoscPrefiksu);
        }

        this.dlugoscPrefiksu = dlugoscPrefiksu;
        long maska = obliczMaske();
        long siec = adresSieci.naLiczbe() & maska;
        this.adresSieci = IPv4.zLiczby(siec);

    }

    public IPv4 getAdresSieci() {
        return adresSieci;
    }
    public int getDlugoscPrefiksu() {
        return dlugoscPrefiksu;
    }


    @Override
    public boolean equals(Object obj) {
        if (obj instanceof PrefiksIPv4 innyPrefiks) {
            return (this.adresSieci.equals(innyPrefiks.adresSieci) && this.dlugoscPrefiksu == innyPrefiks.dlugoscPrefiksu);
        }
        return false;
    }
    @Override
    public int hashCode() {
        return Objects.hash(adresSieci, dlugoscPrefiksu);
    }//obliczamy jeden wspólny hash na podstawie przekazanych argumentów

    private long obliczMaske() {
        long maska = ((1L << dlugoscPrefiksu) - 1) << (32 - dlugoscPrefiksu);
        return maska;
    }

    public boolean zawiera(IPv4 adres) {
        long maska = obliczMaske();
        long siec = adres.naLiczbe() & maska;
        long siecDocelowa = this.adresSieci.naLiczbe() & maska;
        return siec == siecDocelowa;
    }


}

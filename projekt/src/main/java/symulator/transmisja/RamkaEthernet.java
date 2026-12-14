package symulator.transmisja;

import symulator.adresacja.AdresMAC;
import java.util.UUID;

public class RamkaEthernet {
    private final AdresMAC macZrodla;
    private final AdresMAC macCelu;
    private final int rozmiarB;
    private final UUID idTransmisji;
    private final KomunikatSieciowy zawartosc;
    public RamkaEthernet(AdresMAC macZrodla, AdresMAC macCelu, int rozmiarB, UUID idTransmisji, KomunikatSieciowy zawartosc) {

        this.macZrodla = macZrodla;
        this.macCelu = macCelu;
        this.idTransmisji = idTransmisji;
        this.rozmiarB = rozmiarB;
        this.zawartosc = zawartosc;
    }
    public AdresMAC getMacZrodla() {
        return macZrodla;
    }
    public AdresMAC getMacCelu() {
        return macCelu;
    }
    public int getRozmiarB() {
        return rozmiarB;
    }
    public UUID getIdTransmisji() {
        return idTransmisji;
    }
    public KomunikatSieciowy getZawartosc() {
        return zawartosc;
    }
}

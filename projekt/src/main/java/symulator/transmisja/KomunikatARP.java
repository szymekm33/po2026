package symulator.transmisja;

import symulator.adresacja.IPv4;
import symulator.adresacja.AdresMAC;

public class KomunikatARP implements KomunikatSieciowy {
    private final TypARP typ;
    private final IPv4 ipNadawcy;
    private final AdresMAC macNadawcy;
    private final IPv4 ipCelu;
    public KomunikatARP(TypARP typ, IPv4 ipNadawcy, AdresMAC macNadawcy, IPv4 ipCelu) {
        this.ipNadawcy = ipNadawcy;
        this.macNadawcy = macNadawcy;
        this.ipCelu = ipCelu;
        this.typ = typ;
    }
    public TypARP getTyp() {
        return typ;
    }
    public IPv4 getIpNadawcy() {
        return ipNadawcy;
    }
    public IPv4 getIpCelu() {
        return ipCelu;
    }
    public AdresMAC getMacNadawcy() {
        return macNadawcy;
    }



}
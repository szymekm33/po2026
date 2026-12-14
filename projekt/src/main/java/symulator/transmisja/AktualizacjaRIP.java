package symulator.transmisja;

import symulator.adresacja.PrefiksIPv4;
import java.util.Map;


//AktualizacjaRIP to komunikat routingu RIP, zawierający mapę, w której jest prefiks sieci docelowej, oraz kosz dotarcia do niej

public class AktualizacjaRIP implements KomunikatSieciowy{
    private final Map<PrefiksIPv4, Integer> metryki;
    public AktualizacjaRIP(Map<PrefiksIPv4, Integer> metryki) {
        this.metryki = Map.copyOf(metryki);
    }
    public Map<PrefiksIPv4, Integer> getMetryki() {
        return metryki;
    }
}

package symulator.topologia;

import java.util.*;


public class Topologia {
    private final Map<UUID, Urzadzenie> urzadzenia = new HashMap<>();
    private final Map<UUID, Lacze> lacza = new HashMap<>();


    public void dodajUrzadzenie(Urzadzenie urzadzenie) {
        if (urzadzenie == null) {
            throw new IllegalArgumentException("Urzadzenie nie moze byc puste");

        }
        if (urzadzenia.containsKey(urzadzenie.getId())) {
            throw new IllegalArgumentException("Urzadzenie jest już dodane");

        }
        urzadzenia.put(urzadzenie.getId(), urzadzenie);
    }
    public void usunLacze(UUID id) {
        if (!lacza.containsKey(id)) {
            throw new IllegalArgumentException("Lacze nie istnieje");
        }
        lacza.remove(id);
    }
    public void usunUrzadzenie(UUID id) {
        if (!urzadzenia.containsKey(id)) {
            throw new IllegalArgumentException("Urzadzenie nie istnieje");
        }

        Urzadzenie urzadzenie = urzadzenia.get(id);

        List<UUID> doUsuniecia = new ArrayList<>();

        for (Lacze l : lacza.values()) {
            for (Interfejs i : urzadzenie.getInterfejsy()) {
                if (l.getPortA().getId().equals(i.getId()) ||
                        l.getPortB().getId().equals(i.getId())) {

                    doUsuniecia.add(l.getId());
                    break;
                }
            }
        }

        for (UUID i : doUsuniecia) {
            usunLacze(i);
        }

        urzadzenia.remove(id);
    }

    private boolean czyPortZajety(Interfejs port) {
        for (Lacze l : lacza.values()) {
            if (l.getPortA().getId().equals(port.getId()) || l.getPortB().getId().equals(port.getId())) {
                return true;
            }
        }

        return false;
    }
    private boolean czyPortNalezyDoTopologii(Interfejs port) {
        for (Urzadzenie u : urzadzenia.values()) {
            for (Interfejs i : u.getInterfejsy()) {
                if (i == port) {
                    return true;
                }
            }
        }

        return false;
    }

    public Lacze polacz(Interfejs a, Interfejs b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Brak interfejsu");
        }

        if (!czyPortNalezyDoTopologii(a) || !czyPortNalezyDoTopologii(b)) {
            throw new IllegalArgumentException("Interfejs nie nalezy do topologii");
        }

        if (czyPortZajety(a) || czyPortZajety(b)) {
            throw new IllegalArgumentException("Interfejs jest juz zajety");
        }

        Lacze lacze = new Lacze(UUID.randomUUID(), a, b, 100, 1);
        lacza.put(lacze.getId(), lacze);

        return lacze;
    }
    public List<Lacze> getLacza() {
        return List.copyOf(lacza.values());

    }
    public List<Urzadzenie> getUrzadzenia() {
        return List.copyOf(urzadzenia.values());
    }
}
package symulator.adresacja;

public class IPv4 {
    private final String adres; //final powoduje że nie można zmieniać wartości tego pola maj


    public IPv4(String adres) {
        if (!czyPoprawny(adres)) {
            throw  new IllegalArgumentException("Niepoprawny adres IPv4: " + adres);
        }
        this.adres = adres;

    }
    public String getAdres() {
        return adres;
    }

//sprawdzamy czy zawartość obiektów jest taka sama
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof IPv4 inneIP) {
            return adres.equals(inneIP.adres);
        }
        return false;
    }
//zmienia wartość adresu na liczbę całkowitą, którą można szybko wyszukać w hashmap
    @Override
    public int hashCode() {
        return adres.hashCode();
    }

    private boolean czyPoprawny(String adres) {
        if (adres == null) {
            return false;
        }


        String[] oktety = adres.split("\\.", -1);

        if (oktety.length != 4) {
            return false;
        }
        for (int i = 0; i < oktety.length; i++) {
            try {
                if (!oktety[i].matches("0|[1-9][0-9]{0,2}")) {
                    return false;
                }
                int wartosc = Integer.parseInt(oktety[i]);

                if (wartosc < 0 || wartosc > 255) {
                    return false;
                }

            } catch (NumberFormatException e) {
                return false;
            }
        }

        return true;
    }
}

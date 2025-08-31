public enum TitoloBacheca {

    UNIVERSITA("Università"),
    LAVORO("Lavoro"),
    TEMPO_LIBERO("Tempo Libero");

    private final String label;

    TitoloBacheca(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public static TitoloBacheca fromLabel(String input) {
        for (TitoloBacheca t : TitoloBacheca.values()) {
            if (t.getLabel().equalsIgnoreCase(input.trim())) {
                return t;
            }
        }
        return null; // se non trova niente
    }

}

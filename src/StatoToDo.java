public enum StatoToDo {
    COMPLETATO("COMPLETATO"),
    NON_COMPLETATO("NON COMPLETATO");

    private final String label;
    StatoToDo(String label) {
        this.label = label;
    }
    public String getLabel() {
        return label;
    }

    public String toString() {
        return label;
    }
}

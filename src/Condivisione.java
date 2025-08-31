public class Condivisione {
    private Utente utente;
    private Boolean permessi;

    public Condivisione(Utente utente, Boolean permessi){
        this.utente=utente;
        this.permessi=permessi;

    }

    public Utente getUtente(){
        return utente;
    }

    public Boolean getPermessi(){
        return permessi;
    }
    public void setPermessi(Boolean permessi){
        this.permessi=permessi;
    }
}

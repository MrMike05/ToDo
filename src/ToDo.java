import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ToDo {
    private String titolo;
    private String descrizione;
    private TitoloBacheca posizione;
    private LocalDate dataScadenza;
    private String URL;
    private String colore;
    private StatoToDo stato;
    private Utente creatore;
    private List<Condivisione> condivisioni = new ArrayList<>();

    public ToDo(String titolo, String descrizione, TitoloBacheca posizione,
                LocalDate dataScadenza, String URL, String colore, StatoToDo stato,Utente creatore) {
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.posizione = posizione;
        this.dataScadenza = dataScadenza;
        this.URL = URL;
        this.colore = colore;
        this.stato = stato;
        this.creatore=creatore;
        this.condivisioni = new ArrayList<>();
    }

    public String getTitolo() { return titolo; }
    public void setTitolo(String titolo) { this.titolo = titolo; }

    public String getDescrizione() { return descrizione; }
    public void setDescrizione(String descrizione) { this.descrizione = descrizione; }

    public TitoloBacheca getPosizione() { return posizione; }
    public void setPosizione(TitoloBacheca posizione) { this.posizione = posizione; }

    public LocalDate getDataScadenza() { return dataScadenza; }
    public void setDataScadenza(LocalDate dataScadenza) { this.dataScadenza = dataScadenza; }

    public String getURL() { return URL; }
    public void setURL(String URL) { this.URL = URL; }

    public String getColore() { return colore; }
    public void setColore(String colore) { this.colore = colore; }

    public StatoToDo getStato() { return stato; }
    public void setStato(StatoToDo stato) { this.stato = stato; }

    public Utente getCreatore(){
        return creatore;
    }
    public void setCreatore(Utente utente){
        this.creatore=utente;
    }
    public List<Condivisione> getCondivisioni() {
        return condivisioni;
    }

    public void setCondivisioni(List<Condivisione> utenti) {
        this.condivisioni = utenti;
    }

    public void aggiungiUtente(Utente u, Boolean permessi) {
        condivisioni.add(new Condivisione(u,permessi));
    }

    public void rimuoviUtente(Utente u) {
        condivisioni.remove(u);
    }

    public boolean permessi(Utente u) {
        if (creatore != null && creatore.equals(u)) return true; // il creatore può sempre
        for (Condivisione c : condivisioni) {
            if (c.getUtente().equals(u)) {
                return c.getPermessi();
            }
        }
        return false; // non condiviso con lui o senza permesso
    }

    public String toString(Utente utenteLoggato) {
        String s="Titolo: " + titolo+"\n";
        if(descrizione!=null&&descrizione.isBlank()){s+="Descrizione: "+ descrizione +"\n";}
        s+="Data scadenza: " + dataScadenza +"\n";
        if(URL!=null&&URL.isBlank()){s+="URL: "+ URL +"\n";}
        s+="Colore: " + colore +"\n" + "Stato: " + stato + "\n";
        if (!condivisioni.isEmpty()) {
            s+="Condiviso con: \n";
            for (Condivisione u : condivisioni) {
                if(!u.getUtente().equals(utenteLoggato)) {
                    s += "-" + u.getUtente().getUsername() + "\n";
                }
            }
            s+="\n";
        }
        return s;
    }
}

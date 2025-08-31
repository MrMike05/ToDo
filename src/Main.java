
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.Scanner;
/*import javax.swing.*;
import java.awt.*;*/
public class Main /*extends JFrame*/ {
    private static List<Utente> utenti = new ArrayList<>();
    private static Utente utenteLoggato = null;

     static final String nonprimaOggi="⚠️ La data non può essere precedente a oggi, riprova: ";


    //METODO REGISTRAZIONE
    private static void registrazione(Scanner input){
        String username="";
        boolean giaEsiste = true;
        while (giaEsiste) {
            System.out.println("Inserisci l'username:");
            username = input.nextLine();

            giaEsiste = false;
            for (Utente u : utenti) {
                if (u.getUsername().equals(username)) {
                    giaEsiste = true;
                    break;
                }
            }
            if(giaEsiste){System.out.println("⚠️ Username già in uso! Riprova: ");}
        }

        System.out.println("Scegli la password:");
        String password= input.nextLine();
        Utente nuovo=new Utente(username,password);
        utenti.add(nuovo);
        utenteLoggato = nuovo;
        System.out.println("✅ Account creato con successo! Benvenuto " + utenteLoggato.getUsername()+"\n");
    }


    // METODO LOGIN
    private static void login(Scanner input){
        boolean condizione=false;
        while(!condizione) {
            System.out.println("Inserisci l'username: ");
            String username=input.nextLine();
            System.out.println("Inserisci password: ");
            String password=input.nextLine();

            for (Utente u : utenti) {
                if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                    System.out.println("✅ Login effettuato! Benvenuto " + u.getUsername()+"\n");
                    utenteLoggato=u;
                    condizione=true;
                    break;
                }
            }
            if(!condizione){System.out.println("⚠️ Username o password errati, riprova: ");}

        }
    }




    //MAIN
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int scelta;
        System.out.println("Benvenuto sul Gestore ToDo!");
        //MENU LOGIN/REGISTRAZIONE
        do {
            System.out.println("Scegli cosa fare: \n(1) registrati \n(2) login \n (0) Esci");
            scelta = scanner.nextInt();
            scanner.nextLine();
            switch(scelta){
                //REGISTRAZIONE
                case 1: {
                    registrazione(scanner);
                    menuToDo(scanner);
                }
                break;
                //LOGIN
                case 2: {
                    login(scanner);
                    menuToDo(scanner);
                }
                break;
                //USCITA
                case 0: System.out.println("✅ Uscita dal Gestore ToDo effettuata con successo!");
                break;
                default: System.out.println("⚠️ Scelta non valida!");

            }
        } while(scelta!=0);
    }




    //MENUTODO
    private static void menuToDo(Scanner scanner) {
        int scelta;
        do {
            System.out.println("Scegli cosa fare: ");
            System.out.println("(1) Crea ToDo");
            System.out.println("(2) Modifica ToDo");
            System.out.println("(3) Elimina ToDo");
            System.out.println("(4) Mostra Bacheca");
            System.out.println("(5) Cerca ToDo");
            System.out.println("(6) Mostra ToDo in scadenza");
            System.out.println("(0) Logout");
            scelta = scanner.nextInt();
            scanner.nextLine();
            switch (scelta) {
                //CREAZIONE
                case 1:
                    creaToDo(scanner);
                    break;
                //MODIFICA
                case 2:
                    modificaToDo(scanner);
                    break;
                //ELIMINA
                case 3: eliminaToDo(scanner);
                    break;
                //MOSTRA BACHECA
                case 4:
                    mostraBacheca(scanner);
                    break;
                //CERCA
                case 5: cercaToDoMain(scanner);
                break;
                //MOSTRA IN SCADENZA
                case 6: mostraToDoInScadenza(scanner);
                break;
                //LOGOUT
                case 0: System.out.println("✅ Logout effettuato con successo!");
                break;
                default: System.out.println("⚠️ Scelta non valida!");
            }
        }while (scelta!=0);
        utenteLoggato = null;
    }

    //METODO CREAZIONETODO
    private static void creaToDo(Scanner scanner) {
        System.out.println("*premi invio se non vuoi inserire questo campo\n");
        String titolo="";
        while (titolo.isEmpty()) {
            System.out.println("Inserisci il titolo del ToDo: ");
            titolo = scanner.nextLine();
            if(titolo.isEmpty()){System.out.println("⚠️ Il titolo è un campo obbligatorio non può essere lasciato in bianco!");
            }
        }

        System.out.println("Inserisci la descrizione(opzionale*): ");
        String descrizione = scanner.nextLine();

        TitoloBacheca posizione = null;
        while (posizione == null) {
            System.out.print("Scegli la bacheca tra: ");
            for (TitoloBacheca t : TitoloBacheca.values()) {
                System.out.print("- " + t.getLabel());
            }
            System.out.println(" in cui inserire il ToDo: ");
            String nomeBacheca = scanner.nextLine();

            posizione = TitoloBacheca.fromLabel(nomeBacheca);
            if (posizione == null) {
                System.out.println("⚠️ Nome bacheca non valido, riprova: ");
            }
        }

        LocalDate dataScadenza = null;
        while (dataScadenza == null) {
            System.out.println("Inserisci la data di scadenza (formato: aaaa-mm-gg): ");
            String dataInput = scanner.nextLine();
            try {
                LocalDate dataInserita = LocalDate.parse(dataInput);
                if (dataInserita.isBefore(LocalDate.now())) {
                    System.out.println(nonprimaOggi);
                } else {
                    dataScadenza = dataInserita;
                }
            } catch (Exception e) {
                System.out.println("⚠️ Formato non valido! Riprova (esempio corretto: 2025-09-15): ");
            }
        }

        System.out.println("Inserisci un URL(opzionale*): ");
        String url = scanner.nextLine();


        System.out.println("Inserisci il colore del ToDo (INVIO per default(grigio)): ");
        String colore = scanner.nextLine();
        if(colore.isEmpty()){colore="grigio";}

        List<Utente> utentiCollegati = new ArrayList<>();
        Boolean bool = null;
        String scelta="";
        while (!scelta.equalsIgnoreCase("si") && !scelta.equalsIgnoreCase("no")) {
            System.out.println("Vuoi condividere il ToDo con altri utenti?(si/no) ");
            scelta = scanner.nextLine();

            if (!scelta.equalsIgnoreCase("si") && !scelta.equalsIgnoreCase("no")) {
                System.out.println("⚠️ Risposta non valida, riprova: ");
            }
        }

        if (scelta.equalsIgnoreCase("si")) {
            utentiCollegati.add(utenteLoggato);
            String uname = "";
            while (true) {
                System.out.print("Inserisci un username (INVIO per terminare): ");
                uname = scanner.nextLine();

                if(uname.isBlank()){
                    break;
                }
                Utente trovato = null;
                for (Utente u : utenti) {
                    if (u.getUsername().equalsIgnoreCase(uname)) {
                        trovato = u;
                        break;
                    }
                }

                if (uname.equalsIgnoreCase(utenteLoggato.getUsername())) {
                    System.out.println("⚠️ Non puoi aggiungere te stesso, riprova:");
                    continue;
                }


                if (trovato == null) {
                    System.out.println("⚠️ Utente \"" + uname + "\" non trovato, riprova: ");
                    continue;
                }

                if (utentiCollegati.contains(trovato)) {
                    System.out.println("⚠️ Utente \"" + trovato.getUsername() + "\" è già stato aggiunto.");
                    continue;
                }

                utentiCollegati.add(trovato);
                System.out.println("✅ Aggiunto: " + trovato.getUsername());
            }

            String risp = "";
            while (!risp.equalsIgnoreCase("si") && !risp.equalsIgnoreCase("no")){
                System.out.println("Vuoi dare il permesso agli altri utenti di modificare il ToDo?(si/no)");
                risp = scanner.nextLine();
                if(risp.equalsIgnoreCase("si") && !risp.equalsIgnoreCase("no")){
                    System.out.println("⚠️ Risposta non valida, riprova: ");
                }
            }

            if(risp.equalsIgnoreCase("si")){
                bool=true;
            }else {bool=false;}
        }

        ToDo nuovo = new ToDo(titolo, descrizione, posizione, dataScadenza, url, colore, StatoToDo.NON_COMPLETATO,utenteLoggato);
        utenteLoggato.aggiungiToDo(nuovo);

        for (Utente u : utentiCollegati) {
                    if(u.equals(utenteLoggato)) {
                        u.aggiungiToDo(nuovo);
                        nuovo.aggiungiUtente(utenteLoggato,true);
                    }else{
                        u.aggiungiToDo(nuovo);
                        nuovo.aggiungiUtente(u,bool);
                    }
        }
        System.out.println("✅ ToDo creato nella bacheca: " + posizione.getLabel());

        if (!utentiCollegati.isEmpty()) {
            System.out.println("Condiviso con: ");
            for (Utente u : utentiCollegati) {if(!u.equals(utenteLoggato)) {System.out.println("-"+u.getUsername());}}
        }
        System.out.println();
    }

    //METODO MODIFICATODO
    private static void modificaToDo(Scanner scanner){
        String risp="";
        String opzione=null;System.out.println("Titolo del ToDo da modificare: ");
        String inputTitolo = scanner.nextLine();
        ToDo trovato = utenteLoggato.cercaToDo(inputTitolo);
        if (utenteLoggato.getTodos() != null && trovato != null) {
            do {
                Boolean permesso = trovato.permessi(utenteLoggato);
                if(permesso==false||permesso==null){
                    System.out.println("⚠️ Errore! Non hai i permessi per poter svolgere questa funzione!");
                    return;
                }
                //if(!trovato.getCondivisioni().isEmpty()&&utenteLoggato.getTodos())
                System.out.println("Per uscire scrivi 'esci'");
                System.out.println("Scegli il campo da modificare: \nTitolo.\nDescrizione.\nScadenza.\nURL.\nColore.\nCondivisione\n");
                opzione = scanner.nextLine();
                opzione=opzione.toLowerCase();
                switch (opzione) {
                    case ("titolo"):
                        System.out.println("Inserisci il titolo: ");
                        String titolo=scanner.nextLine();
                        trovato.setTitolo(titolo);
                        System.out.println("✅ Titolo modificato con successo!");
                        break;
                    case "descrizione":
                        System.out.println("Inserisci la descrizione: ");
                        String descrizione=scanner.nextLine();
                        trovato.setDescrizione(descrizione);
                        System.out.println("✅ Descrizione modificata con successo!");
                        break;

                    case "scadenza":

                        LocalDate dataScadenza = null;
                        while (dataScadenza == null) {
                            System.out.println("Inserisci la data di scadenza (formato: aaaa-mm-gg): ");
                            String dataInput = scanner.nextLine();
                            try {
                                LocalDate dataInserita = LocalDate.parse(dataInput);
                                if(dataInserita.isBefore(LocalDate.now())){
                                    System.out.println(nonprimaOggi);
                                }
                                else{
                                    dataScadenza=dataInserita;
                                    trovato.setDataScadenza(dataScadenza);
                                    System.out.println("✅ Data di scandenza modificata con successo!");
                                }
                            } catch (Exception e) {
                                System.out.println("⚠️ Formato non valido! Riprova (esempio corretto: 2025-09-15):");
                            }
                        }
                        break;
                    case "url":
                        System.out.println("Inserisci URL: ");
                        String URL=scanner.nextLine();
                        trovato.setURL(URL);
                        System.out.println("✅ URL modificato con successo!");
                        break;

                    case "colore":
                        System.out.println("Inserisci il colore: ");
                        String colore=scanner.nextLine();
                        trovato.setColore(colore);
                        if(trovato.getColore().equals("")) {trovato.setColore("grigio");}
                        System.out.println("✅ Colore modificato con successo!");
                        break;
                    case "condivisione":
                        Utente trovato2 = null;
                        while(!risp.equalsIgnoreCase("aggiungere") && !risp.equalsIgnoreCase("rimuovere")) {
                            System.out.println("Vuoi aggiungere o rimuovere un utente?");
                            risp = scanner.nextLine();
                            if (!risp.equalsIgnoreCase("aggiungere") && !risp.equalsIgnoreCase("rimuovere")) {
                                System.out.println("⚠️ Opzione non disponibile, riprova: ");
                            }
                        }

                        if(risp.equalsIgnoreCase("rimuovere")){

                            if(trovato.getCondivisioni().isEmpty()){
                                System.out.println("⚠️ Non ci sono utenti condivisi per questo ToDo.");
                            }else {
                                while (trovato2 == null) {
                                    System.out.println("Inserire il nome dell'utente da rimuovere: ");
                                    String uname = scanner.nextLine();

                                    for (Utente u : utenti) {
                                        if (u.getUsername().equalsIgnoreCase(uname)) {
                                            trovato2 = u;
                                            break;
                                        }
                                    }
                                    if (trovato2 == null) {
                                        System.out.println("⚠️ Utente non trovato,riprova: ");

                                    }
                                }

                                trovato.rimuoviUtente(trovato2);
                                System.out.println("✅ Utente eliminato con successo!");
                            }
                        }else {
                            trovato2=null;
                            while(trovato2==null) {
                                System.out.println("Inserire il nome dell'utente da aggiungere: ");
                                String uname = scanner.nextLine();

                                if (uname.equals(utenteLoggato.getUsername())) {
                                    System.out.println("⚠️ Non puoi inserire te stesso, riprova: ");
                                    continue;
                                }

                                Boolean giaPresente=false;
                                for (Utente u : utenti) {
                                    if (u.getUsername().equals(uname)&&trovato.getCondivisioni().contains(u)) {
                                        giaPresente=true;
                                    } else {trovato2=u;}
                                    break;
                                }
                                if(giaPresente){
                                    System.out.println("⚠️ Utente già presente nella lista, riprova: ");
                                }else if (trovato2 == null ) {
                                    System.out.println("⚠️ Utente non trovato, riprova: ");
                                }
                            }
                            risp="";
                            Boolean bool=null;
                            while(!risp.equalsIgnoreCase("si")&&!risp.equalsIgnoreCase("no")){
                                System.out.println("Vuoi dare all'utente la possibilità di modificare o eliminare il ToDo?");
                                risp=scanner.nextLine();

                                if(!risp.equalsIgnoreCase("si")&&!risp.equalsIgnoreCase("no")){
                                    System.out.println("⚠️ Opzione non disponibile, riprova: ");
                                }
                            }
                            if(risp.equalsIgnoreCase("si")){bool=true;
                            }else{bool=false;}
                            trovato.aggiungiUtente(trovato2,bool);
                            System.out.println("✅ Utente aggiunto con successo!");
                        }
                        break;
                    default: System.out.println("⚠️ Scelta non valida!");
                    case "esci": System.out.printf("✅ Uscita dal menù di modifica effettuata con successo!\n");
                }
            }while (!opzione.equalsIgnoreCase("esci"));
        } else{
            while(!risp.equalsIgnoreCase("si") && !risp.equalsIgnoreCase("no")) {
                System.out.println("⚠️ ToDo non trovato o inesistente, desideri creare un nuovo ToDo(si/no?");
                risp = scanner.nextLine();

                if (!risp.equalsIgnoreCase("si") && !risp.equalsIgnoreCase("no")) {
                    System.out.println("⚠️ Scelta non valida, riprova: ");
                }

                if (risp.equalsIgnoreCase("si")) {creaToDo(scanner);}
            }
        }
    }

    //METODO ELIMINAZIONETODO
    private static void eliminaToDo(Scanner scanner) {
        if(utenteLoggato.getTodos().isEmpty()){
            String risp="";

            while(!risp.equalsIgnoreCase("si") && !risp.equalsIgnoreCase("no")){
                System.out.println("⚠️ Non hai ancora creato nessun ToDo, desideri crearne uno ora?(si/no)");
                risp=scanner.nextLine();

                if(!risp.equalsIgnoreCase("si") && !risp.equalsIgnoreCase("no")){System.out.println("⚠️ Scelta non valida, riprova: ");}
            }

            if(risp.equalsIgnoreCase("si")){
                creaToDo(scanner);
                return;
            }else{ return;}
        }
        ToDo selezione=null;
        while(selezione==null){
            System.out.println("Titolo del ToDo da eliminare: ");
            String inputTitolo=scanner.nextLine();
            selezione=utenteLoggato.cercaToDo(inputTitolo);

            Boolean permesso = selezione.permessi(utenteLoggato);
            if(!permesso||permesso==null){
                System.out.println("⚠️ Errore! Non hai i permessi per poter svolgere questa funzione!");
                return;
            }else if(selezione!=null &&permesso){
                utenteLoggato.rimuoviToDo(selezione);
                System.out.println("✅ Il ToDo "+ selezione.getTitolo()+ " è stato eliminato con successo!");
            }else{System.out.println("⚠️ ToDo non trovato, riprova!");}
        }
    }

    //METODO VISUALIZZAZIONE BACHECA
    private static void mostraBacheca(Scanner scanner) {
        TitoloBacheca b = null;
        while (b == null) {
            System.out.print("Quale bacheca vuoi visualizzare tra: ");
            for (TitoloBacheca t : TitoloBacheca.values()) {
                System.out.print( t.getLabel()+"-");
            }
            System.out.println();
            String nomeBacheca = scanner.nextLine();

            b = TitoloBacheca.fromLabel(nomeBacheca);
            if (b == null) {System.out.println("⚠️ Nome bacheca non valido, riprova.");}
        }

        System.out.println("\n Bacheca "+b.getLabel()+":");
        boolean trovati=false;

        for(ToDo t: utenteLoggato.getTodos()){

            if(b==t.getPosizione()){
                System.out.println(t.toString(utenteLoggato));
                trovati=true;
            }
        }
        if(!trovati){
            System.out.println("Bacheca vuota");
        }
    }

    //METODO CERCATODO
    private static void cercaToDoMain(Scanner scanner) {
        if(utenteLoggato.getTodos().isEmpty()){
            String risp="";

            while(!risp.equalsIgnoreCase("si") && !risp.equalsIgnoreCase("no")){
                System.out.println("️⚠️ Non hai ancora creato nessun ToDo, desideri creare un nuovo ToDo(si/no?");
                risp=scanner.nextLine();
                if(!risp.equalsIgnoreCase("si") && !risp.equalsIgnoreCase("no")){
                    System.out.println("⚠️ Scelta non valida, riprova: ");
                }
            }

            if(risp.equalsIgnoreCase("si")){
                creaToDo(scanner);
                return;
            }else{ return;}
        }

        ToDo trovato=null;
        while (trovato==null) {
            System.out.println("Inserire il nome del ToDo: ");
            String inputTitolo = scanner.nextLine();
            trovato = utenteLoggato.cercaToDo(inputTitolo);


            if (trovato != null) {
                System.out.println("✅ ToDo trovato: ");
                System.out.println(trovato.toString(utenteLoggato));
            } else {System.out.println("⚠️ ToDo non trovato,riprova: ");}
        }
    }

    //METODO VISUALIZZATODO IN SCADENZA
    private static void mostraToDoInScadenza(Scanner scanner) {
        int d=-1;
        while(d<0 || d>1){
            System.out.println("Vuoi vedere i ToDo in scadenza in data odierna(1) o entro una data specifica(0)?");
            d = scanner.nextInt();
            scanner.nextLine();

            if(d<0 || d>1){System.out.println("⚠️ Scelta non valida, riprova: ");}
        }

        if (d == 0) {
            LocalDate dataScadenza = null;
            while (dataScadenza == null) {
                System.out.println("Inserisci la data di scadenza (formato: aaaa-mm-gg): ");
                String dataInput = scanner.nextLine();
                try {
                    LocalDate dataInserita = LocalDate.parse(dataInput);
                    if (dataInserita.isBefore(LocalDate.now())) {
                        System.out.println(nonprimaOggi);
                    } else {
                        dataScadenza = dataInserita;
                    }
                } catch (Exception e) {
                    System.out.println("⚠️ Formato non valido! Riprova (esempio corretto: 2025-09-15): ");
                }
            }
            for (ToDo t : utenteLoggato.getTodos()) {
                if (t.getDataScadenza().isBefore(dataScadenza) && t.getDataScadenza().isAfter(LocalDate.now())) {
                    System.out.println(t.toString(utenteLoggato));
                }
            }
        } else {
            boolean trovato1=false;
            for (ToDo t : utenteLoggato.getTodos()) {
                if (t.getDataScadenza().equals(LocalDate.now())) {
                    System.out.println(t.toString(utenteLoggato));
                    trovato1 = true;
                }
            }

            if (!trovato1) {System.out.println("Nessun ToDo in scadenza in data odierna");}
        }
    }


}
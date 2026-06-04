BATTAGLIA NAVALE IN JAVA

Questo progetto è un simulatore del gioco della Battaglia Navale. Applica i concetti della programmazione orientata agli oggetti. Utilizza una architettura di rete per le partite multiplayer.

CARATTERISTICHE PRINCIPALI

    Gioco multiplayer in rete locale tramite architettura client server.

    Interfaccia utente visiva creata con la libreria Java Swing.

    Gestione strutturata degli oggetti di gioco e delle collisioni nella griglia.

    Separazione netta tra logica di comunicazione e interfaccia visiva.

COME AVVIARE IL GIOCO

    Scarica i file sorgente dal repository nel tuo computer.

    Apri il progetto con un ambiente di sviluppo integrato.

    Avvia la classe Main per aprire la prima schermata di gioco.

    Clicca su Start nel menu superiore.

    Scegli il ruolo di host per creare la partita.

    Inserisci una porta numerica per attivare il server.

    Avvia una seconda istanza del programma per il secondo giocatore.

    Clicca su Start e scegli il ruolo di client.

    Inserisci lo stesso indirizzo di rete e la stessa porta numerica dell'host.

    Clicca sui quadrati azzurri per posizionare le tue navi sulla griglia.

    Inizia a cliccare sulla griglia avversaria per colpire la flotta nemica.

STRUTTURA DEL CODICE

    Classe Main avvia l'intero programma.

    Classe BattagliaNavale crea e gestisce i componenti visivi dell'interfaccia.

    Classi Server e Client elaborano la comunicazione dati tra i giocatori.

    Classe PosizionatoreNavi controlla e applica le regole di piazzamento sulla griglia.

    Classe GestoreSpari calcola l'esito dei colpi ricevuti e inviati.

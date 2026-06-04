import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

public class BattagliaNavale extends JFrame implements ActionListener {
    private final Navi insiemeNavi;
    private final PosizionatoreNavi pn;
    private JPanel buttonsPanel;
    private JLabel[] contatoreNaviPlayerLabel = new JLabel[4];
    private JLabel[] contatoreNaviOpponentLabel = new JLabel[4];
    private JButton[][] playerButtons = new JButton[10][10];
    private JButton[][] opponentButtons = new JButton[10][10];

    public BattagliaNavale(){
        insiemeNavi = new Navi(4, 3, 2, 1);
        pn = new PosizionatoreNavi(playerButtons, insiemeNavi, this);

        setTitle("Battaglia Navale");

        createJMenu();

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        add(mainPanel, BorderLayout.CENTER);

        JPanel playerPanel = createPlayerPanel(mainPanel);
        JPanel opponentPanel = createOpponentPanel(mainPanel);

        setEnableArrayBottoni(opponentButtons, false);

        //setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(800, 800);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private JPanel createPlayerPanel(JPanel panel){
        JPanel playerPanel = new JPanel(new BorderLayout());
        panel.add(playerPanel);
        createGamePanel(playerPanel, playerButtons, contatoreNaviPlayerLabel);
        return playerPanel;
    }
    private JPanel createOpponentPanel(JPanel panel){
        JPanel opponentPanel = new JPanel(new BorderLayout());
        panel.add(opponentPanel);
        createGamePanel(opponentPanel, opponentButtons, contatoreNaviOpponentLabel);
        return opponentPanel;
    }
    private void createGamePanel(JPanel panel, JButton[][] arrayBottoni, JLabel[] contatoreNavi){
        createNorthPanel(panel);
        createWestPanel(panel);
        createButtonPanel(panel, arrayBottoni);
        createInformationPanel(panel, contatoreNavi);
    }
    private void createJMenu(){
        JMenuBar jmb = new JMenuBar();
        JMenu menu = new JMenu("Game");
        JMenuItem jmiStart = new JMenuItem("Start");

        setJMenuBar(jmb);
        jmb.add(menu);
        menu.add(jmiStart);

        jmiStart.addActionListener(e -> {
            if(insiemeNavi.getTotaleDisponibili() == 0){
                DialogSceltaHost dialog = new DialogSceltaHost(this);
                if(dialog.getPorta() != 0){
                    setEnableArrayBottoni(playerButtons, false);
                    setEnableArrayBottoni(opponentButtons, true);

                    porta = dialog.getPorta();

                    isPlaying = true;
                    if(dialog.isHost()){
                        isHost = true;
                        server = new Server(porta, this, new GestoreSpari(insiemeNavi, playerButtons, opponentButtons, this));
                        server.start();
                    }else{
                        indirizzoIP = dialog.getIndirizzoIP();
                        isHost = false;
                        client = new Client(porta, indirizzoIP, this, new GestoreSpari(insiemeNavi, playerButtons, opponentButtons, this));
                        client.start();
                    }
                }
            }else{
                JOptionPane.showMessageDialog(this, "Posiziona prima tutte le navi!");
            }
        });
    }
    private void createNorthPanel(JPanel panel){
        JPanel northPanel = new JPanel(new GridLayout(1, 10));
        panel.add(northPanel, BorderLayout.NORTH);
        for (int i = 1; i <= 10; i++) {
            northPanel.add(new JLabel("" + i, SwingConstants.CENTER));
        }
    }
    private void createWestPanel(JPanel panel){
        JPanel westPanel = new JPanel(new GridLayout(10, 1));
        panel.add(westPanel, BorderLayout.WEST);
        for (int i = 1; i <= 10; i++) {
            westPanel.add(new JLabel("" + (char) (i + 64), SwingConstants.CENTER));
        }
    }
    private void createButtonPanel(JPanel panel, JButton[][] arrayBottoni){
        buttonsPanel = new JPanel(new GridLayout(10, 10));
        panel.add(buttonsPanel, BorderLayout.CENTER);
        riempiArrayBottoni(arrayBottoni);
    }
    private void createInformationPanel(JPanel panel, JLabel[] contatoreNavi){
        JPanel informationPanel = new JPanel(new GridLayout(2, 2));
        panel.add(informationPanel, BorderLayout.SOUTH);

        for (int i = 0; i < 4; i++) {
            contatoreNavi[i] = new JLabel("", SwingConstants.CENTER);
            informationPanel.add(contatoreNavi[i]);
        }
        impostaNavi(contatoreNavi);
    }
    private void riempiArrayBottoni(JButton[][] arrayBottoni){
        for (int i = 0; i < arrayBottoni.length; i++) {
            for (int j = 0; j < arrayBottoni[i].length; j++) {
                arrayBottoni[i][j] = new JButton();
                arrayBottoni[i][j].setBackground(Color.cyan);
                arrayBottoni[i][j].addActionListener(this);
                buttonsPanel.add(arrayBottoni[i][j]);
            }
        }
    }
    private void setEnableArrayBottoni(JButton[][] arrayBottoni, boolean isEnabled){
        for (int i = 0; i < arrayBottoni.length; i++) {
            for (int j = 0; j < arrayBottoni[i].length; j++) {
                arrayBottoni[i][j].setEnabled(isEnabled);
            }
        }
    }
    private void impostaNavi(JLabel[] contatoreNavi){
        contatoreNavi[0].setText("Portaerei rimaste: " + insiemeNavi.getPorDisponibili());
        contatoreNavi[1].setText("Corazzate rimaste: " + insiemeNavi.getCorDisponibili());
        contatoreNavi[2].setText("Incrociatori rimasti: " + insiemeNavi.getIncDisponibili());
        contatoreNavi[3].setText("Torpedinieri rimasti: " + insiemeNavi.getTorDisponibili());
    }

    private Posizione firstPos;
    private Posizione secondPos;
    private boolean isSelecting = false;
    private boolean isPlaying = false;
    private Boolean isYourTurn = Boolean.FALSE;

    private Client client;
    private Server server;
    private int porta;
    private String indirizzoIP;
    private boolean isHost;

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton bottonePremuto = (JButton) e.getSource();
        if(!isPlaying){
            //Controllo posizione bottone premuto
            if (!isSelecting) {
                firstPos = pn.posizioneBottonePremuto(bottonePremuto);
                System.out.println(firstPos);
                if (firstPos != null) {
                    isSelecting = true;
                }
            } else {
                secondPos = pn.posizioneBottonePremuto(bottonePremuto);
                if (secondPos != null) {
                    isSelecting = false;
                }
            }

            //Controllo validità del posizionamento, controllo collisioni e posizionamento
            if (!isSelecting && firstPos != null && secondPos != null) {
                pn.controlloValiditaAzione(firstPos, secondPos);
                impostaNavi(contatoreNaviPlayerLabel);
            }
        } else{
            //Gioco effettivo
            Posizione posizioneSparo = posizioneBottonePremuto(bottonePremuto);
            if(isHost){ //GIOCA L'HOST
                if(isYourTurn){
                    posizioneSparo = posizioneBottonePremuto(bottonePremuto);
                    try {
                        spara(posizioneSparo);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
            }else{ //GIOCA IL CLIENT
                if(isYourTurn){
                    try {
                        spara(posizioneSparo);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        }
    }

    public Posizione posizioneBottonePremuto(JButton bottonePremuto){
        for (int y = 0; y < opponentButtons.length; y++) {
            for (int x = 0; x < opponentButtons[y].length; x++) {
                if(bottonePremuto == opponentButtons[x][y]){
                    return new Posizione(y, x);
                }
            }
        }
        return null;
    }
    private void spara(Posizione posizioneSparo) throws IOException {
        if(isHost){
            server.mandaSparo(posizioneSparo);
        }else{
            client.mandaSparo(posizioneSparo);
        }
    }
    public void setYourTurn(Boolean yourTurn) {
        isYourTurn = yourTurn;
    }
    public static void main(String[] args) {
        new BattagliaNavale();
    }
}

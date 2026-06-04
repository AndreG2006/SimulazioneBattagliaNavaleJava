import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DialogSceltaHost extends JDialog{

    private boolean isHost;
    private int porta;
    private String indirizzoIP;
    public DialogSceltaHost(JFrame frame){
        super(frame, true);
        setSize(300, 150);

        JPanel mainPanel = new JPanel(new GridLayout(2,1));
        add(mainPanel);

        JPanel panelScritta = new JPanel();
        JLabel labelScritta = new JLabel("Vuoi fare da host o da client?");
        mainPanel.add(panelScritta);
        panelScritta.add(labelScritta);

        JPanel panelBottoni = new JPanel();
        JButton buttonHost = new JButton("HOST");
        JButton buttonClient = new JButton("CLIENT");

        mainPanel.add(panelBottoni);
        panelBottoni.add(buttonHost);
        panelBottoni.add(buttonClient);

        buttonHost.addActionListener(e -> {
            isHost = true;
            porta = Integer.parseInt(JOptionPane.showInputDialog("Inserisci la porta:"));
            if(porta != 0){
                dispose();
            }
        });

        buttonClient.addActionListener(e ->  {
            isHost = false;
            porta = Integer.parseInt(JOptionPane.showInputDialog("Inserisci la porta:"));
            indirizzoIP = JOptionPane.showInputDialog("Inserisci l'indirizzo':");
            if(porta != 0 && indirizzoIP != null){
                dispose();
            }
        });

        setVisible(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public int getPorta() {
        return porta;
    }
    public String getIndirizzoIP() {
        return indirizzoIP;
    }
    public boolean isHost() {
        return isHost;
    }
}

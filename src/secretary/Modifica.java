package secretary;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import secretary.closereservation.ConfirmCloseReservation;
import secretary.confirmreservation.ConfermaPrenotazione;
import secretary.entryday.ModificaDataIngresso;
import secretary.exitdate.ModificaDurataSoggiorno;
import secretary.exitdate.NewData;
import secretary.mainview.SceltaOpzione;
import secretary.modifyboardtype.ModifyBoardType;
import secretary.modifypassword.ModificaPassword;
import secretary.modifypersonsinroom.AddRemovePerson;
import secretary.staysupplement.AddStaySupplement;

/**
 * 
 * emanu.
 *
 */
public class Modifica {
    private JFrame frame;
    private JPanel panel;
    private JPanel southPanel;
    private JCheckBox checkSeleziona;
    private JCheckBox checkModificaSogg;
    private JCheckBox checkPassword;
    private JCheckBox checkConfermaPrenotazione;
    private JCheckBox checkModificaIng;
    private JCheckBox checkBoardType;
    private JCheckBox checkAddInRoom;
    private JCheckBox checkRemoveInRoom;
    private JCheckBox checkChiudiPrenotazione;
    private JCheckBox checkAddSoggiorno;
    private JCheckBox checkRemoveSoggiorno;
    private JButton indietro;
    private JButton ok;
    private Image backIcon;
    private Image okIcon;
    private Dimension screenSize;

    /**
     * 
     */
    public Modifica() {
        this.frame = new JFrame("Modifica");
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setSize(new Dimension(700, 500));
        this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.frame.setLocation((this.screenSize.width / 2) - (this.frame.getWidth() / 2),
                (this.screenSize.height / 2) - (this.frame.getHeight() / 2));
        this.panel = new JPanel(new GridLayout(5, 1));
        this.panel.setBackground(Color.CYAN);
        this.southPanel = new JPanel();
        this.southPanel.setBackground(Color.CYAN);
        this.checkSeleziona = new JCheckBox("Chiudi prenotazione");
        this.checkSeleziona.setBackground(Color.cyan);
        this.checkModificaSogg = new JCheckBox("Modifica data uscita");
        this.checkModificaSogg.setBackground(Color.cyan);
        this.checkModificaSogg.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new NewData("Modifica durata soggiorno");
        });
        this.checkPassword = new JCheckBox("Modifica Password");
        this.checkPassword.setBackground(Color.cyan);
        this.checkPassword.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new ModificaPassword();
        });
        this.checkConfermaPrenotazione = new JCheckBox("Conferma Prenotazione");
        this.checkConfermaPrenotazione.setBackground(Color.cyan);
        this.checkConfermaPrenotazione.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new ConfermaPrenotazione("Conferma prenotazione");
        });
        this.checkModificaIng = new JCheckBox("Modifica data ingresso");
        this.checkModificaIng.setBackground(Color.cyan);
        this.checkModificaIng.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new ModificaDataIngresso("Modifica data ingresso");
        });
        this.checkBoardType = new JCheckBox("Modifica Tipo Pensione");
        this.checkBoardType.setBackground(Color.CYAN);
        this.checkBoardType.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new ModifyBoardType("Modifica tipo pensione");
        });
        this.checkAddInRoom = new JCheckBox("Aggiungi persone in stanza");
        this.checkAddInRoom.setBackground(Color.cyan);
        this.checkAddInRoom.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new AddRemovePerson("Aggiungi persone in stanza");
        });
        this.checkRemoveInRoom = new JCheckBox("Rimuovi persone in stanza");
        this.checkRemoveInRoom.setBackground(Color.cyan);
        this.checkRemoveInRoom.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new AddRemovePerson("Rimuovi persone in stanza");
        });
        this.checkChiudiPrenotazione = new JCheckBox("Chiudi Prenotazione");
        this.checkChiudiPrenotazione.setBackground(Color.CYAN);
        this.checkChiudiPrenotazione.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new ConfirmCloseReservation("Chiudi prenotazione");
        });
        this.checkAddSoggiorno = new JCheckBox("Aggiungi supplemento soggiorno");
        this.checkAddSoggiorno.setBackground(Color.CYAN);
        this.checkAddSoggiorno.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new AddStaySupplement("Aggiungi/Rimuovi supplemento in una camera");
        });

        this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
        this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
        this.indietro = new JButton("");
        this.indietro.setIcon(new ImageIcon(this.backIcon));
        this.ok = new JButton("");
        this.ok.setIcon(new ImageIcon(this.okIcon));
        this.panel.add(this.checkModificaSogg);
        this.panel.add(this.checkModificaIng);
        this.panel.add(this.checkConfermaPrenotazione);
        this.panel.add(this.checkChiudiPrenotazione);
        this.panel.add(this.checkAddInRoom);
        this.panel.add(this.checkRemoveInRoom);
        this.panel.add(this.checkAddSoggiorno);
        this.panel.add(this.checkPassword);
        this.southPanel.add(this.indietro);
        this.southPanel.add(this.ok);
        this.indietro.addActionListener(b -> {
            this.frame.setVisible(false);
            new SceltaOpzione();
        });
        this.frame.getContentPane().add(this.panel);
        this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
        this.frame.setResizable(false);
        this.frame.setVisible(true);
    }

    /**
     * 
     * @param args
     */
    public static void main(final String[] args) {
        new Modifica();
    }

}

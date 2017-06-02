package gui.secretary.documentamplate;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.util.Optional;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gui.secretary.Modifica;
import gui.secretary.mainview.SceltaOpzione;
import hotelmaster.reservations.Client;
import hotelmaster.structure.Hotel;

/**
 * 
 * Here, the secretary, will put the number of a specific document.
 *
 */
public abstract class DocumentTemplate {
    private JFrame frame;
    private JPanel panel;
    private JPanel southPanel;
    private JLabel label;
    private JButton conferma;
    private JButton annulla;
    private JButton esci;
    private JTextField text;
    private String risp;
    private Dimension screenSize;
    private Image ok;
    private Image exit;
    private Image backIcon;
    private GridBagConstraints grid;

    // CHECKSTYLE:OFF: MagicNumber
    /**
     * when the secretary insert the number of document, if that document exist,
     * then will open a new frame.
     */
    public abstract void nextOperations(final String document);

    /**
     * 
     * @param testo
     *            is the text of the frame
     */
    public DocumentTemplate(final String testo) {
        this.frame = new JFrame(testo);
        this.frame.setSize(new Dimension(900, 200));
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.frame.setLocation((this.screenSize.width / 2) - (this.frame.getWidth() / 2),
                (this.screenSize.height / 2) - (this.frame.getHeight() / 2));
        this.ok = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
        this.exit = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
        this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
        this.panel = new JPanel(new GridBagLayout());
        this.panel.setBackground(Color.CYAN);
        this.grid = new GridBagConstraints();
        this.southPanel = new JPanel();
        this.southPanel.setBackground(Color.cyan);
        this.label = new JLabel("Inserisci numero di documento");
        Font font = new Font("Baskerville", Font.HANGING_BASELINE, 25);
        this.label.setFont(font);
        this.grid.gridx = 0;
        this.grid.gridy = 0;
        this.grid.insets = new Insets(10, 10, 10, 10);
        this.panel.add(this.label, this.grid);
        this.text = new JTextField(20);
        this.text.setBackground(Color.yellow);
        this.grid.gridx = 1;
        this.grid.gridy = 0;
        this.panel.add(this.text, this.grid);
        this.conferma = new JButton("");
        this.conferma.setIcon(new ImageIcon(this.ok));
        this.esci = new JButton("");
        this.esci.setIcon(new ImageIcon(this.exit));
        this.annulla = new JButton("");
        this.annulla.setIcon(new ImageIcon(this.backIcon));
        this.annulla.addActionListener(e -> {
            this.frame.setVisible(false);
            new Modifica();
        });
        this.esci.addActionListener(e -> {
            this.frame.setVisible(false);
            new SceltaOpzione();
        });
        this.conferma.addActionListener(e -> {
            if (this.text.getText().length() == 0) {
                JOptionPane.showMessageDialog(this.frame, "Inserisci un numero di documento valido!",
                        "Errore inserimento", JOptionPane.ERROR_MESSAGE);
            } else {
                int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di voler procedere?", "Conferma",
                        JOptionPane.YES_OPTION);
                if (risp == JOptionPane.YES_OPTION) {
                    this.risp = this.text.getText().toString();
                    System.out.println("inputed: " + this.risp);
                    System.out.println(Hotel.instance().getClientView());
                    System.out.println(Hotel.instance().getStayView());
                    Optional<Client> opt = Hotel.instance().getClientView().stream()
                            .filter(client -> client.getDocument().equals(this.risp)).findAny();
                    System.out.println(opt.isPresent());
                    if (opt.isPresent()) {
                        this.frame.setVisible(false);
                        this.nextOperations(this.risp);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Errore", "Errore", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        this.southPanel.add(this.annulla);
        this.southPanel.add(this.esci);
        this.southPanel.add(this.conferma);
        this.frame.getContentPane().add(this.panel);
        this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
        this.frame.setResizable(false);
        this.frame.setVisible(true);
    }

    public static void main(final String[] args) {

    }

}

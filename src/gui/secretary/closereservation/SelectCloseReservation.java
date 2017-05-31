package gui.secretary.closereservation;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import gui.secretary.mainview.SceltaOpzione;
import hotelmaster.reservations.InactiveStayManager;
import hotelmaster.reservations.Occupation;
import hotelmaster.reservations.Stay;
import hotelmaster.structure.Hotel;

/**
 * 
 * here the secretary can choose a reservation to delete.
 *
 */
public class SelectCloseReservation {
    private JFrame frame;
    private JPanel panel;
    private JPanel southPanel;
    private Dimension screenSize;
    private Image ok;
    private Image exitIcon;
    private JButton conferma;
    private JButton esci;
    private String doc;
    private Font font;

    // CHECKSTYLE:OFF: MagicNumber
    /**
     * Show all rooms that a person has reserved.
     * 
     * @param documento
     *            number of a document of a client
     */
    public SelectCloseReservation(String documento) {
        this.doc = documento;
        this.frame = new JFrame();
        this.frame.setSize(new Dimension(600, 500));
        this.panel = new JPanel();
        this.panel.setBackground(Color.cyan);
        this.southPanel = new JPanel();
        this.southPanel.setBackground(Color.cyan);
        this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
                (this.screenSize.height / 2) - (this.frame.getHeight() / 2));
        this.font = new Font("Baskerville", Font.HANGING_BASELINE, 30);
        for (Occupation occupazione : Hotel.instance().getStayView().stream()
                .filter(stay -> stay.getClient().getDocument().equals(this.doc)).findFirst().get()
                .getOccupationsView()) {
            JLabel label = new JLabel(occupazione.getRoom().getID().getFullID());
            label.setFont(font);
            this.panel.add(label);
        }

        this.ok = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
        this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
        this.conferma = new JButton("");
        this.conferma.setIcon(new ImageIcon(this.ok));
        this.esci = new JButton("");
        this.esci.setIcon(new ImageIcon(this.exitIcon));
        this.southPanel.add(this.esci);
        this.southPanel.add(this.conferma);
        this.conferma.addActionListener(e -> {
            int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi annullare la prenotazione?", "Conferma",
                    JOptionPane.YES_OPTION);
            if (risp == JOptionPane.YES_OPTION) {
                Stay soggiorno = Hotel.instance().getStayView().stream()
                        .filter(sogg -> sogg.getClient().getDocument().equals(this.doc)).findFirst().get();
                ((InactiveStayManager) soggiorno.getStayManager()).checkin();
                this.frame.setVisible(false);
                this.frame.dispose();
                new SceltaOpzione();
            }
        });
        this.esci.addActionListener(e -> {
            this.frame.setVisible(false);
            this.frame.dispose();
            new SceltaOpzione();
        });
        this.frame.getContentPane().add(this.panel);
        this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
        this.frame.setResizable(false);
        this.frame.setVisible(true);
    }

    public static void main(final String[] args) {

    }

}

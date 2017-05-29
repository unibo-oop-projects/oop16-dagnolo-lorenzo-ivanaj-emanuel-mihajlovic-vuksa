package secretary.staysupplement;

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

import hotelmaster.reservations.Client;
import hotelmaster.reservations.StayState;
import hotelmaster.structure.Hotel;
import secretary.documentamplate.DocumentTemplate;
import secretary.mainview.SceltaOpzione;

/**
 * 
 * @author emanu
 *
 */
public class AddStaySupplement extends DocumentTemplate {
    /**
     * 
     * @param testo
     */
    public AddStaySupplement(final String testo) {
        super(testo);
    }

    @Override
    public void nextOperations(final String document) {
        new ConfirmAddSupplement(document);
    }
}
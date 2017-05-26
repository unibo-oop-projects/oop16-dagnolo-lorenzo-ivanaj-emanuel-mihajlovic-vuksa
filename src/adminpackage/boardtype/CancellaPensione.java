package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class TipoDiPensioneDaCancellare {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JLabel label;
	private JComboBox<String> scelta;
	private JButton conferma;
	private JButton annulla;
	private JButton indietro;
	private Image ok;
	private Image exit;
	private Dimension screenSize;
	private Opzioni opz;
	private Image back;
	private SceltaTipoSoggiorno tipo;

	public TipoDiPensioneDaCancellare() {
		this.frame = new JFrame();
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(new Dimension(400, 300));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((this.screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.panel = new JPanel();
		this.panel.setBackground(Color.CYAN);
		this.southPanel = new JPanel();
		this.southPanel = new JPanel();
		this.southPanel.setBackground(Color.CYAN);
		this.conferma = new JButton("");
		this.annulla = new JButton("");
		this.indietro = new JButton("");
		this.ok = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.exit = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
		this.back = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.conferma.setIcon(new ImageIcon(this.ok));
		this.annulla.setIcon(new ImageIcon(this.exit));
		this.indietro.setIcon(new ImageIcon(this.back));
		this.conferma.addActionListener(a -> {
			if (this.scelta.getSelectedItem() == "") {
				JOptionPane.showMessageDialog(frame, "Non hai selezionato alcun elemento", "Errore",
						JOptionPane.ERROR_MESSAGE);
			}
			/*
			 * Qui faccio degli else if in base al GetSelectedIndex (della
			 * combobox "scelta")
			 */
		});
		this.annulla.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere uscire?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}
		});
		this.indietro.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Tornare indietro?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.tipo = new SceltaTipoSoggiorno();
			}
		});
		this.scelta = new JComboBox<>(/* qui ci va l'array di stringhe */);
		this.label = new JLabel("Seleziona il tipo di soggiorno da cancellare");
		this.southPanel.add(this.indietro);
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.conferma);
		this.panel.add(this.label);
		this.panel.add(this.scelta);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setVisible(true);
	}
}
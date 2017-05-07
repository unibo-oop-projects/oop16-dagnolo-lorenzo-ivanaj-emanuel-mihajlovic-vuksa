package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import GUIpackage.LogIn;

public class CancellaCamera {
	private JFrame frame;
	private JPanel panel;
	private JPanel southpanel;
	private JPanel northPanel;
	private JButton indietro;
	private JButton esci;
	private JButton cancella;
	private JLabel label;
	private JLabel labeltext;
	private JTextField text;
	private Image deleteIcon;
	private Image backIcon;
	private Image exitIcon;
	private Dimension screenSize;
	private LogIn log;
	private Opzioni opz;
	private Integer risp;
	private String conversione;

	public CancellaCamera() {
		this.frame = new JFrame("Hotel Master - Crea camera");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(500, 200);
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.panel = new JPanel(new GridLayout(1, 3));
		this.southpanel = new JPanel();
		this.northPanel = new JPanel();
		this.labeltext = new JLabel("Inserisci numero della camera da eliminare");
		this.text = new JTextField(3);
		this.deleteIcon = new ImageIcon(this.getClass().getResource("/icons/delete.png")).getImage();
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
		this.cancella = new JButton("");
		this.cancella.setIcon(new ImageIcon(deleteIcon));
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(backIcon));
		this.esci = new JButton("");
		this.esci.setIcon(new ImageIcon(exitIcon));

		this.cancella.addActionListener(a -> {
			this.conversione = this.text.getText();
			this.risp = Integer.parseInt(this.conversione);
			if (this.risp < 1 || this.risp > 200 || this.risp.equals(0) || this.risp.equals(0)) {
				JOptionPane.showMessageDialog(this.frame, "Inserisci un numero di camera compreso tra 1 e 200!",
						"Errore cancellazione camera", JOptionPane.ERROR_MESSAGE);
				this.text.setBackground(Color.RED);
			} else {
				this.text.setBackground(Color.GREEN);
				JOptionPane.showConfirmDialog(this.frame,
						"Vuoi confermare la cancellazzione della camera " + this.risp + "?", "Conferma",
						JOptionPane.YES_OPTION);
			}
		});
		this.indietro.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere tornare indietro?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}
		});
		this.esci.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere disconnettere?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.log = new LogIn();
			}
		});
		this.label = new JLabel("Numero camere totali: ");
		this.northPanel.add(this.labeltext);
		this.northPanel.add(this.text);
		this.frame.getContentPane().add(this.northPanel, BorderLayout.NORTH);
		this.southpanel.add(this.label);
		this.panel.add(this.indietro);
		this.panel.add(this.esci);
		this.panel.add(this.cancella);
		this.frame.getContentPane().add(this.southpanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.panel);
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new CancellaCamera();
	}
}
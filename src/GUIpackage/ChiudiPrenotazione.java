package GUIpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ChiudiPrenotazione {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JButton indietro;
	private JButton ok;
	private JButton esci;
	private Image backIcon;
	private Image okIcon;
	private Dimension screenSize;
	private JLabel label;
	private JTextField text;
	private Image exitIcon;
	private SceltaOpzione sceltaOpzione;
	private LogIn log;
	private Modifica modifica;
	private Integer risp;
	public ChiudiPrenotazione() {
		this.frame = new JFrame();
		this.panel = new JPanel();
		this.panel.setBackground(Color.CYAN);
		this.southPanel = new JPanel();
		this.southPanel.setBackground(Color.CYAN);
		this.frame.setSize(new Dimension(400, 300));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((this.screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
		this.label = new JLabel("Inserisci numero di documento");
		this.text = new JTextField(20);
		this.text.setBackground(Color.yellow);
		this.ok = new JButton("");
		this.ok.setIcon(new ImageIcon(this.okIcon));
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(this.backIcon));
		this.esci = new JButton("");
		this.esci.setIcon(new ImageIcon(this.exitIcon));
		this.ok.addActionListener(a -> {
			if (this.text.getText().length() == 0) {
				JOptionPane.showMessageDialog(frame, "Inserisci un numero di documento", "Errore inserimento",
						JOptionPane.ERROR_MESSAGE);
				this.text.setBackground(Color.red);
			} else {
				this.text.setBackground(Color.green);
				int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere chiudere la prenotazione?",
						"Chiusira prenotazione", JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					this.frame.setVisible(false);
					this.sceltaOpzione = new SceltaOpzione();
				}
			}
		});
		this.indietro.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Tornare indietro?", "", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.modifica = new Modifica();
			}
		});
		this.esci.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi davvero uscire?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.log = new LogIn();
			}
		});
		this.southPanel.add(this.indietro);
		this.southPanel.add(this.esci);
		this.southPanel.add(this.ok);
		this.panel.add(this.label);
		this.panel.add(this.text);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new ChiudiPrenotazione();

	}

}

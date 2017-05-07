package adminpackage;

import java.awt.BorderLayout;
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

public class SceltaCreazioneCamera {

	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox singola;
	private JCheckBox multiple;
	private Dimension screenSize;
	private JButton conferma;
	private JButton annulla;
	private Image exitIcon;
	private Image okIcon;
	private Opzioni opz;
	private AggiuntaCamera aggiuntacamera;
	private CreaCamera multipla;

	public SceltaCreazioneCamera() {
		this.frame = new JFrame("Hotel Master - Scelta creazione camere");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(new Dimension(300, 300));
		this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.panel = new JPanel(new GridLayout(2, 1));
		this.southPanel = new JPanel();
		this.singola = new JCheckBox("Crea singola camera");
		this.multiple = new JCheckBox("Crea più camere");
		this.conferma = new JButton("");
		this.conferma.setIcon(new ImageIcon(this.okIcon));
		this.conferma.addActionListener(a -> {
			if (this.singola.isSelected() && this.multiple.isSelected()) {
				JOptionPane.showMessageDialog(frame, "Seleziona solo una CheckBox", "Errore di selezione",
						JOptionPane.ERROR_MESSAGE);
			} else if (this.singola.isSelected()) {
				int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere creare una singola camera?",
						"Creazione singola camera", JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					this.frame.setVisible(false);
					this.aggiuntacamera = new AggiuntaCamera();
				}
				}else if(this.multiple.isSelected()){
					int risp2 = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere creare piu camere?",
							"Creazione singola camera", JOptionPane.YES_OPTION);
					if (risp2 == JOptionPane.YES_OPTION) {
						this.frame.setVisible(false);
					this.multipla = new CreaCamera();
				}
				this.frame.setVisible(false);
				// FRAME DELLA CREAZIONE SINGOLA CAMERA DA IMPLEMENTARE
			}
		});
		this.annulla = new JButton("");
		this.annulla.setIcon(new ImageIcon(this.exitIcon));
		this.annulla.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere tornare indietro?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}
		});
		this.panel.add(this.singola);
		this.panel.add(this.multiple);
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new SceltaCreazioneCamera();
	}
}

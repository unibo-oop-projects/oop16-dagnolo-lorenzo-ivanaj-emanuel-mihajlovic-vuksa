package adminpackage;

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

public class SceltaCreazioneRimozionePiano {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox aggiungi;
	private JCheckBox rimuovi;
	private Dimension screenSize;
	private JButton indietro;
	private Image backIcon;
	private Modifica modifica;
	private CreaPiano crea;
	private RimuoviPiano rimuovipiano;
	public SceltaCreazioneRimozionePiano() {
		this.frame = new JFrame("Hotel Master - Modifica");
		this.frame.setSize(new Dimension(350, 300));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.panel = new JPanel(new GridLayout(2, 1));
		this.panel.setBackground(Color.CYAN);
		this.southPanel = new JPanel();
		this.southPanel.setBackground(Color.CYAN);
		this.aggiungi = new JCheckBox("Aggiungi piano");
		this.aggiungi.setBackground(Color.cyan);
		this.aggiungi.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Aggiungere piano/i?", "Indietro", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.crea = new CreaPiano();
			}
		});
		this.rimuovi = new JCheckBox("Rimuovi piano");
		this.rimuovi.setBackground(Color.cyan);
		this.rimuovi.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Rimuovere piano/i?", "Indietro", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.rimuovipiano = new RimuoviPiano();
			}
		});
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.panel.add(this.aggiungi);
		this.panel.add(this.rimuovi);
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(this.backIcon));
		this.indietro.addActionListener(a -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Tornare indietro?", "Indietro", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.modifica = new Modifica();
			}
		});
		this.southPanel.add(this.indietro);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setVisible(true);
	}
	public static void main(String[] args){
		new SceltaCreazioneRimozionePiano();
	}
}

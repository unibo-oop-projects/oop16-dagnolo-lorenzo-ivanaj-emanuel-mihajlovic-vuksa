package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class SingolaModifica {
	private JFrame frame;
	private JPanel panel;
	private JPanel northPanel;
	private JPanel southPanel;
	private JTextField text;
	private JLabel label;
	private JButton conferma;
	private JButton Completa;
	private JButton indietro;
	private JButton esci;
	private JCheckBox balcone;
	private JCheckBox vista_mare;
	private JCheckBox televisione;
	private JCheckBox frigorifero;
	private JCheckBox minibar;
	private JCheckBox guardaroba;
	private JCheckBox lettoSingolo;
	private JCheckBox lettoMatrimoniale;
	private JCheckBox computer;
	private Dimension screenSize;
	private String conversione;
	private Integer risp;
	private Image okIcon;
	private Opzioni opz;
	private TipoLettoSingolo tipolettosingolo;
	private TipoLettoMatrimoniale tipolettomatrimoniale;
	private Image backIcon;
	private Image exitIcon;
	private Modifica modifica;

	public SingolaModifica() {
		this.frame = new JFrame("Modifica singola camera");
		this.frame.setSize(500, 400);
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.panel = new JPanel(new GridLayout(5, 2));
		this.panel.setBackground(Color.cyan);
		this.panel.setVisible(false);
		this.northPanel = new JPanel();
		this.southPanel = new JPanel();
		this.southPanel.setBackground(Color.CYAN);
		this.northPanel.setBackground(Color.CYAN);
		this.label = new JLabel("Inserisci numero della camera");
		this.text = new JTextField(3);
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
		this.conferma = new JButton("Conferma");
		this.Completa = new JButton("");
		this.Completa.setIcon(new ImageIcon(this.okIcon));
		this.Completa.setEnabled(false);
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(this.backIcon));
		this.esci = new JButton("");
		this.esci.setIcon(new ImageIcon(this.exitIcon));
		this.balcone = new JCheckBox("Balcone");
		this.balcone.setMnemonic(KeyEvent.VK_G);
		this.vista_mare = new JCheckBox("Vista Mare");
		this.vista_mare.setMnemonic(KeyEvent.VK_G);
		this.televisione = new JCheckBox("Televisione");
		this.televisione.setMnemonic(KeyEvent.VK_G);
		this.frigorifero = new JCheckBox("Frigorifero");
		this.frigorifero.setMnemonic(KeyEvent.VK_G);
		this.minibar = new JCheckBox("Minibar");
		this.minibar.setMnemonic(KeyEvent.VK_G);
		this.guardaroba = new JCheckBox("Guardaroba");
		this.guardaroba.setMnemonic(KeyEvent.VK_G);
		this.lettoSingolo = new JCheckBox("Letto Singolo");
		this.lettoSingolo.setMnemonic(KeyEvent.VK_G);
		this.lettoSingolo.addActionListener(a -> {
			this.tipolettosingolo = new TipoLettoSingolo();
		});
		this.lettoMatrimoniale = new JCheckBox("Letto Matrimoniale");
		this.lettoMatrimoniale.addActionListener(b -> {
			this.tipolettomatrimoniale = new TipoLettoMatrimoniale();
		});
		this.lettoMatrimoniale.setMnemonic(KeyEvent.VK_G);
		this.computer = new JCheckBox("Computer");
		this.computer.setMnemonic(KeyEvent.VK_G);
		this.conferma.addActionListener(b -> {
			this.conversione = this.text.getText();
			int conv = Integer.parseInt(this.conversione);
			System.out.println(conv);
			this.risp = Integer.parseInt(this.conversione);
			// qui metterò il numero massimo di camere
			// controllare anche se non viene inserito niente
			if (this.risp < 1 || this.risp > 200) {
				JOptionPane.showMessageDialog(frame,
						"Numero di camera non valida, inserisci un numero di camera valido", "Errore login",
						JOptionPane.ERROR_MESSAGE);
			} else {
				int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi modificare la camera " + this.risp + " ?",
						"Conferma", JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					this.Completa.setEnabled(true);
					this.panel.setVisible(true);
				}
			}
		});
		this.Completa.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Vuoi confermare le modifiche della camera " + this.risp + " ?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				if (this.balcone.isSelected()) {
					System.out.println("Balcone");
				}
				if (this.vista_mare.isSelected()) {
					System.out.println("Vista mare");
				}
				if (this.televisione.isSelected()) {
					System.out.println("televisione");
				}
				if (this.frigorifero.isSelected()) {
					System.out.println("frigorifero");
				}
				if (this.minibar.isSelected()) {
					System.out.println("minibar");
				}
				if (this.guardaroba.isSelected()) {
					System.out.println("guardaroba");
				}
				if (this.lettoSingolo.isSelected()) {
					System.out.println("letto singolo");
				}
				if (this.lettoMatrimoniale.isSelected()) {
					System.out.println("letto matrimoniale");
				}
				if (this.computer.isSelected()) {
					System.out.println("computer");
				}
			}
		});
		this.indietro.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi confermare tornare indietro ?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.modifica = new Modifica();
			}
		});
		this.esci.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi confermare di uscire ?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}
		});
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.northPanel.add(this.label);
		this.northPanel.add(this.text);
		this.northPanel.add(this.conferma);
		this.panel.add(this.balcone);
		this.panel.add(this.vista_mare);
		this.panel.add(this.televisione);
		this.panel.add(this.frigorifero);
		this.panel.add(this.minibar);
		this.panel.add(this.guardaroba);
		this.panel.add(this.lettoSingolo);
		this.panel.add(this.lettoMatrimoniale);
		this.panel.add(this.computer);
		this.southPanel.add(this.indietro);
		this.southPanel.add(this.esci);
		this.southPanel.add(this.Completa);
		this.frame.getContentPane().add(this.northPanel, BorderLayout.NORTH);
		this.frame.getContentPane().add(this.panel);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new SingolaModifica();
	}
}
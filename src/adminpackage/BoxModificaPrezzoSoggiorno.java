package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class BoxModificaPrezzoSoggiorno {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JButton conferma;
	private JButton annulla;
	private JButton indietro;
	private JTextField textPrezzo;
	private JComboBox<String> comboSupp;
	private JLabel labelPrezzo;
	private JLabel labelSupp;
	private String rispPrezzo;
	private Integer prezzoSupp;
	private Image ok;
	private Image exit;
	private Dimension screenSize;
	private GridBagConstraints grid;
	private Opzioni opz;
	private Image back;
	private SceltaTipoSoggiorno tipo;

	public BoxModificaPrezzoSoggiorno() {
		this.frame = new JFrame();
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(new Dimension(500, 200));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((this.screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));

		this.panel = new JPanel(new GridBagLayout());
		this.grid = new GridBagConstraints();
		this.panel.setBackground(Color.cyan);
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
			// DIVERSI CONTROLLI DA FARE QUI
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere modificare....?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}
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
		this.labelSupp = new JLabel("Scegli il tipo di soggiorno a cui modificare il prezzo");
		this.grid.gridx = 0;
		this.grid.gridy = 0;
		this.grid.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.labelSupp, this.grid);
		this.comboSupp = new JComboBox<>();
		this.grid.gridx = 1;
		this.grid.gridy = 0;
		this.grid.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.comboSupp, this.grid);
		this.labelPrezzo = new JLabel("Inserisci il nuovo prezzo");
		this.grid.gridx = 0;
		this.grid.gridy = 1;
		this.grid.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.labelPrezzo, this.grid);
		this.textPrezzo = new JTextField(5);
		this.textPrezzo.setBackground(Color.YELLOW);
		this.grid.gridx = 1;
		this.grid.gridy = 1;
		this.grid.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.textPrezzo, this.grid);
		this.southPanel.add(this.indietro);
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setVisible(true);
	}
}
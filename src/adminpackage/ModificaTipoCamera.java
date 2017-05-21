package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Toolkit;
import java.util.stream.Collectors;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.structure.Hotel;

/*Da fare i controlli se non viene inserito niente nelle textField*/
public class ModificaTipoCamera {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JComboBox<String> descrizione;
	private JTextField textLettiSingoli;
	private JTextField textLettiMatrimoniali;
	private JTextField textPrezzo;
	private JTextField TextExtra;
	private JLabel labelDescrizione;
	private JLabel labelPrezzo;
	private JLabel labelSingolo;
	private JLabel labelMatrimoniale;
	private JLabel labelExtra;
	private JButton conferma;
	private JButton annulla;
	private GridBagConstraints grid;
	private Dimension screenSize;
	private Image okIcon;
	private Image backIcon;
	private String rispSupp;
	private String rispPrezzo;
	private Integer rispLetti;
	private Integer risprezzo;
	private Integer rispsingolo;
	private Integer rispmatrimoniale;
	private Integer cont;
	private String[] str;
	private Opzioni opz;
	private GridBagConstraints grid1;
	private Modifica indietro;

	public ModificaTipoCamera() {
		this.frame = new JFrame("Tipo Camera");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(new Dimension(600, 300));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		Hotel.instance().getPriceView(RoomTypePriceDescriber.class).forEach(type -> System.out.println(type.getDescription()));;
		this.str = Hotel.instance().getPriceView(RoomTypePriceDescriber.class).stream().map(type -> type.getDescription()).collect(Collectors.toList())
				.toArray(new String[Hotel.instance().getPriceView(RoomTypePriceDescriber.class).size()]);
		this.panel = new JPanel(new GridBagLayout());
		this.grid1 = new GridBagConstraints();
		this.panel.setBackground(Color.CYAN);
		this.southPanel = new JPanel();
		this.southPanel.setBackground(Color.cyan);
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/add.png")).getImage();
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.conferma = new JButton("");
		this.annulla = new JButton("");
		this.conferma.setIcon(new ImageIcon(this.okIcon));
		this.annulla.setIcon(new ImageIcon(this.backIcon));
		this.grid = new GridBagConstraints();
		this.labelDescrizione = new JLabel("Scegli tipo di camera");
		this.grid1.gridx = 0;
		this.grid1.gridy = 0;
		this.grid1.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.labelDescrizione, this.grid1);
		this.descrizione = new JComboBox<>(this.str);
		this.descrizione.setBackground(Color.yellow);
		this.grid1.gridx = 1;
		this.grid1.gridy = 0;
		this.grid1.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.descrizione, this.grid1);
		this.labelSingolo = new JLabel("Inserisci numero posti letto");
		this.grid1.gridx = 0;
		this.grid1.gridy = 1;
		this.grid1.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.labelSingolo, this.grid1);
		this.textLettiSingoli = new JTextField(5);
		this.textLettiSingoli.setBackground(Color.yellow);
		this.grid1.gridx = 1;
		this.grid1.gridy = 1;
		this.grid1.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.textLettiSingoli, this.grid1);
		this.labelExtra = new JLabel("Inserisci prezzo per persone mancanti");
		this.grid1.gridx = 0;
		this.grid1.gridy = 2;
		this.grid1.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.labelExtra, this.grid1);
		this.TextExtra = new JTextField(5);
		this.TextExtra.setBackground(Color.YELLOW);
		this.grid1.gridx = 1;
		this.grid1.gridy = 2;
		this.grid1.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.TextExtra, this.grid1);
		this.labelPrezzo = new JLabel("Inserisci numero prezzo camera");
		this.grid1.gridx = 0;
		this.grid1.gridy = 3;
		this.grid1.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.labelPrezzo, this.grid1);
		this.textPrezzo = new JTextField(5);
		this.textPrezzo.setBackground(Color.YELLOW);
		this.grid1.gridx = 1;
		this.grid1.gridy = 3;
		this.grid1.insets = new Insets(10, 10, 10, 10);
		this.panel.add(this.textPrezzo, this.grid1);
		this.conferma.addActionListener(b -> {
			this.rispSupp = (String) this.descrizione.getSelectedItem();
			this.rispPrezzo = this.textPrezzo.getText();
			this.risprezzo = Integer.parseInt(this.rispPrezzo);
			if (this.descrizione.getSelectedItem() == "Camera Singola") {
				this.rispLetti = Integer.parseInt(this.textLettiSingoli.getText());
				this.cont = this.rispLetti;
			} else if (this.descrizione.getSelectedItem() == "Camera Matrimoniale") {
				this.rispmatrimoniale = Integer.parseInt(this.textLettiMatrimoniali.getText());
				this.cont = this.rispmatrimoniale;
			} else if (this.descrizione.getSelectedItem() == "Camera Famigliare") {
				this.rispLetti = Integer.parseInt(this.textLettiSingoli.getText());
				this.rispmatrimoniale = Integer.parseInt(this.textLettiMatrimoniali.getText());
				this.cont = this.rispLetti + this.rispmatrimoniale;
			}
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Sei sicuro di volere conferma la creazione di " + this.descrizione.getSelectedItem() + " con "
							+ this.cont + " letti al prezzo di " + this.risprezzo + " ?",
					"Uscita", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {

				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}

		});
		this.annulla.addActionListener(a -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere tornare indietro?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.indietro = new Modifica();
			}
		});
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.panel);
		this.frame.setResizable(false);
		this.frame.setVisible(true);

	}

	public static void main(String[] args) {
		new ModificaTipoCamera();
	}
}

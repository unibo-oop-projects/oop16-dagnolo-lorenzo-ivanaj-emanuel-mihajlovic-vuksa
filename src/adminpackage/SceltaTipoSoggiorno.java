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

public class SceltaTipoSoggiorno {

	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox cancella;
	private JCheckBox prezzo;
	private JButton conferma;
	private JButton annulla;
	private JButton indietro;
	private Dimension screenSize;
	private Image ok;
	private Image exit;
	private BoxModificaPrezzoSoggiorno boxprezzo;
	private TipoDiPensioneDaCancellare tipodipensionedacancellare;
	private TipoSoggiorno tiposogg;
	private Image back;
	private Opzioni opz;
	private TipoSoggiorno tipo;

	public SceltaTipoSoggiorno() {

		this.frame = new JFrame("Scelta del tipo di pensione");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(new Dimension(400, 300));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((this.screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));

		this.panel = new JPanel(new GridLayout(2, 1));
		this.southPanel = new JPanel();
		this.southPanel.setBackground(Color.CYAN);
		this.ok = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.exit = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
		this.back = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.conferma = new JButton("");
		this.conferma.setIcon(new ImageIcon(this.ok));
		this.annulla = new JButton("");
		this.annulla.setIcon(new ImageIcon(this.exit));
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(this.back));
		this.cancella = new JCheckBox("Scegli il tipo di pensione da cancellare");
		this.cancella.setBackground(Color.cyan);
		this.panel.add(this.cancella);
		this.prezzo = new JCheckBox("Modifica il prezzo di un tipo di soggiorno");
		this.prezzo.setBackground(Color.cyan);
		this.conferma.addActionListener(a -> {
			if (this.cancella.isSelected() && this.prezzo.isSelected()) {
				JOptionPane.showMessageDialog(frame, "Seleziona solo 1 opzione", "Errore nella selezione",
						JOptionPane.ERROR_MESSAGE);
			} else if (this.prezzo.isSelected()) {
				int risp = JOptionPane.showConfirmDialog(this.frame,
						"Vuoi modificare il prezzo di un tipo di soggiorno?", "Conferma", JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					this.frame.setVisible(false);
					this.boxprezzo = new BoxModificaPrezzoSoggiorno();
				}

			} else if (this.cancella.isSelected()) {
				int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi cancellare un tipo di soggiorno?",
						"Conferma", JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					this.frame.setVisible(false);
					this.tipodipensionedacancellare = new TipoDiPensioneDaCancellare();
				}
			}
		});
		this.annulla.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sicuro di volere uscire?", "Conferma",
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
				this.tipo = new TipoSoggiorno();
			}
		});
		this.panel.add(this.prezzo);
		this.southPanel.add(this.indietro);
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setVisible(true);
	}
	public static void main(String[] args){
		new SceltaTipoSoggiorno();
	}
}
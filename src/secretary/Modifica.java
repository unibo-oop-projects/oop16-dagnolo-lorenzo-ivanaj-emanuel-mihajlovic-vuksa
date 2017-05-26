package GUIpackage;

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

public class Modifica{
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox checkSeleziona;
	private JCheckBox checkModificaSogg;
	private JButton indietro;
	private JButton ok;
	private Image backIcon;
	private Image okIcon;
	private Dimension screenSize;
	private ChiudiPrenotazione chiudiprenotazione;
	private ModificaDurataSoggiorno modificaduratasogg;
	private SceltaOpzione sceltaopzioni;

	public Modifica() {
		this.frame = new JFrame("Modifica");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(new Dimension(400,200));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((this.screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.panel = new JPanel(new GridLayout(2,1));
		this.southPanel = new JPanel();
		this.checkSeleziona = new JCheckBox("Chiudi prenotazione");
		this.checkModificaSogg = new JCheckBox("Modifica durata soggiorno");
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(this.backIcon));
		this.ok = new JButton("");
		this.ok.setIcon(new ImageIcon(this.okIcon));
		this.panel.add(this.checkModificaSogg);
		this.panel.add(this.checkSeleziona);
		this.southPanel.add(this.indietro);
		this.southPanel.add(this.ok);
		this.ok.addActionListener(a -> {
			if(this.checkModificaSogg.isSelected() && this.checkSeleziona.isSelected()){
				JOptionPane.showMessageDialog(frame,
					    "Seleziona solo 1 opzione",
					    "Errore selezione",
					    JOptionPane.ERROR_MESSAGE);
			}else if(this.checkModificaSogg.isSelected()){
				int risp = JOptionPane.showConfirmDialog(this.frame, "Sicuro di volere modificare una durata di un soggiorno?", "",
						JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					this.frame.setVisible(false);
					this.modificaduratasogg = new ModificaDurataSoggiorno();
				}
			}else if(this.checkSeleziona.isSelected()){
				int risp = JOptionPane.showConfirmDialog(this.frame, "Sicuro di volere chiudere una prenotazione?", "",
						JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					this.frame.setVisible(false);
					this.chiudiprenotazione = new ChiudiPrenotazione();
				}
			}
		});
		this.indietro.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sicuro di volere tornare indietro?", "",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.sceltaopzioni = new SceltaOpzione();
			}
		});
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new Modifica();
	}

}

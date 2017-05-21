package adminpackage;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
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

public class Modifica {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox singola_camera;
	private JCheckBox tutte_le_camere;
	private JCheckBox tipoCamera;
	private JCheckBox supplementoCamera;
	private JCheckBox tipoSoggiorno;
	private JCheckBox supplementoSoggiorno;
	private JCheckBox creaTipoCamera;
	private JCheckBox persona;
	private JCheckBox piano;
	private JButton conferma;
	private JButton indietro;
	private Dimension screenSize;
	private Image okIcon;
	private SingolaModifica singola;
	private Integer cont;
	private Image backIcon;
	private Opzioni opz;
	private SupplementoCamera supp;
	private ModificaTipoCamera tipocamera;
	private TipoSoggiorno tipoSogg;
	private SupplementoSoggiorno suppSoggiorno;
	private CreazioneTipoCamera tipo;
	private SceltaCreazioneRimozionePiano scelta;

	public Modifica() {
		this.frame = new JFrame("Hotel Master - Modifica");
		this.frame.setSize(new Dimension(400, 400));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.panel = new JPanel(new GridLayout(0, 1));
		this.panel.setBackground(Color.CYAN);
		this.southPanel = new JPanel();
		this.southPanel.setBackground(Color.CYAN);
		this.singola_camera = new JCheckBox("Singola Camera");
		this.singola_camera.setBackground(Color.cyan);
		this.singola_camera.addActionListener(a -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi confermare la modifica di una camera?",
					"Conferma", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.singola = new SingolaModifica();
				this.frame.setVisible(false);
			}else{
				this.singola_camera.setSelected(false);
			}
		});
		this.tutte_le_camere = new JCheckBox("Tutte le camere");
		this.tutte_le_camere.setBackground(Color.cyan);
		this.tutte_le_camere.addActionListener(b -> {

		});
		this.tipoCamera = new JCheckBox("Tipo camera");
		this.tipoCamera.setBackground(Color.cyan);
		this.tipoCamera.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Vuoi confermare la creazione di un tipo di camera?", "Conferma", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.tipocamera = new ModificaTipoCamera();
			}else{
				this.tipoCamera.setSelected(false);
			}
		});
		this.supplementoCamera = new JCheckBox("Supplemento camera");
		this.supplementoCamera.setBackground(Color.cyan);
		this.supplementoCamera.addActionListener(d -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Vuoi confermare creazione di un supplmento per le camere?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.supp = new SupplementoCamera();
			}else{
				this.supplementoCamera.setSelected(false);
			}
		});
		this.tipoSoggiorno = new JCheckBox("Tipo soggiorno");
		this.tipoSoggiorno.setBackground(Color.cyan);
		this.tipoSoggiorno.addActionListener(e -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Vuoi confermare la modifica di un tipo di soggiorno?", "Conferma", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.tipoSogg = new TipoSoggiorno();
			}else{
				this.tipoSoggiorno.setSelected(false);
			}
		});
		this.supplementoSoggiorno = new JCheckBox("Supplemento soggiorno");
		this.supplementoSoggiorno.setBackground(Color.cyan);
		this.supplementoSoggiorno.addActionListener(f -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Vuoi confermare la creazione di un supplemento soggiorno?", "Conferma", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.suppSoggiorno = new SupplementoSoggiorno();
			}else{
				this.supplementoSoggiorno.setSelected(false);
			}
		});
		this.persona = new JCheckBox("Prezzo persone");
		this.persona.setBackground(Color.cyan);
		this.persona.addActionListener(g -> {
			//TO DO
		});
		this.piano = new JCheckBox("Aggiunti/Rimuovi piano");
		this.piano.setBackground(Color.cyan);
		this.piano.addActionListener(f -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Vuoi creare/rimuovere un piano?", "Conferma", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.scelta = new SceltaCreazioneRimozionePiano();
			}else{
				this.supplementoSoggiorno.setSelected(false);
			}
		});
		this.creaTipoCamera = new JCheckBox("Creazione tipo camera");
		this.creaTipoCamera.setBackground(Color.cyan);
		this.creaTipoCamera.addActionListener(h -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Vuoi creare un tipo camera?", "Conferma", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.tipo = new CreazioneTipoCamera();
			}else{
				this.supplementoSoggiorno.setSelected(false);
			}
		});
		this.panel.add(this.singola_camera);
		this.panel.add(this.tutte_le_camere);
		this.panel.add(this.tipoCamera);
		this.panel.add(this.supplementoCamera);
		this.panel.add(this.tipoSoggiorno);
		this.panel.add(this.supplementoSoggiorno);
		this.panel.add(this.persona);
		this.panel.add(this.piano);
		this.panel.add(this.creaTipoCamera);
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(this.backIcon));
		this.indietro.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere uscire?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}
		});
		this.southPanel.add(this.indietro);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.panel);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}
	public static void main(String[] args){
		new Modifica();
	}
}

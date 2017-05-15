package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AggiuntaCamera {
	private JFrame frame;
	private JPanel panel;
	private JPanel northPanel;
	private JPanel southPanel;
	private List<JCheckBox> list;
	private JButton conferma;
	private JButton annulla;
	private JButton esci;
	private JButton ok;
	private Dimension screenSize;
	private Image okIcon;
	private Image backIcon;
	private Image exitIcon;
	private JTextField text;
	private JLabel label;
	private Image confirmIcon;
	private SceltaCreazioneCamera scelta;
	private Integer numero;
	private Opzioni opz;
	public AggiuntaCamera() {
		this.frame = new JFrame();
		this.panel = new JPanel(new GridLayout(4, 1));
		this.northPanel = new JPanel();
		this.southPanel = new JPanel();
		this.panel.setBackground(Color.cyan);
		this.southPanel.setBackground(Color.cyan);
		this.northPanel.setBackground(Color.cyan);
		this.panel.setVisible(false);
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(500, 400);
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.list = new ArrayList<>();
		this.label = new JLabel("Inserisci numero della camera da creare");
		this.text = new JTextField(5);
		this.text.setBackground(Color.yellow);
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
		this.conferma = new JButton("");
		this.conferma.setIcon(new ImageIcon(this.okIcon));
		this.conferma.setEnabled(false);
		this.annulla = new JButton("");
		this.annulla.setIcon(new ImageIcon(this.backIcon));
		this.esci = new JButton("");
		this.esci.setIcon(new ImageIcon(this.exitIcon));
		this.ok = new JButton("Crea");
		this.ok.addActionListener(a -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere creare la camera numero "+this.text.getText()+" ?",
					"Creazione singola camera", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.numero = Integer.parseInt(this.text.getText());
				this.conferma.setEnabled(true);
				this.panel.setVisible(true);
				//qui farò un if che controlla se la camera esiste gia
			}
		});
		this.conferma.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere confermare la camera "+this.numero+" ?",
					"Creazione singola camera", JOptionPane.YES_OPTION);
		});
		this.annulla.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere tornare indietro ?",
					"Tornare indietro", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.scelta = new SceltaCreazioneCamera();
			}
		});
		this.esci.addActionListener(d -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere uscire ?",
					"Tornare indietro", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(true);
				this.opz = new Opzioni();
			}
		});
		/*
		 * Devo prendere tutti i valori delle checklist dal DB, poi fare un
		 * ciclo for -> this.panel.add(this.list.get(i))
		 */
		
		/*for (int i = 0; i < 4; i++) {
			this.panel.add(this.list.get(i));
		}*/
		// this.list.setCellRenderer(new CellRender());
		this.northPanel.add(this.label);
		this.northPanel.add(this.text);
		this.northPanel.add(this.ok);
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.esci);
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.northPanel, BorderLayout.NORTH);
		this.frame.getContentPane().add(this.panel);
		/*In base alle checkbox, decidere se fare una pack*/
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new AggiuntaCamera();
	}
}

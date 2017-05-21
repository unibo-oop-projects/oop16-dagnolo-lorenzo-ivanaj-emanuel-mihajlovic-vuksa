package adminpackage;

import java.awt.BorderLayout;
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

/**
 * In questa classe vengono elencate, con delle check box, le opzioni che si
 * possono aggiungere alle camere
 */
public class TutteModifiche {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JTextField text;
	private JLabel label;
	private JButton conferma;
	private JButton Completa;
	private Dimension screenSize;
	private Image okIcon;
	private Opzioni opz;

	/*
	 * List<JCheckBox> list = new ArrayList -> qui aggiungo le checkliste
	 * passatemi dal DB -> ciclo for this.panel.add(this.list.get(i))
	 */
	public TutteModifiche() {
		this.frame = new JFrame("Modifica tutte camere");
		this.frame.setSize(500, 400);
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.panel = new JPanel(new GridLayout(0, 1));
		this.panel.setVisible(false);
		this.southPanel = new JPanel();
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.Completa = new JButton("");
		this.Completa.setIcon(new ImageIcon(this.okIcon));
		this.Completa.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi modificare le camere ?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.southPanel.add(this.Completa);
				this.panel.setVisible(true);
			}
		});
		this.Completa.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi confermare le modifiche della camera ?",
					"Conferma", JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}
		});
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.panel);
		this.frame.setResizable(false);
		this.frame.setVisible(true);

	}
}
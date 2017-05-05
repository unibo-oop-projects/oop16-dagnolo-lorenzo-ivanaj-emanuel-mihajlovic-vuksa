package GUIpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import sun.util.calendar.JulianCalendar;

/**
 * In alto abbiamo i filtri che in base al numero delle persone, le camere,
 * vengono aggiornate. Cliccando sopra una camera, appare una JOption, che ti
 * avvisa se vuoi registrare/prenotare quella camera
 */

public class SceltaCamere {

	private JFrame frame;
	private JFrame frameReg;
	private List<JButton> button;
	private JButton indietro;
	private JButton esci;
	private JComboBox<Integer> boxAdulti;
	private JComboBox<Integer> boxRagazzi;
	private JComboBox<Integer> piani;
	private JPanel pannelloFiltri;
	private JPanel pannelloBottoni;
	private JPanel southPanel;
	private JLabel numeroPiano;
	private JLabel label_numero_Adulti;
	private JLabel label_numero_Ragazzi;
	private final Integer[] str;
	private LogIn log;
	private SceltaOpzione scelta;
	private FaseRegistrazione faseregistrazione;
	private Integer numAdulti;
	private Integer numRagazzi;
	private Integer[] strPiani;

	public SceltaCamere() {
		this.frame = new JFrame("Hotel Master");
		// this.frameReg = new JFrame("Hotel Master - Registrazione");
		// this.frame.setMinimumSize(new Dimension(800,800));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.pannelloFiltri = new JPanel(new GridLayout(1, 1));
		this.pannelloFiltri.setPreferredSize(new Dimension(0, 40));
		this.pannelloFiltri.setBackground(Color.CYAN);
		this.pannelloBottoni = new JPanel(new GridLayout(15, 10));
		this.southPanel = new JPanel();
		this.str = new Integer[] { 0, 1, 2, 3, 4, 5, 6 };
		this.strPiani = new Integer[] { 1, 2, 3, 4, 5, 6 };
		this.label_numero_Adulti = new JLabel("Numero adulti");
		this.label_numero_Adulti.setBorder(BorderFactory.createEmptyBorder(0, 60, 0, 0));
		this.label_numero_Ragazzi = new JLabel("Numero ragazzi");
		this.label_numero_Ragazzi.setBorder(BorderFactory.createEmptyBorder(0, 60, 0, 0));
		this.numeroPiano = new JLabel("Scegli il piano");
		this.numeroPiano.setBorder(BorderFactory.createEmptyBorder(0, 60, 0, 0));
		// RICHIAMERÒ UN METODO CHE MI RESTITUISCE UN ARRAY DI INTERI
		this.piani = new JComboBox<>(this.strPiani);
		this.boxAdulti = new JComboBox<Integer>(str);
		this.boxAdulti.addActionListener(a -> {
			this.numAdulti = (Integer) this.boxAdulti.getSelectedItem();
			System.out.println(this.numAdulti);
		});
		this.boxRagazzi = new JComboBox<Integer>(str);
		this.boxRagazzi.addActionListener(b -> {
			this.numRagazzi = (Integer) this.boxRagazzi.getSelectedItem();
			System.out.println(this.numRagazzi);
		});
		button = new ArrayList<>();
		for (int i = 1; i <= 200; i++) {
			JButton b = new JButton(String.valueOf(i));
			button.add(b);
			b.setBackground(Color.GREEN);
			b.addActionListener(a -> {
				int risp = JOptionPane.showConfirmDialog(this.frame,
						"Sei sicuro di voler registrare la camera " + b.getText() + "?", "Conferma",
						JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					b.setBackground(Color.RED);
				}
			});
			this.pannelloBottoni.add(b);
		}
		this.esci = new JButton("Esci");
		this.indietro = new JButton("Indietro");
		this.esci.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere uscire?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				// d = new frameCamere();
				this.log = new LogIn();
			}
		});
		this.indietro.addActionListener(e -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere tornare indietro?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.faseregistrazione = new FaseRegistrazione();
			}
		});
		this.southPanel.add(this.indietro);
		this.southPanel.add(this.esci);
		this.pannelloFiltri.add(this.label_numero_Adulti);
		this.pannelloFiltri.add(this.boxAdulti);
		this.pannelloFiltri.add(this.label_numero_Ragazzi);
		this.pannelloFiltri.add(this.boxRagazzi);
		this.pannelloFiltri.add(this.numeroPiano);
		this.pannelloFiltri.add(this.piani);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.pannelloFiltri, BorderLayout.NORTH);
		this.frame.getContentPane().add(this.pannelloBottoni);
		this.frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new SceltaCamere();
	}
}
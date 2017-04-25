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

public class sceltaCamere {

	private JFrame frame;
	private JFrame frameReg;
	private List<JButton> button;
	private JButton indietro;
	private JButton esci;
	private JComboBox<Integer> boxAdulti;
	private JComboBox<Integer> boxRagazzi;
	private JPanel pannelloFiltri;
	private JPanel pannelloBottoni;
	private JPanel southPanel;
	private JLabel label_numero_Adulti;
	private JLabel label_numero_Ragazzi;
	private JScrollPane scroll;
	private final Integer [] str;
	private logIn log;
	private sceltaOpzione scelta;
	private faseRegistrazione faseregistrazione;
	private Integer numAdulti;
	private Integer numRagazzi;
	
	public sceltaCamere() {
		this.frame = new JFrame("Hotel Master");
		//this.frameReg = new JFrame("Hotel Master - Registrazione");
		//this.frame.setMinimumSize(new Dimension(800,800));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.pannelloFiltri = new JPanel(new GridLayout(1,1));
		this.pannelloFiltri.setPreferredSize(new Dimension(0, 40));
		this.pannelloFiltri.setBackground(Color.CYAN);
		this.pannelloBottoni = new JPanel(new GridLayout(15,10));
		this.southPanel = new JPanel();
		this.str = new Integer []{ 0,1,2,3,4, 5, 6 };
		this.label_numero_Adulti = new JLabel("Numero adulti");
		this.label_numero_Adulti.setBorder(BorderFactory.createEmptyBorder(0,100,0,0));
		this.label_numero_Ragazzi = new JLabel("Numero ragazzi");
		this.label_numero_Ragazzi.setBorder(BorderFactory.createEmptyBorder(0,100,0,0));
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
		this.scroll = new JScrollPane(this.pannelloBottoni);
		button = new ArrayList<>();
		for(int i = 1;i <= 200;i++) {
			JButton b = new JButton(String.valueOf(i));
			button.add(b);
			b.setBackground(Color.GREEN);
			b.addActionListener(a -> {
				this.frame.setVisible(false);
				faseregistrazione = new faseRegistrazione();
			});
			this.pannelloBottoni.add(b);
		}
		
		this.esci = new JButton("Esci");
		this.indietro = new JButton("Indietro");
		
		this.esci.addActionListener(b -> {
			this.frame.setVisible(false);
			this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			this.log = new logIn();
		});
		
		this.southPanel.add(this.esci);
		this.pannelloFiltri.add(this.label_numero_Adulti);
		this.pannelloFiltri.add(this.boxAdulti);
		this.pannelloFiltri.add(this.label_numero_Ragazzi);
		this.pannelloFiltri.add(this.boxRagazzi);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.pannelloFiltri, BorderLayout.NORTH);
		this.frame.getContentPane().add(this.pannelloBottoni);
		this.frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		
		new sceltaCamere();

	}

}

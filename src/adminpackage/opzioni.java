package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import GUIpackage.logIn;
public class opzioni {
	private JFrame frame;
	private Dimension screenSize;
	private JPanel panel;
	private JPanel southPanel;
	private JButton creaCamera;
	private JButton cancellaCamera;
	private JButton creaAccount;
	private JButton cancellaAccount;
	private JButton modificaPrezzo;
	private JButton modificaCamera;
	private JButton storico;
	private JButton statistica;
	private JButton esci;
	private newAccount newaccount;
	private cancellaAccount cancella;
	private logIn log;
	public opzioni() {
		this.frame = new JFrame("Hotel Master - Amministratore");
		this.frame.setSize(new Dimension(600,500));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.screenSize = Toolkit.getDefaultToolkit ( ).getScreenSize ( );
		this.frame.setLocation ( ( screenSize.width / 2 ) - ( this.frame.getWidth ( ) / 2 ), (
		this.screenSize.height / 2 ) - ( this.frame.getHeight ( ) / 2 ) );
		this.panel = new JPanel(new GridLayout(4,2));
		this.southPanel = new JPanel();
		this.southPanel.setBackground(Color.CYAN);
		this.creaCamera = new JButton("Crea nuova camera");
		this.creaCamera.setBackground(Color.CYAN);
		this.cancellaCamera = new JButton("Cancella camera");
		this.cancellaCamera.setBackground(Color.CYAN);
		this.creaAccount = new JButton("Crea Account");
		this.creaAccount.setBackground(Color.CYAN);
		this.cancellaAccount = new JButton("Cancella Account");
		this.cancellaAccount.setBackground(Color.CYAN);
		this.modificaPrezzo = new JButton("Modifica Prezzo");
		this.modificaPrezzo.setBackground(Color.CYAN);
		this.modificaCamera = new JButton("Modifica Camera");
		this.modificaCamera.setBackground(Color.CYAN);
		this.storico = new JButton("Storico");
		this.storico.setBackground(Color.CYAN);
		this.statistica = new JButton("Statistiche");
		this.statistica.setBackground(Color.CYAN);
		this.esci = new JButton("Esci");
		this.esci.addActionListener(e -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,"Sei sicuro di volere uscire?",
					"Uscita", JOptionPane.YES_OPTION);
			if(risp == JOptionPane.YES_OPTION) {
			this.frame.setVisible(false);
			this.log = new logIn();
			}
		});
		this.creaAccount.addActionListener(a -> {
			this.frame.setVisible(false);
			this.newaccount = new newAccount();
		});
		
		this.cancellaAccount.addActionListener(b -> {
			this.frame.setVisible(false);
			this.cancella = new cancellaAccount();
		});
		
		this.creaCamera.addActionListener(c -> {
			
		});
		
		this.cancellaCamera.addActionListener(d -> {
			
		});
		
		this.modificaCamera.addActionListener(e -> {
			
		});
		
		this.modificaPrezzo.addActionListener(f -> {
			
		});
		
		this.storico.addActionListener(g -> {
			
		});
		this.statistica.addActionListener(h -> {
			
		});
		this.southPanel.add(this.esci);
		this.panel.add(this.creaAccount);
		this.panel.add(this.cancellaAccount);
		this.panel.add(this.creaCamera);
		this.panel.add(this.cancellaCamera);
		this.panel.add(this.modificaCamera);
		this.panel.add(this.modificaPrezzo);
		this.panel.add(this.storico);
		this.panel.add(this.statistica);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.panel);
		this.frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		
		new opzioni();

	}

}

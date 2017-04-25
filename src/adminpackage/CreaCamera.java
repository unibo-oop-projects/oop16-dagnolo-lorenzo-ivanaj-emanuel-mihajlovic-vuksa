package adminpackage;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import GUIpackage.logIn;
public class creaCamera {
	private JFrame frame;
	private JPanel panel;
	private JPanel southpanel;
	private JButton indietro;
	private JButton esci;
	private JButton crea;
	private JLabel label;
	private Image okIcon;
	private Image backIcon;
	private Image exitIcon;
	private Dimension screenSize;
	private logIn log;
	private opzioni opz;
	private Integer cont = 0;
	private int temp;
	public creaCamera() {
		this.frame = new JFrame("Hotel Master - Crea camera");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(500, 200);
		this.screenSize = Toolkit.getDefaultToolkit ( ).getScreenSize ( );
		this.frame.setLocation ( ( screenSize.width / 2 ) - ( this.frame.getWidth ( ) / 2 ), (
		this.screenSize.height / 2 ) - ( this.frame.getHeight ( ) / 2 ) );
		this.panel = new JPanel(new GridLayout(1,3));
		this.southpanel = new JPanel();
		this.okIcon = new ImageIcon(this.getClass().getResource("/add.png")).getImage();
		this.backIcon = new ImageIcon(this.getClass().getResource("/back.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/exit.png")).getImage();
		this.crea = new JButton("");
		this.crea.setIcon(new ImageIcon(okIcon));
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(backIcon));
		this.esci = new JButton("");
		this.esci.setIcon(new ImageIcon(exitIcon));
		this.label = new JLabel();
		this.crea.addActionListener(a -> {
			int temp;
			int risp = JOptionPane.showConfirmDialog(this.frame,"Vuoi confermare la creazione di una nuova camera?",
					"Conferma", JOptionPane.YES_OPTION);
			if(risp == JOptionPane.YES_OPTION) {
				this.temp++;
				System.out.println(this.temp);
				this.label.setText(""+this.temp);
			}
		});
		
		this.indietro.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,"Sei sicuro di volere tornare indietro?",
					"Uscita", JOptionPane.YES_OPTION);
			if(risp == JOptionPane.YES_OPTION) {
			this.frame.setVisible(false);
			this.opz = new opzioni();
			}
		});
		
		this.esci.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,"Sei sicuro di volere disconnettere?",
					"Uscita", JOptionPane.YES_OPTION);
			if(risp == JOptionPane.YES_OPTION) {
			this.frame.setVisible(false);
			this.log = new logIn();
			}
		});
		this.southpanel.add(this.label);
		this.panel.add(this.indietro);
		this.panel.add(this.esci);
		this.panel.add(this.crea);
		this.frame.getContentPane().add(this.southpanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.panel);
		
		this.frame.setVisible(true);
	}
	public static void main(String[] args) {
		new creaCamera();
	}
}

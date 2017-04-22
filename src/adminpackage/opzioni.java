package adminpackage;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
public class opzioni {
	private JFrame frame;
	private Dimension screenSize;
	private JPanel panel;
	private JButton creaCamera;
	private JButton cancellaCamera;
	private JButton creaAccount;
	private JButton cancellaAccount;
	private JButton modificaPrezzo;
	private JButton modificaCamera;
	private JButton storico;
	private JButton statistica;
	private newAccount newaccount;
	public opzioni() {
		this.frame = new JFrame("Hotel Master - Amministratore");
		this.frame.setSize(new Dimension(600,500));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.screenSize = Toolkit.getDefaultToolkit ( ).getScreenSize ( );
		this.frame.setLocation ( ( screenSize.width / 2 ) - ( this.frame.getWidth ( ) / 2 ), (
		this.screenSize.height / 2 ) - ( this.frame.getHeight ( ) / 2 ) );
		this.panel = new JPanel(new GridLayout(4,2));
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
		
		this.creaAccount.addActionListener(a -> {
			this.frame.setVisible(false);
			this.newaccount = new newAccount();
		});
		
		this.cancellaAccount.addActionListener(b -> {
			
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
		this.panel.add(this.creaAccount);
		this.panel.add(this.cancellaAccount);
		this.panel.add(this.creaCamera);
		this.panel.add(this.cancellaCamera);
		this.panel.add(this.modificaCamera);
		this.panel.add(this.modificaPrezzo);
		this.panel.add(this.storico);
		this.panel.add(this.statistica);
		this.frame.getContentPane().add(this.panel);
		this.frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		
		new opzioni();

	}

}

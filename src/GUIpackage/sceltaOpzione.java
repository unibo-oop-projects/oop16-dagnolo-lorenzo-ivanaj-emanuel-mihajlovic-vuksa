package GUIpackage;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class sceltaOpzione {

	private JFrame frame;
	private JPanel panel;
	private JButton prenotazione;
	private JButton registrazione;
	private JButton modifica;
	private JButton pagamento;
	private sceltaCamere camere;
	public sceltaOpzione() {
		frame = new JFrame("Hotel Master");
		frame.setMinimumSize(new Dimension(500, 500));
		Dimension screenSize = Toolkit.getDefaultToolkit ( ).getScreenSize ( );

		frame.setLocation ( ( screenSize.width / 2 ) - ( frame.getWidth ( ) / 2 ), (
		screenSize.height / 2 ) - ( frame.getHeight ( ) / 2 ) );
		panel = new JPanel(new GridLayout(4,1));
		prenotazione = new JButton("Prenotazione");
		registrazione = new JButton("Registrazione");
		modifica = new JButton("Modifica");
		pagamento = new JButton("Pagamento");
		
		panel.add(prenotazione);
		panel.add(registrazione);
		panel.add(modifica);
		panel.add(pagamento);
		
		prenotazione.addActionListener(a -> {
			frame.setVisible(false);
			camere = new sceltaCamere();
		});
		
		registrazione.addActionListener(b -> {
			
		});
		
		modifica.addActionListener(c -> {
			
		});
		
		pagamento.addActionListener(d -> {
			
		});
		
		frame.getContentPane().add(panel);
		frame.setVisible(true);
		
	}
	
	public static void main(String[] args) {
		
		new sceltaOpzione();
		
	}

}

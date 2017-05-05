package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import GUIpackage.LogIn;

/**
 * Qui l'admin inserisce una mail valida da cancellare, se la mail esiste
 * apparira una JOption che ti avvisa se si vuole cancellare quella specifica
 * mail, se si decide di si apparirà una ShowMessageDialog nel quale bisogna
 * inserire la password dell'admin per poter confermare l'eliminazione della
 * mail.
 */
public class CancellaAccount {
	private JFrame frame;
	private JPanel panel;
	private JPanel centerPanel;
	private JPanel southpanel;
	private JButton conferma;
	private JButton indietro;
	private JButton esci;
	private JTextField textMail;
	private JTextField textMailAdmin;
	private JLabel labelMail;
	private JLabel labelPwAdmin;
	private Dimension screenSize;
	private String rispMail;
	private Opzioni opz;
	private LogIn log;
	private Image deleteuser;
	private Image backIcon;
	private Image exitIcon;

	public CancellaAccount() {
		String pw = "hello";
		this.frame = new JFrame("Hotel Master - Cancellazione account");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(new Dimension(500, 200));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.panel = new JPanel(new GridLayout(1, 2));
		this.panel.setBackground(Color.CYAN);
		this.southpanel = new JPanel();
		this.southpanel.setBackground(Color.cyan);
		this.centerPanel = new JPanel();
		this.centerPanel.setBackground(Color.CYAN);
		this.deleteuser = new ImageIcon(this.getClass().getResource("/deleteUser.png")).getImage();
		this.backIcon = new ImageIcon(this.getClass().getResource("/back.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/exit.png")).getImage();
		this.textMail = new JTextField(20);
		this.textMail.setBackground(Color.YELLOW);
		this.textMailAdmin = new JTextField(20);
		this.labelPwAdmin = new JLabel("Inserisci password amministratore");
		this.labelMail = new JLabel("Inserisci una mail da cancellare");
		this.labelMail.setBorder(BorderFactory.createEmptyBorder(0, 13, 0, 0));
		this.conferma = new JButton("");
		this.conferma.setIcon(new ImageIcon(this.deleteuser));
		this.indietro = new JButton("");
		this.indietro.setIcon(new ImageIcon(this.backIcon));
		this.esci = new JButton("Esci");
		this.esci.setIcon(new ImageIcon(this.exitIcon));
		this.conferma.addActionListener(a -> {
			this.rispMail = this.textMail.getText();
			if (this.textMail.getText().length() == 0) {
				JOptionPane.showMessageDialog(frame, "Inserisci una mail valida!", "Errore cancellazione account",
						JOptionPane.ERROR_MESSAGE);
				this.textMail.setBackground(Color.RED);
			} else {
				/*
				 * Qui bisogna fare un else if che controlli se esiste un
				 * specifico account
				 */
				this.textMail.setBackground(Color.GREEN);
				String risp = JOptionPane.showInputDialog(this.frame, "Inserisci Password Amministratore");
				if (!risp.equals(pw)) {
					JOptionPane.showMessageDialog(frame, "Password Sbagliata!", "Errore cancellazione account",
							JOptionPane.ERROR_MESSAGE);
				} else {
					this.frame.setVisible(false);
					this.opz = new Opzioni();
				}
			}
		});
		this.esci.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere uscire?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.log = new LogIn();
			}
		});
		this.indietro.addActionListener(c -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere tornare indietro?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}

		});
		this.panel.add(this.labelMail);
		this.panel.add(this.textMail);
		this.southpanel.add(this.indietro);
		this.southpanel.add(this.esci);
		this.southpanel.add(this.conferma);
		this.frame.getContentPane().add(this.centerPanel);
		this.frame.getContentPane().add(this.panel, BorderLayout.NORTH);
		this.frame.getContentPane().add(this.southpanel, BorderLayout.SOUTH);
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new CancellaAccount();
	}
}
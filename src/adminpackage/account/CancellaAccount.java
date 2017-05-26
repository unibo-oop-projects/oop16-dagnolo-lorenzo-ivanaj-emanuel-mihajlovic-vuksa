package adminpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.sql.SQLException;
import java.util.Iterator;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import GUIpackage.LogIn;
import hotelmaster.database.admin.AccountManager;
import hotelmaster.database.admin.AccountManagerImpl;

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
	private AccountManager accountmanager;
	private JComboBox<String> combo;
	private String risp;
	private String[] array;

	public CancellaAccount() {
		this.frame = new JFrame("Hotel Master - Cancellazione account");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(new Dimension(500, 200));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));

		this.accountmanager = new AccountManagerImpl();

		try {
			this.array = this.accountmanager.getAccounts()
					.toArray(new String[this.accountmanager.getAccounts().size()]);
			this.combo = new JComboBox<>(array);
		} catch (SQLException e1) {
			System.err.println("Errore di connessione");
		}

		this.panel = new JPanel();
		this.panel.setBackground(Color.CYAN);
		this.southpanel = new JPanel();
		this.southpanel.setBackground(Color.cyan);
		this.centerPanel = new JPanel();
		this.centerPanel.setBackground(Color.CYAN);
		this.deleteuser = new ImageIcon(this.getClass().getResource("/icons/deleteUser.png")).getImage();
		this.backIcon = new ImageIcon(this.getClass().getResource("/icons/back.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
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
			int risp = JOptionPane.showConfirmDialog(this.frame,
					"Sei sicuro di volere cancellare " + this.combo.getSelectedItem() + " ?", "Uscita",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.rispMail = (String) this.combo.getSelectedItem();
				try {
					this.accountmanager.removeUserAccount(this.rispMail);
				} catch (SQLException e) {
					JOptionPane.showMessageDialog(frame, "Mail non trovata", "Errore cancellazione account",
							JOptionPane.ERROR_MESSAGE);
				}
				this.combo.removeItem(this.combo.getSelectedItem());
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
		this.panel.add(this.combo);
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
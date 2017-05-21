package adminpackage;

import java.awt.BorderLayout;
/**
 *Esistono diverse dimensioni per i letti matrimoniali e per questo motivo, in questa classe, viene fatta la scelta
 * del tipo di letto matrimoniale che un albergo sta adottando per le sue camere, o per la specifica camera
 * */
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class TipoLettoMatrimoniale {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox lettoMatrimonialeQueen160;
	private JCheckBox lettoMatrimonialStandard137;
	private JCheckBox lettoCaliforniaKing180;
	private JCheckBox lettoKing200;
	private JButton conferma;
	private JButton annulla;
	private JButton addLetto1;
	private JButton addLetto2;
	private JButton addLetto3;
	private JButton addLetto4;
	private JLabel letto1;
	private JLabel letto2;
	private JLabel letto3;
	private JLabel letto4;
	private Image okIcon;
	private Image exitIcon;
	private Dimension screenSize;
	private Image addIcon;
	private Integer temp;
	private Integer temp2;
	private Integer temp3;
	private Integer temp4;
	private Opzioni opz;

	public TipoLettoMatrimoniale() {
		this.frame = new JFrame("Tipo di letto");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(1000, 300);
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.panel = new JPanel(new GridLayout(4, 2));
		this.southPanel = new JPanel();
		this.letto1 = new JLabel();
		this.letto1.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
		this.letto2 = new JLabel();
		this.letto2.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
		this.letto3 = new JLabel();
		this.letto3.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
		this.letto4 = new JLabel();
		this.letto4.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.addIcon = new ImageIcon(this.getClass().getResource("/icons/smallAdd.png")).getImage();
		this.addLetto1 = new JButton("");
		this.addLetto1.setIcon(new ImageIcon(this.addIcon));
		this.addLetto2 = new JButton("");
		this.addLetto2.setIcon(new ImageIcon(this.addIcon));
		this.addLetto3 = new JButton("");
		this.addLetto3.setIcon(new ImageIcon(this.addIcon));
		this.addLetto4 = new JButton("");
		this.addLetto4.setIcon(new ImageIcon(this.addIcon));
		this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
		this.lettoMatrimonialStandard137 = new JCheckBox("Letto matrimoniale standard (137cm)");
		this.lettoMatrimonialStandard137.setMnemonic(KeyEvent.VK_G);
		this.lettoMatrimonialeQueen160 = new JCheckBox("Letto matrimoniale QUEEN (160cm)");
		this.lettoMatrimonialeQueen160.setMnemonic(KeyEvent.VK_G);
		this.lettoCaliforniaKing180 = new JCheckBox("Letto matrimoniale California King (180cm)");
		this.lettoCaliforniaKing180.setMnemonic(KeyEvent.VK_G);
		this.lettoKing200 = new JCheckBox("Letto King (200cm)");
		this.lettoKing200.setMnemonic(KeyEvent.VK_G);
		this.conferma = new JButton("");
		this.conferma.setIcon(new ImageIcon(this.okIcon));
		this.annulla = new JButton("");
		this.annulla.setIcon(new ImageIcon(this.exitIcon));
		this.temp = 0;
		this.temp2 = 0;
		this.temp3 = 0;
		this.temp4 = 0;
		this.addLetto1.addActionListener(c -> {
			if (this.lettoMatrimonialStandard137.isSelected()) {
				this.temp++;
				this.letto1.setText("Numero letti: " + this.temp);
			} else {
				this.temp = 0;
				JOptionPane.showMessageDialog(this.frame, "Non hai selezionato letto matrimoniale standard",
						"Errore nella selezione", JOptionPane.ERROR_MESSAGE);
			}
		});
		this.addLetto2.addActionListener(d -> {
			if (this.lettoMatrimonialeQueen160.isSelected()) {
				this.temp2++;
				this.letto2.setText("Numero letti: " + this.temp2);
			} else {
				this.temp2 = 0;
				JOptionPane.showMessageDialog(this.frame, "Non hai selezionato letto matrimoniale QUEEN",
						"Errore nella selezione", JOptionPane.ERROR_MESSAGE);
			}
		});
		this.addLetto3.addActionListener(e -> {
			if (this.lettoCaliforniaKing180.isSelected()) {
				this.temp3++;
				this.letto3.setText("Numero letti: " + this.temp3);
			} else {
				this.temp3 = 0;
				JOptionPane.showMessageDialog(this.frame, "Non hai selezionato letto california king",
						"Errore nella selezione", JOptionPane.ERROR_MESSAGE);
			}
		});
		this.addLetto4.addActionListener(f -> {
			if (this.lettoKing200.isSelected()) {
				this.temp4++;
				this.letto4.setText("Numero letti: " + this.temp4);
			} else {
				this.temp4 = 0;
				JOptionPane.showMessageDialog(this.frame, "Non hai selezionato letto King", "Errore nella selezione",
						JOptionPane.ERROR_MESSAGE);
			}
		});
		this.conferma.addActionListener(y -> {
			if (!this.lettoMatrimonialStandard137.isSelected() && !this.lettoMatrimonialeQueen160.isSelected()
					&& !this.lettoCaliforniaKing180.isSelected() && !this.lettoKing200.isSelected()) {
				JOptionPane.showMessageDialog(this.frame, "Non hai selezionato nessun tipo di letto matrimoniale",
						"Errore nella selezione", JOptionPane.ERROR_MESSAGE);
			} else {

				int risp = JOptionPane.showConfirmDialog(this.frame,
						"Confermare " + this.temp + " letti standard, " + this.temp2 + " letti queen, " + this.temp3
								+ " letti california e " + this.temp4 + " letti king",
						"Conferma", JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					if (this.lettoMatrimonialStandard137.isSelected()) {

					}
				}
				if (this.lettoMatrimonialeQueen160.isSelected()) {

				}
				if (this.lettoCaliforniaKing180.isSelected()) {

				}
				if (this.lettoKing200.isSelected()) {

				}
				this.frame.setVisible(false);
			}
		});
		this.annulla.addActionListener(b -> {
			int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere uscire?", "Conferma",
					JOptionPane.YES_OPTION);
			if (risp == JOptionPane.YES_OPTION) {
				this.frame.setVisible(false);
				this.opz = new Opzioni();
			}
		});
		this.panel.add(this.lettoMatrimonialStandard137);
		this.panel.add(this.addLetto1);
		this.panel.add(this.letto1);
		this.panel.add(this.lettoMatrimonialeQueen160);
		this.panel.add(this.addLetto2);
		this.panel.add(this.letto2);
		this.panel.add(this.lettoCaliforniaKing180);
		this.panel.add(this.addLetto3);
		this.panel.add(this.letto3);
		this.panel.add(this.lettoKing200);
		this.panel.add(this.addLetto4);
		this.panel.add(this.letto4);
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}
}

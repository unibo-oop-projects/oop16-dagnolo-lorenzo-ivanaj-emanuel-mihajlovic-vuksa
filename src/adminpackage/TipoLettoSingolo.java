package adminpackage;

import java.awt.BorderLayout;
/**
 * Esistono diverse dimensioni per i letti singoli e per questo motivo, in questa classe, viene fatta la scelta
 * del tipo di letto che un albergo sta adottando per le sue camere, o per la specifica camera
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

public class TipoLettoSingolo {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox letto80_120;
	private JCheckBox letto80_100;
	private JCheckBox lettoMatrimonialeQueen160;
	private JCheckBox lettoMatrimonialStandard137;
	private JCheckBox lettoCaliforniaKing180;
	private JCheckBox lettoKing200;
	private JButton conferma;
	private JButton annulla;
	private JButton addLetto1;
	private JButton addLetto2;
	private JLabel letto1;
	private JLabel letto2;
	private Image okIcon;
	private Image exitIcon;
	private Dimension screenSize;
	private Image addIcon;
	private Integer temp;
	private Integer temp2;

	public TipoLettoSingolo() {
		this.frame = new JFrame("Tipo di letto");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(900, 200);
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.panel = new JPanel(new GridLayout(2, 4));
		this.southPanel = new JPanel();
		this.letto1 = new JLabel();
		this.letto1.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
		this.letto2 = new JLabel();
		this.letto2.setBorder(BorderFactory.createEmptyBorder(0, 40, 0, 0));
		this.okIcon = new ImageIcon(this.getClass().getResource("/icons/ok.png")).getImage();
		this.addIcon = new ImageIcon(this.getClass().getResource("/icons/smallAdd.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/icons/exit.png")).getImage();
		this.letto80_120 = new JCheckBox("Letto singolo 80 - 120cm");
		this.letto80_120.setMnemonic(KeyEvent.VK_G);
		this.letto80_100 = new JCheckBox("Letto singolo aggregabile 80 - 100cm");
		this.letto80_100.setMnemonic(KeyEvent.VK_G);
		this.panel.add(this.letto80_100);
		this.panel.add(this.letto80_120);
		this.conferma = new JButton("");
		this.conferma.setIcon(new ImageIcon(this.okIcon));
		this.conferma.setSize(new Dimension(10, 10));
		this.annulla = new JButton("");
		this.annulla.setIcon(new ImageIcon(this.exitIcon));
		this.addLetto1 = new JButton("");
		this.addLetto1.setIcon(new ImageIcon(this.addIcon));
		this.temp = 0;
		this.temp2 = 0;
		this.addLetto1.addActionListener(c -> {
			if (this.letto80_100.isSelected()) {
				this.temp++;
				this.letto1.setText("Numero letti: " + this.temp);
			} else {
				this.temp = 0;
				JOptionPane.showMessageDialog(this.frame, "Non hai selezionato letto singolo aggregabile 80 - 100",
						"Errore nella selezione", JOptionPane.ERROR_MESSAGE);
			}
		});
		this.addLetto2 = new JButton("");
		this.addLetto2.setIcon(new ImageIcon(this.addIcon));
		this.addLetto2.addActionListener(d -> {
			this.temp2++;
			if (this.letto80_120.isSelected()) {
				this.letto2.setText("Numero letti: " + this.temp2);
			} else {
				this.temp2 = 0;
				JOptionPane.showMessageDialog(this.frame, "Non hai selezionato letto singolo 80 - 120",
						"Errore nella selezione", JOptionPane.ERROR_MESSAGE);
			}
		});
		this.panel.add(this.letto80_100);
		this.panel.add(this.addLetto1);
		this.panel.add(this.letto1);
		this.panel.add(this.letto80_120);
		this.panel.add(this.addLetto2);
		this.panel.add(this.letto2);
		this.conferma.addActionListener(a -> {
			if (!this.letto80_100.isSelected() && !this.letto80_120.isSelected()) {
				JOptionPane.showMessageDialog(this.frame, "Non hai selezionato nessun tipo di letto",
						"Errore nella selezione", JOptionPane.ERROR_MESSAGE);
			} else {
				int risp = JOptionPane.showConfirmDialog(this.frame,
						"Confermare " + this.temp + " letti singoli aggregabili e " + this.temp2 + " letti signolo?",
						"Conferma", JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
					if (this.letto80_100.isSelected()) {
						this.temp = 0;
					}
					if (this.letto80_120.isSelected()) {
						this.temp2 = 0;
					}
					this.frame.setVisible(false);
				} else {
					this.temp = 0;
					this.temp2 = 0;
					this.letto1.setText("Numero letti: " + this.temp);
					this.letto2.setText("Numero letti: " + this.temp2);
				}
			}
		});
		this.annulla.addActionListener(b -> {
			this.frame.setVisible(false);
		});
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}
}
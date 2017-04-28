package adminpackage;

import java.awt.BorderLayout;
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
	public TipoLettoMatrimoniale() {
		this.frame = new JFrame("Tipo di letto");
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.frame.setSize(400, 300);
		this.screenSize = Toolkit.getDefaultToolkit ( ).getScreenSize ( );
		this.frame.setLocation ( ( screenSize.width / 2 ) - ( this.frame.getWidth ( ) / 2 ), (
		this.screenSize.height / 2 ) - ( this.frame.getHeight ( ) / 2 ) );
		this.panel = new JPanel(new GridLayout(4,1));
		this.southPanel = new JPanel();
		this.letto1 = new JLabel();
		this.letto1.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
		this.letto2 = new JLabel();
		this.letto2.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
		this.letto3 = new JLabel();
		this.letto3.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
		this.letto4 = new JLabel();
		this.letto4.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
		this.okIcon = new ImageIcon(this.getClass().getResource("/ok.png")).getImage();
		this.exitIcon = new ImageIcon(this.getClass().getResource("/exit.png")).getImage();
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
		this.conferma.addActionListener(y -> {
			int risp = JOptionPane.showConfirmDialog(this.frame,"Confermare?",
					"Conferma", JOptionPane.YES_OPTION);
			if(risp == JOptionPane.YES_OPTION) {
				if(this.lettoMatrimonialStandard137.isSelected()) {
				
			}if(this.lettoMatrimonialeQueen160.isSelected()) {
				
			}if(this.lettoCaliforniaKing180.isSelected()) {
				
			}if(this.lettoKing200.isSelected()) {
				
			}
			this.frame.setVisible(false);
			}
			
		});
		this.annulla.addActionListener(b -> {
			this.frame.setVisible(false);
		});
		this.panel.add(this.lettoMatrimonialStandard137);
		this.panel.add(this.lettoMatrimonialeQueen160);
		this.panel.add(this.lettoCaliforniaKing180);
		this.panel.add(this.lettoKing200);
		this.southPanel.add(this.annulla);
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.panel);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}
	public static void main(String[] args) {
		new TipoLettoMatrimoniale();
	}
}

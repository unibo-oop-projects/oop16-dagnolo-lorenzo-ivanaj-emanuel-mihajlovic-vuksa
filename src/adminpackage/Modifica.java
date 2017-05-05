package adminpackage;

import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Modifica {
	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox singola_camera;
	private JCheckBox tutte_le_camere;
	private JCheckBox tipoCamera;
	private JCheckBox supplementoCamera;
	private JCheckBox tipoSoggiorno;
	private JCheckBox supplementoSoggiorno;
	private JButton conferma;
	private Dimension screenSize;
	private Image okIcon;
	private SingolaModifica singola;
	private Integer cont;

	public Modifica() {
		this.frame = new JFrame("Hotel Master - Modifica");
		this.frame.setSize(new Dimension(300, 200));
		this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
				(this.screenSize.height / 2) - (this.frame.getHeight() / 2));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.panel = new JPanel(new GridLayout(0, 1));
		this.southPanel = new JPanel();
		this.cont = 0;
		this.singola_camera = new JCheckBox("Singola Camera");
		this.singola_camera.addActionListener(a -> {
			this.cont++;
		});
		this.tutte_le_camere = new JCheckBox("Tutte le camere");
		this.tutte_le_camere.addActionListener(b -> {
			this.cont++;
		});
		this.tipoCamera = new JCheckBox("Tipo camera");
		this.tipoCamera.addActionListener(c -> {
			this.cont++;
		});
		this.supplementoCamera = new JCheckBox("Supplemento camera");
		this.supplementoCamera.addActionListener(d -> {
			this.cont++;
		});
		this.tipoSoggiorno = new JCheckBox("Tipo soggiorno");
		this.tipoSoggiorno.addActionListener(e -> {
			this.cont++;
		});
		this.supplementoSoggiorno = new JCheckBox("Supplemento soggiorno");
		this.supplementoSoggiorno.addActionListener(f -> {
			this.cont++;
		});
		this.panel.add(this.singola_camera);
		this.panel.add(this.tutte_le_camere);
		this.panel.add(this.tipoCamera);
		this.panel.add(this.supplementoCamera);
		this.panel.add(this.tipoSoggiorno);
		this.panel.add(this.supplementoSoggiorno);
		this.okIcon = new ImageIcon(this.getClass().getResource("/ok.png")).getImage();
		this.conferma = new JButton("");
		this.conferma.setIcon(new ImageIcon(okIcon));
		this.conferma.addActionListener(a -> {
		System.out.println(this.cont);
			if (this.cont == 0) {
				JOptionPane.showMessageDialog(frame, "Selezione almeno una CheckBox!", "Errore di selezione",
						JOptionPane.ERROR_MESSAGE);
			} else if (this.cont > 1) {
				JOptionPane.showMessageDialog(frame, "Selezione solo 1 CheckBox!", "Errore di selezione",
						JOptionPane.ERROR_MESSAGE);
						this.cont = 0;
			} else if (this.singola_camera.isSelected()) {
				int risp = JOptionPane.showConfirmDialog(this.frame, "Vuoi confermare la modifica di una camera?",
						"Conferma", JOptionPane.YES_OPTION);
				if (risp == JOptionPane.YES_OPTION) {
				this.cont = 0;
					this.singola = new SingolaModifica();
					this.frame.setVisible(false);
				} else {

				}
			}
		});
		this.southPanel.add(this.conferma);
		this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
		this.frame.getContentPane().add(this.panel);
		this.frame.setResizable(false);
		this.frame.setVisible(true);
	}

	public static void main(String[] args) {
		new Modifica();
	}
}

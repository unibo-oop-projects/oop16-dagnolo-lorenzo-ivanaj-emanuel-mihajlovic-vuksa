package adminpackage;

import java.awt.GridLayout;

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class ModificaPrezzo {

	private JFrame frame;
	private JPanel panel;
	private JPanel southPanel;
	private JCheckBox boxPesone;
	private JCheckBox boxTipoPensione;
	private JCheckBox boxTipoSoggiorno;
	
	public ModificaPrezzo(){
		this.frame = new JFrame();
		this.panel = new JPanel(new GridLayout(3,1));
		this.southPanel = new JPanel();
		this
	}
	public static void main(String[] args) {
		new ModificaPrezzo();
	}

}

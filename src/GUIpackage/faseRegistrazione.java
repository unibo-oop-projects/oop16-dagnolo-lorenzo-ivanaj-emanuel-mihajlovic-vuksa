package GUIpackage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;

import javax.swing.*;

import sun.util.calendar.JulianCalendar;

public class faseRegistrazione {

	private JFrame frame;
	private JPanel pannelloPrenotazione;
	private JPanel sud;
	private JPanel nord;
	private JLabel label_nome;
	private JLabel label_cognome;
	private JLabel label_data;
	private JLabel label_luogo;
	private JLabel label_documento;
	private JLabel label_numeroDocumento;
	private JLabel label_telefono;
	private JLabel tipoDiSoggiorno;
	private JLabel label_durataDelSoggiorno;
	private JLabel titolo;
	private JButton continua;
	private JButton indietro;
	private JTextField nome;;
	private JTextField cognome;
	private JTextField data;
	private JTextField luogo;
	private JTextField documento;
	private JTextField numeroDocumento;
	private JTextField telefono;
	private JComboBox tipoPensione;
	private JComboBox durataSoggiorno;
	
	public faseRegistrazione() {
		this.frame = new JFrame("Hotel Master");
		frame.setMinimumSize(new Dimension(500, 500));
		this.nord = new JPanel(new FlowLayout(FlowLayout.CENTER));
		pannelloPrenotazione = new JPanel(new GridLayout(0,4,90,120));
		sud = new JPanel();
		sud.setBackground(Color.BLACK);
		continua = new JButton("Continua");
		indietro = new JButton("Indietro");
		sud.add(continua);
		sud.add(indietro);
		final Integer [] strDurataSoggiorno = new Integer []{ 0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40 };
		final String [] strPensione = new String []{" Si ", " No "};
		final String [] strTipoDiSoggiorno = new String []{" ",
													" Pensione Completa ",
													" Mezza Pensione ",
													" Solo Stanza"};
			this.titolo = new JLabel("Documenti");
			Font font = new Font("Baskerville", Font.HANGING_BASELINE, 40);
			this.titolo.setFont(font);
			this.nord.add(this.titolo);
		//INSERISCO NOME
				label_nome = new JLabel("Inserisci nome ");
				label_nome.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				nome = new JTextField(20);
				nome.setBackground(Color.yellow);
				String name = nome.getText();

				//INSERISCO COGNOME
				label_cognome = new JLabel("Inserisci Cognome ");
				label_cognome.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				cognome = new JTextField(20);
				String surname = cognome.getText();
				cognome.setBackground(Color.yellow);
				
				//INSERISCO LA DATA
				label_data = new JLabel("Inserisci data di nascita ");
				label_data.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				data = new JTextField(20);
				String date = cognome.getText();
				data.setBackground(Color.yellow);
				
				//INSERISCO IL LUOGO DI NASCITA
				label_luogo = new JLabel("Inserisci luogo di nascita ");
				label_luogo.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				luogo = new JTextField(20);
				String state = cognome.getText();
				luogo.setBackground(Color.yellow);
				
				//INSERISCO IL TIPO DI DOCUMENTO
				label_documento = new JLabel("Inserisci tipo di documento ");
				label_documento.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				documento = new JTextField(20);
				String document = cognome.getText();
				documento.setBackground(Color.yellow);
				
				//Inserisco numero documento
				label_numeroDocumento = new JLabel("Inserisci numero del documento ");
				label_numeroDocumento.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				numeroDocumento = new JTextField(20);
				String documentNumber = cognome.getText();
				numeroDocumento.setBackground(Color.yellow);
				
				//Inserisco numero telefono
				label_telefono = new JLabel("Inserisci Numero di telefono ");
				label_telefono.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				telefono = new JTextField(20);
				String telefonNumber = telefono.getText();
				telefono.setBackground(Color.yellow);
				
				tipoDiSoggiorno = new JLabel("Scegli il tipo di soggiorno");
				tipoDiSoggiorno.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				tipoPensione = new JComboBox<>(strTipoDiSoggiorno);
				tipoPensione.setBackground(Color.yellow);
				
				//tipoPensione.addActionListener(b ->
				label_durataDelSoggiorno = new JLabel("Scegli la durata del soggiorno");
				label_durataDelSoggiorno.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				durataSoggiorno = new JComboBox<>(strDurataSoggiorno);
				durataSoggiorno.setBackground(Color.yellow);
				
				continua.addActionListener(a -> {
					
				});
				
				indietro.addActionListener(lb -> {
					frame.setVisible(false);
					//d = new frameCamere();
				});
				//pannelloPrenotazione.add
				pannelloPrenotazione.add(label_nome);
				pannelloPrenotazione.add(nome);
				pannelloPrenotazione.add(label_cognome);
				pannelloPrenotazione.add(cognome);
				pannelloPrenotazione.add(label_data);
				pannelloPrenotazione.add(data);
				pannelloPrenotazione.add(label_luogo);
				pannelloPrenotazione.add(luogo);
				pannelloPrenotazione.add(label_documento);
				pannelloPrenotazione.add(documento);
				pannelloPrenotazione.add(label_numeroDocumento);
				pannelloPrenotazione.add(numeroDocumento);
				pannelloPrenotazione.add(label_telefono);
				pannelloPrenotazione.add(telefono);
				pannelloPrenotazione.add(tipoDiSoggiorno);
				pannelloPrenotazione.add(tipoPensione);
				pannelloPrenotazione.add(label_durataDelSoggiorno);
				pannelloPrenotazione.add(durataSoggiorno);
				
				frame.getContentPane().add(this.nord, BorderLayout.NORTH);
				frame.getContentPane().add(sud, new BorderLayout().SOUTH);
				frame.getContentPane().add(pannelloPrenotazione);
				frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
				frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		
		new faseRegistrazione();

	}

}

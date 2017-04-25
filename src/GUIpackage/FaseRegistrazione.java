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

/**
 * - Questa è la fase di registrazione o prenotazione, dove il segretario inserisce i dati relativi al capo famiglia
 * 1)Ci sono alcuni campi obbligatori che se non vengono completati compare una JOption error che ti avvisa appunto
 * del fatto che non sono stati completati.
 * 2)Ogni tipo di documento ha un certo numero di caratteri, e quindi, se il numero di caratteri non corrisponde al
 * rispettivo documento, appare una JOption che avvisa che ce stato un errore
 * esempio:
 * Passaporto: 9 caratteri (fra lettere e numeri)
 * patente: 10 caratteri (fra lettere e numeri)
 * tessera sanitaria: 16 caratteri " "
 * carta d'identità (tradizionale): 7 caratteri
 * carta d'identità (elettronica): 9 caratteri
 * permesso di soggiorno: 10 caratteri
 * */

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
	private JLabel ingresso;
	private JLabel uscita;
	private JButton continua;
	private JTextField nome;;
	private JTextField cognome;
	private JTextField data;
	private JTextField luogo;
	private JComboBox documento;
	private JTextField numeroDocumento;
	private JTextField telefono;
	private JComboBox tipoPensione;
	private JComboBox boxIngresso;
	private JComboBox boxUscita;
	private JTextField durataSoggiorno;
	private sceltaCamere scelta;
	private logIn log;
	private String document;
	private String name;
	private String surname;
	private String Birthday;
	private String birthPlace;
	private String docNumber;
	private String telNumber;
	private Integer daysOfHoliday;
	private String giorniSogg;
	private String boardType;
	private Integer rispIngresso;
	private Integer rispUscita;
	public faseRegistrazione() {
		this.frame = new JFrame("Hotel Master");
		this.frame.setMinimumSize(new Dimension(500, 500));
		this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.nord = new JPanel(new FlowLayout(FlowLayout.CENTER));
		this.pannelloPrenotazione = new JPanel(new GridLayout(0,4,90,120));
		this.sud = new JPanel();
		this.sud.setBackground(Color.BLACK);
		this.continua = new JButton("Continua");
		this.sud.add(continua);
		final String [] tipoDoc = new String [] {"","Passaporto","Carta d'identità","Carta d'identità elettronica",
												 "Patente",
												 "Permesso di soggiorno",
												 "Tessera sanitaria"};
		final Integer [] strDurataSoggiorno = new Integer []{ 0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38,39,40 };
		final String [] strTipoDiSoggiorno = new String []{"",
													" Pensione Completa ",
													" Mezza Pensione ",
													" Solo Stanza"};
			this.titolo = new JLabel("Registrazione / Prenotazione");
			Font font = new Font("Baskerville", Font.HANGING_BASELINE, 70);
			this.titolo.setFont(font);
			this.nord.add(this.titolo);
		//INSERISCO NOME
			this.label_nome = new JLabel("Inserisci nome* ");
				this.label_nome.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.nome = new JTextField(20);
				this.nome.setBackground(Color.yellow);

				//INSERISCO COGNOME
				this.label_cognome = new JLabel("Inserisci Cognome* ");
				this.label_cognome.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.cognome = new JTextField(20);
				this.cognome.setBackground(Color.yellow);
				
				//INSERISCO LA DATA
				this.label_data = new JLabel("Inserisci data di nascita ");
				this.label_data.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.data = new JTextField(20);
				this.data.setBackground(Color.yellow);
				
				//INSERISCO IL LUOGO DI NASCITA
				this.label_luogo = new JLabel("Inserisci luogo di nascita ");
				this.label_luogo.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.luogo = new JTextField(20);
				
				this.luogo.setBackground(Color.yellow);
				
				//INSERISCO IL TIPO DI DOCUMENTO
				this.label_documento = new JLabel("Inserisci tipo di documento* ");
				this.label_documento.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.documento = new JComboBox<>(tipoDoc);
				this.documento.setBackground(Color.yellow);
				
				//Inserisco numero documento
				this.label_numeroDocumento = new JLabel("Inserisci numero documento* ");
				this.label_numeroDocumento.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.numeroDocumento = new JTextField(20);
				this.numeroDocumento.setBackground(Color.yellow);
				
				//Inserisco numero telefono
				this.label_telefono = new JLabel("Inserisci Numero di telefono ");
				this.label_telefono.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.telefono = new JTextField(20);
				this.telefono.setBackground(Color.yellow);
				this.tipoDiSoggiorno = new JLabel("Scegli il tipo di soggiorno*");
				this.tipoDiSoggiorno.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.tipoPensione = new JComboBox<>(strTipoDiSoggiorno);
				this.tipoPensione.setBackground(Color.yellow);
				//tipoPensione.addActionListener(b ->
				this.label_durataDelSoggiorno = new JLabel("Scegli la durata del soggiorno");
				this.label_durataDelSoggiorno.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.durataSoggiorno = new JTextField(20);
				this.durataSoggiorno.setBackground(Color.yellow);
				this.boxIngresso = new JComboBox<>(strDurataSoggiorno);
				this.ingresso = new JLabel("Ingresso (in gg <-> 0 = oggi)");
				this.ingresso.setBorder(BorderFactory.createEmptyBorder(0,40,0,0));
				this.uscita = new JLabel("Uscita (in gg)");
				this.boxUscita = new JComboBox<>(strDurataSoggiorno);
				this.boxIngresso.setBackground(Color.YELLOW);
				this.boxUscita.setBackground(Color.YELLOW);
				this.continua.addActionListener(a -> {
					//PRESI TUTTI I PARAMETRI IN VARIABILI DI TIPO STRING
					this.name = this.nome.getText();
					this.surname = this.cognome.getText();
					this.Birthday = this.data.getText();
					this.birthPlace = this.luogo.getText();
					this.document = (String) this.documento.getSelectedItem();
					this.docNumber = this.numeroDocumento.getText();
					this.telNumber = this.telefono.getText();
					this.boardType = (String)this.tipoPensione.getSelectedItem();
					this.giorniSogg = this.durataSoggiorno.getText();
					//this.daysOfHoliday = Integer.parseInt(this.giorniSogg);
					this.rispIngresso = (Integer) this.boxIngresso.getSelectedItem();
					this.rispUscita = (Integer)this.boxUscita.getSelectedItem();
					if(this.numeroDocumento.getText().length() == 0 || this.document == "" ||
					this.boardType == "" || this.nome.getText().length() == 0 || this.cognome.getText().length() == 0) {
						JOptionPane.showMessageDialog(this.frame,
							    "Completa tutti i campi con *",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);
						//CONTROLLO SE L'INGRESSO E L'USCITA SONO UGUALI
					}else if(this.nome.getText() == this.cognome.getText()) {
						this.nome.setBackground(Color.RED);
						this.cognome.setBackground(Color.RED);
						JOptionPane.showMessageDialog(frame,
							    "Il nome/cognome non può essere uguale al cognome/nome",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);
					}
					
					else if(this.rispUscita < this.rispIngresso){
						JOptionPane.showMessageDialog(frame,
							    "Hai inserito una data di uscita minore della data di ingresso",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);
						this.boxUscita.setBackground(Color.RED);
					}else if(this.numeroDocumento.getText().length() < 9 && this.documento.getSelectedItem() == "Passaporto" ||
							this.numeroDocumento.getText().length() > 9 && this.documento.getSelectedItem() == "Passaporto") {
						this.numeroDocumento.setBackground(Color.RED);
						JOptionPane.showMessageDialog(this.frame,
							    "Inserisci un numero di passaporto valido",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);
					}else if(this.numeroDocumento.getText().length() < 7 && this.documento.getSelectedItem() == "Carta d'identità" || 
							 this.numeroDocumento.getText().length() > 7 && this.documento.getSelectedItem() == "Carta d'identità") {
						this.numeroDocumento.setBackground(Color.RED);
						JOptionPane.showMessageDialog(this.frame,
							    "Inserisci un numero di carta d'identità valido",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);
					}else if(this.numeroDocumento.getText().length() < 9 && this.documento.getSelectedItem() == "Carta d'identità elettronica" ||
							this.numeroDocumento.getText().length() > 9 && this.documento.getSelectedItem() == "Carta d'identità elettronica") {
						this.numeroDocumento.setBackground(Color.RED);
						JOptionPane.showMessageDialog(this.frame,
							    "Inserisci un numero di carta d'identità elettronica valido",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);
					}else if(this.numeroDocumento.getText().length() < 10 && this.documento.getSelectedItem() == "Patente" || 
							 this.numeroDocumento.getText().length() > 10 && this.documento.getSelectedItem() == "Patente") {
						this.numeroDocumento.setBackground(Color.RED);
						JOptionPane.showMessageDialog(this.frame,
							    "Inserisci un numero di patente valido",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);	
					}else if(this.numeroDocumento.getText().length() < 10 && this.documento.getSelectedItem() == "Permesso di soggiorno" ||
							this.numeroDocumento.getText().length() > 10 && this.documento.getSelectedItem() == "Permesso di soggiorno") {
						this.numeroDocumento.setBackground(Color.RED);
						JOptionPane.showMessageDialog(this.frame,
							    "Inserisci un numero di permesso di soggiorno valido",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);
					}else if(this.numeroDocumento.getText().length() < 16 && this.documento.getSelectedItem() == "Tessera sanitaria" ||
							this.numeroDocumento.getText().length() > 16 && this.documento.getSelectedItem() == "Tessera sanitaria") {
						this.numeroDocumento.setBackground(Color.RED);
						JOptionPane.showMessageDialog(this.frame,
							    "Inserisci un numero di tessera sanitara valido",
							    "Errore registrazione",
							    JOptionPane.ERROR_MESSAGE);
					}
					else if(this.rispIngresso == this.rispUscita) {
							this.boxUscita.setBackground(Color.YELLOW);
							this.documento.setBackground(Color.YELLOW);
							int risp2 = JOptionPane.showConfirmDialog(this.frame,"Stai confermando un ingresso e un'uscita"
									+ "nello stesso giorno!",
									"Conferma", JOptionPane.OK_OPTION);
							if(risp2 == JOptionPane.OK_OPTION) {
							this.frame.setVisible(false);
							//d = new frameCamere();
							this.scelta = new sceltaCamere();
							}
					//CONTROLLO SE L'USCITA È MINORE DELL'INGRESSO
					}else {
					this.documento.setBackground(Color.YELLOW);
					this.boxUscita.setBackground(Color.YELLOW);
					int risp = JOptionPane.showConfirmDialog(this.frame,"Sei sicuro di voler confermare?",
								"Conferma", JOptionPane.YES_OPTION);
					if(risp == JOptionPane.YES_OPTION) {
						this.frame.setVisible(false);
						//d = new frameCamere();
						this.scelta = new sceltaCamere();
					}
					}
				});
				//pannelloPrenotazione.add
				this.pannelloPrenotazione.add(label_nome);
				this.pannelloPrenotazione.add(nome);
				this.pannelloPrenotazione.add(label_cognome);
				this.pannelloPrenotazione.add(cognome);
				/*this.pannelloPrenotazione.add(label_data);
				this.pannelloPrenotazione.add(data);*/
				this.pannelloPrenotazione.add(label_luogo);
				this.pannelloPrenotazione.add(luogo);
				this.pannelloPrenotazione.add(label_documento);
				this.pannelloPrenotazione.add(documento);
				this.pannelloPrenotazione.add(label_numeroDocumento);
				this.pannelloPrenotazione.add(numeroDocumento);
				this.pannelloPrenotazione.add(label_telefono);
				this.pannelloPrenotazione.add(telefono);
				this.pannelloPrenotazione.add(tipoDiSoggiorno);
				this.pannelloPrenotazione.add(tipoPensione);
				this.pannelloPrenotazione.add(label_durataDelSoggiorno);
				this.pannelloPrenotazione.add(durataSoggiorno);
				this.pannelloPrenotazione.add(this.ingresso);
				this.pannelloPrenotazione.add(this.boxIngresso);
				this.pannelloPrenotazione.add(this.uscita);
				this.pannelloPrenotazione.add(this.boxUscita);
				this.frame.getContentPane().add(this.nord, BorderLayout.NORTH);
				this.frame.getContentPane().add(sud, new BorderLayout().SOUTH);
				this.frame.getContentPane().add(pannelloPrenotazione);
				this.frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
				this.frame.setVisible(true);
	}
	
	public static void main(String[] args) {
		
		new faseRegistrazione();

	}

}

package secretary;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.reservations.StayBuilder;
import hotelmaster.structure.Hotel;
import hotelmaster.structure.Room;
import secretary.mainview.SceltaOpzione;

/**
 * In alto abbiamo i filtri che in base al numero delle persone, le camere,
 * vengono aggiornate. Cliccando sopra una camera, appare una JOption, che ti
 * avvisa se vuoi registrare/prenotare quella camera
 */

public class SceltaCamere {

    private JFrame frame;
    private JFrame frameReg;
    private List<JButton> button;
    private JButton indietro;
    private JButton esci;
    private JComboBox<Integer> boxAdulti;
    private JComboBox<Integer> boxRagazzi;
    private JComboBox<Integer> piani;
    private JCheckBox filtri;
    private JPanel pannelloFiltri;
    private JPanel pannelloBottoni;
    private JPanel southPanel;
    private JLabel maxPersone;
    private final Integer[] str;
    private LogIn log;
    private SceltaOpzione scelta;
    private FaseRegistrazione faseregistrazione;
    private Integer numAdulti;
    private Integer numRagazzi;
    private Integer[] strPiani;
    private Optional<String> tipo;
    private List<String> suppl;
    private Map<Room, Map<PersonPriceDescriber, Integer>> stanzeselezionate;
    private StayBuilder staybuilder;
    private JComboBox<String> combo;

    /**
     * 
     * */
    public SceltaCamere(final StayBuilder staybuilder) {
        this.staybuilder = staybuilder;
        this.frame = new JFrame("Hotel Master");
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pannelloFiltri = new JPanel(new GridLayout(1, 1));
        this.pannelloFiltri.setPreferredSize(new Dimension(0, 40));
        this.pannelloFiltri.setBackground(Color.CYAN);
        this.pannelloBottoni = new JPanel(new GridLayout(15, 10));

        /*
         * int maxpersone = Hotel.instance().getRoomView().stream() .filter(room
         * -> room.getOccupationsView().stream() .allMatch(occ ->
         * occ.getStay().getDates().overlaps(staybuilder.getDates()))) .map(room
         * -> room.getType().getMaxPeople()).max(Integer::max).get(); for
         * (PersonPriceDescriber person :
         * Hotel.instance().getPriceView(PersonPriceDescriber.class)) {
         * person.getDescription(); }
         */
        this.stanzeselezionate = new HashMap<>();
        this.filtri = new JCheckBox("Utilizza filtri");
        this.filtri.addActionListener(e -> {
            new Filtri(this);
        });
        this.maxPersone = new JLabel("Numero persone");
        this.combo = new JComboBox<>();
        this.combo.addActionListener(e -> {

        });
        this.southPanel = new JPanel();
        this.str = new Integer[] { 0, 1, 2, 3, 4, 5, 6 };
        button = new ArrayList<>(); /*
                                     * Set<Room> camereSelezionate = new
                                     * HashSet<>(); for (final Room stanza :
                                     * Hotel.instance().getRoomView()) { JButton
                                     * b = new
                                     * JButton(stanza.getID().getFullID());
                                     * button.add(b); if
                                     * (stanza.getOccupationsView().isEmpty()) {
                                     * b.addActionListener(a -> {
                                     * b.setBackground(Color.RED);
                                     * camereSelezionate.add(stanza);
                                     * b.setBackground(Color.GREEN); }); } else
                                     * { b.setBackground(Color.RED); }
                                     * this.pannelloBottoni.add(b); }
                                     */
        this.esci = new JButton("Esci");
        this.indietro = new JButton("Indietro");
        this.esci.addActionListener(b -> {
            int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere uscire?", "Uscita",
                    JOptionPane.YES_OPTION);
            if (risp == JOptionPane.YES_OPTION) {
                this.frame.setVisible(false);
                // d = new frameCamere();
                this.log = new LogIn();
            }
        });
        this.indietro.addActionListener(e -> {
            int risp = JOptionPane.showConfirmDialog(this.frame, "Sei sicuro di volere tornare indietro?", "Conferma",
                    JOptionPane.YES_OPTION);
            if (risp == JOptionPane.YES_OPTION) {
                this.frame.setVisible(false);
                this.faseregistrazione = new FaseRegistrazione();
            }
        });
        setFilters(tipo, suppl, new HashMap<>());
        this.southPanel.add(this.indietro);
        this.southPanel.add(this.esci);
        this.pannelloFiltri.add(this.filtri);
        this.frame.getContentPane().add(this.southPanel, BorderLayout.SOUTH);
        this.frame.getContentPane().add(this.pannelloFiltri, BorderLayout.NORTH);
        this.frame.getContentPane().add(this.pannelloBottoni);
        this.frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.frame.setVisible(true);
    }

    /**
     * 
     * @param tipo
     * @param suppl
     * @param persone
     */
    public void setFilters(Optional<String> tipo, List<String> suppl, Map<PersonPriceDescriber, Integer> persone) {
        this.pannelloBottoni.removeAll();
        List<Room> stanze = Hotel.instance().getRoomView().stream()
                .filter(room -> room.isOccupiedOn(staybuilder.getDates().get())
                        && (tipo.isPresent() ? room.getType().getDescription().equals(tipo) : true) && room
                                .getExtrasView().stream().allMatch(extra -> suppl.contains(extra.getDescription())
                                        && room.getType().getMaxPeople() >= persone.values().stream()
                                                .mapToInt(Integer::intValue).sum()))
                .collect(Collectors.toList());
        for (Room stanza : stanze) {
            JButton b = new JButton(stanza.getID().getFullID());
            button.add(b);
            b.setBackground(Color.GREEN);
            b.addActionListener(a -> {
                if (this.stanzeselezionate.keySet().contains(stanza)) {
                    /* la stanza è già selezionata */
                    this.stanzeselezionate.remove(stanza);
                } else {
                    int risp = JOptionPane.showConfirmDialog(this.frame,
                            "Sei sicuro di voler registrare la camera " + b.getText() + "?", "Conferma",
                            JOptionPane.YES_OPTION);
                    if (risp == JOptionPane.YES_OPTION) {
                        b.setBackground(Color.RED);
                        this.stanzeselezionate.put(stanza, persone);
                    }
                }
            });
            this.pannelloBottoni.add(b);
        }
    }

    public static void main(final String[] args) {
        new SceltaCamere(null);
    }
}
package gui.admin;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import hotelmaster.database.utilities.StatisticUtilitiesImpl;
import net.proteanit.sql.DbUtils;

//CHECKSTYLE:OFF: MagicNumber
/**
 * 
 * here the admin can show the statics.
 *
 */
public class Storico extends JFrame {
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    public Storico() {
        setLocation(400, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        String[] colNames = { "data inizio", "data fine", "ricavo", "numero persone" };
        DefaultTableModel dtm = new DefaultTableModel(null, colNames);
        final JTable table = new JTable(dtm) {
            public boolean isCellEditable(final int row, final int column) {
                return false;
            };

            private static final long serialVersionUID = 1L;
        };
        table.setRowHeight(40);
        table.setBackground(Color.white);
        table.setModel(DbUtils.resultSetToTableModel(new StatisticUtilitiesImpl().getOldStays().get()));
        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(300, 100));
        getContentPane().add(sp, BorderLayout.CENTER);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        pack();

        setVisible(true);
    }

}
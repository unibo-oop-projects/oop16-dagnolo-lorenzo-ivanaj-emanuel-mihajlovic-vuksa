package admin;

import java.awt.Dimension;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.TableModel;

import hotelmaster.db.controller.DatabaseConnectionImpl;
import net.proteanit.sql.DbUtils;
import javax.swing.JTable;

public class Storico extends JFrame {
    private JFrame frame;
    private JPanel panel;
    private JPanel southPanel;
    private JTable table;

    public Storico() {
        this.frame = new JFrame();
        this.frame.setSize(new Dimension(600, 500));
        this.panel = new JPanel();
        this.table = new JTable(new TableModel, cm);
        try {
            ResultSet stat = DatabaseConnectionImpl.getSingleton().getConnection().createStatement()
                    .executeQuery("select * from Storico");
            table.setModel(DbUtils.resultSetToTableModel(stat));
        } catch (SQLException e1) {
            // TODO Auto-generated catch block
            e1.printStackTrace();
        }
        this.panel.add(this.table);
        this.frame.getContentPane().add(this.panel);
        this.frame.setVisible(true);
    }

    public static void main(final String[] args) {
        new Storico();

    }

}

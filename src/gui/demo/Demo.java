package gui.demo;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JWindow;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import gui.secretary.LogIn;

/**
 * 
 * Here appear the loading frame.
 *
 */
public class Demo {

    private JWindow window;

    // CHECKSTYLE:OFF: MagicNumber
    /**
     * 
     */
    public Demo() {
        this.window = new JWindow();
        ImageIcon img = new ImageIcon(this.getClass().getResource("/icons/patienter.gif"));
        this.window.getContentPane().add(new JLabel("", img, SwingConstants.CENTER));
        this.window.pack();
        this.window.setBounds(550, 300, 320, 240);
        this.window.setVisible(true);
        try {
            new LogIn();
            Thread.sleep(5000);
            ;
        } catch (InterruptedException e) {

        }
        window.dispose();
    }

    public static void main(final String... args) {
        try {
            UIManager.setLookAndFeel("com.jtattoo.plaf.mint.MintLookAndFeel");
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
                | UnsupportedLookAndFeelException e) {
            e.printStackTrace();
        }
        new Demo();
    }
}
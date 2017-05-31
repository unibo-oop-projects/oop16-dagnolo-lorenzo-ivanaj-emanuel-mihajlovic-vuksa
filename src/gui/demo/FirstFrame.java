package gui.demo;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JWindow;
import javax.swing.SwingConstants;

import gui.secretary.LogIn;

public class FirstFrame {
    private JFrame frame;
    private JPanel panel;
    private JButton first;
    private JButton second;
    private Image demoIcon;
    private Image firstTimeIcon;
    private Dimension screenSize;
    private Demo demo;
    private JWindow window;
    public FirstFrame(){
        this.frame = new JFrame();
        
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.panel = new JPanel();
        this.demoIcon = new ImageIcon(this.getClass().getResource("/icons/demo.png")).getImage();
        this.firstTimeIcon = new ImageIcon(this.getClass().getResource("/icons/loog.png")).getImage();
        this.first = new JButton("");
        this.first.setIcon(new ImageIcon(this.demoIcon));
        this.first.addActionListener(e -> {
            this.frame.dispose();
            new LogIn();
        });
        this.second = new JButton("");
        this.second.setIcon(new ImageIcon(this.firstTimeIcon));
        this.second.addActionListener(e -> {
           
        });
        this.panel.add(this.first);
        this.panel.add(this.second);
        this.frame.getContentPane().add(this.panel);
        this.frame.pack();
        this.screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.frame.setLocation((screenSize.width / 2) - (this.frame.getWidth() / 2),
                (this.screenSize.height / 2) - (this.frame.getHeight() / 2));
        this.frame.setVisible(true);
    }
    public static void main(String[] args) {
        new FirstFrame();
    }
}

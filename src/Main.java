import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class Main extends JFrame implements ActionListener {

    Main() {
        getContentPane().setBackground(Color.white);
        setLayout(null);


        JLabel Title = new JLabel("International Student Management System");
        Title.setBounds(110, 20,1200,  80);
        Title.setFont(new Font("serif",Font.PLAIN,50));
        Title.setForeground(Color.RED);
        add(Title);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Main.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000,500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(50,120,1000,500);
        add(image);


        JButton clickme = new JButton("Click Here To Continue");
        clickme.setBounds(400,400,300,70);
        clickme.setFont(new Font("serif",Font.PLAIN,25));
        clickme.setBackground(Color.BLACK);
        clickme.setForeground(Color.WHITE);
        clickme.addActionListener(this);
        image.add(clickme);

       
        setSize(1100, 700);
        setLocation(200,50);
        setVisible(true);
        while (true) {
            Title.setVisible(false);
            try {
                Thread.sleep(500);
            }
            catch (Exception e){

            }
            Title.setVisible(true);
            try {
                Thread.sleep(500);
            }
            catch (Exception e){

            }
        }
    }
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
       new Login();
    }



    public static void main(String[] args) {
        new Main();
    }
}

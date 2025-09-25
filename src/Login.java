import java.awt.*;
import java.awt.event.*;
import java.sql.*;

import javax.swing.*;

public class Login extends JFrame implements ActionListener {
    JTextField tusername, tpassword;
    Login(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel Title = new JLabel("Admin Section");
        Title.setBounds(225, 5,800, 40);
        Title.setFont(new Font("serif",Font.PLAIN,30));
        Title.setForeground(Color.BLACK);
        add(Title);


        JLabel Lusername = new JLabel("UserName");
        Lusername.setBounds(40,80,100,30);
        add(Lusername);
        tusername = new JTextField();
        tusername.setBounds(150,80,150,30);
        add(tusername);


        JLabel Lpassword = new JLabel("PassWord");
        Lpassword.setBounds(40,130,100,30);
        add(Lpassword);
        tpassword = new JTextField();
        tpassword.setBounds(150,130,150,30);
        add(tpassword);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Login.jpg"));
        Image i2 = i1.getImage().getScaledInstance(250,241, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(50,30,800,275);
        add(image);


        JButton clickme = new JButton("Login");
        clickme.setBounds(150,190,150,30);
        clickme.setBackground(Color.BLACK);
        clickme.setForeground(Color.WHITE);
        clickme.addActionListener(this);
        add(clickme);




        setSize(600, 350);
        setLocation(450, 200);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        try {
            String username = tusername.getText();
            String password = tpassword.getText();
            conn c = new conn();
            String query = "select * from login where username = '"+username+"' and password = '"+password+"'";
            
            ResultSet rs =c.s.executeQuery(query);
            if (rs.next()){
                setVisible(false);
                new Home();
            }
            else {
                JOptionPane.showMessageDialog(null, "invalid username or password");
                setVisible(false);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}

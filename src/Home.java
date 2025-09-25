import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Home extends JFrame implements ActionListener {
    JButton add,view,remove,update;
    Home(){
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Home.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1000,500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image =new JLabel(i3);
        image.setBounds(-30,0,1050,500);
        add(image);


        JLabel Title = new JLabel("International Student Management System");
        Title.setBounds(550,25,510,80);
        Title.setFont(new Font("serif", Font.BOLD, 25));
        image.add(Title);

        add = new JButton("Add Student Details");
        add.setBounds(615,125,170,35);
        add.addActionListener(this);
        image.add(add);

        view = new JButton("View Student Details");
        view.setBounds(815,125,170,35);
        view.addActionListener(this);
        image.add(view);

        update = new JButton("Update Student Details");
        update.setBounds(615,185,170,35);
        update.addActionListener(this);
        image.add(update);

        remove = new JButton("Remove Student Details");
        remove.setBounds(815,185,170,35);
        remove.addActionListener(this);
        image.add(remove);


        setSize(1000, 530);
        setLocation(200,50);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == add){
            setVisible(false);
            new Addstudent();

        }
        else if (ae.getSource() == view){
            setVisible(false);
            new Viewstudent();
        }
        else if (ae.getSource() == update){
            setVisible(false);
            new Viewstudent();
        }
        else {
            setVisible(false);
            new Removestudent();

        }

    }
    public static void main(String[] args) {
        new Home();
    }
}

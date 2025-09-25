import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import com.toedter.calendar.*;
import java.util.*;

public class Addstudent extends JFrame implements ActionListener {
    Random ran = new Random();
    int number = ran.nextInt(999999);

    JTextField textname, textfname, textaddress, textphone, textemail, textbatch, textmis, textbranch;

    JDateChooser dcdob;
    JComboBox ceducation;
    JLabel textaddmission;
    JButton add, back;

    Addstudent() {
        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel Title = new JLabel("Add Student Details");
        Title.setBounds(225, 20, 300, 25);
        Title.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(Title);

        JLabel labelname = new JLabel("Name");
        labelname.setBounds(30, 80, 200, 20);
        labelname.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelname);
        textname = new JTextField();
        textname.setBounds(180, 80, 150, 25);
        add(textname);

        JLabel labelfname = new JLabel("Father Name");
        labelfname.setBounds(370, 80, 150, 20);
        labelfname.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelfname);
        textfname = new JTextField();
        textfname.setBounds(500, 80, 150, 25);
        add(textfname);

        JLabel labeldob = new JLabel("Date of Birth");
        labeldob.setBounds(30, 130, 200, 20);
        labeldob.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labeldob);
        dcdob = new JDateChooser();
        dcdob.setBounds(180, 130, 150, 25);
        add(dcdob);

        JLabel labeladdress = new JLabel("Address");
        labeladdress.setBounds(370, 130, 150, 25);
        labeladdress.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labeladdress);
        textaddress = new JTextField();
        textaddress.setBounds(500, 130, 150, 25);
        add(textaddress);

        JLabel labelphone = new JLabel("Phone No");
        labelphone.setBounds(30, 180, 200, 20);
        labelphone.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelphone);
        textphone = new JTextField();
        textphone.setBounds(180, 180, 150, 25);
        add(textphone);

        JLabel labelemail = new JLabel("Email ID");
        labelemail.setBounds(370, 180, 200, 20);
        labelemail.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelemail);
        textemail = new JTextField();
        textemail.setBounds(500, 180, 150, 25);
        add(textemail);

        JLabel labelbatch = new JLabel("Batch");
        labelbatch.setBounds(30, 230, 200, 20);
        labelbatch.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelbatch);
        textbatch = new JTextField();
        textbatch.setBounds(180, 230, 150, 25);
        add(textbatch);

        JLabel labelmis = new JLabel("Mis No");
        labelmis.setBounds(370, 230, 200, 20);
        labelmis.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelmis);
        textmis = new JTextField();
        textmis.setBounds(500, 230, 150, 25);
        add(textmis);

        JLabel labeleducation = new JLabel("Course");
        labeleducation.setBounds(30, 280, 200, 20);
        labeleducation.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labeleducation);
        String courses[] = { "BTech", "MTech", "BA", "MBA", "MSC", "B.COM", "MA", "BBA", "MCA", "PHD" };

        ceducation = new JComboBox<>(courses);
        ceducation.setBackground(Color.WHITE);
        ceducation.setBounds(180, 280, 150, 25);
        add(ceducation);

        JLabel labelbranch = new JLabel("Branch");
        labelbranch.setBounds(370, 280, 200, 20);
        labelbranch.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labelbranch);
        textbranch = new JTextField();
        textbranch.setBounds(500, 280, 150, 25);
        add(textbranch);

        JLabel labeladdmission = new JLabel("Addmission No");
        labeladdmission.setBounds(30, 330, 200, 20);
        labeladdmission.setFont(new Font("Serif", Font.PLAIN, 20));
        add(labeladdmission);
        textaddmission = new JLabel("" + number);
        textaddmission.setBounds(180, 330, 150, 25);
        add(textaddmission);

        add = new JButton("Add Details");
        add.setBounds(180, 380, 150, 35);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("Back");
        back.setBounds(370, 380, 150, 35);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(700, 500);
        setLocation(300, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String Name = textname.getText();
            String Father_Name = textfname.getText();
            String Date_of_Birth = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
            String Address = textaddress.getText();
            String Phone_No = textphone.getText();
            String Email_ID = textemail.getText();
            String Batch = textbatch.getText();
            String Mis_No = textmis.getText();
            String Course = (String) ceducation.getSelectedItem();
            String Branch = textbranch.getText();
            String Addmission_No = textaddmission.getText();

            try {
                conn conn = new conn();
                String query = "insert into student values('" + Name + "','" + Father_Name + "','" + Date_of_Birth
                        + "','" + Address + "','" + Phone_No + "','" + Email_ID + "','" + Batch + "','" + Mis_No + "','"
                        + Course + "','" + Branch + "','" + Addmission_No + "')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details added successfully");
                setVisible(false);
                new Home();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new Addstudent();
    }
}

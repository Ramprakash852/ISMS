import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class Removestudent extends JFrame implements ActionListener{

    Choice cempId;
    JButton delete, back;
    
    Removestudent() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel Title = new JLabel("Remove Student Details");
        Title.setBounds(70,0,400,50);
        Title.setFont(new Font("serif", Font.BOLD, 25));
        add(Title);
        
        JLabel labelempId = new JLabel("Addmission No");
        labelempId.setBounds(70, 80, 100, 30);
        add(labelempId);
        
        cempId = new Choice();
        cempId.setBounds(200, 80, 150, 30);
        add(cempId);
        
        try {
            conn c = new conn();
            String query = "select * from student";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()) {
                cempId.add(rs.getString("Addmission_No"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        JLabel labelname = new JLabel("Name");
        labelname.setBounds(80, 120, 100, 30);
        //labelname.setFont(new Font("serif",Font.PLAIN,25));
        add(labelname);
        
        JLabel lblname = new JLabel();
        lblname.setBounds(200, 120, 100, 30);
       // lblname.setFont(new Font("serif",Font.PLAIN,25));
        add(lblname);
        
        JLabel labelphone = new JLabel("Phone No");
        labelphone.setBounds(80, 170, 100, 30);
        //labelphone.setFont(new Font("serif",Font.PLAIN,25));
        add(labelphone);
        
        JLabel lblphone = new JLabel();
        lblphone.setBounds(200, 170, 100, 30);
        //lblphone.setFont(new Font("serif",Font.PLAIN,25));
        add(lblphone);
        
        JLabel labelemail = new JLabel("Email");
        labelemail.setBounds(80, 220, 100, 30);
        //labelemail.setFont(new Font("serif",Font.PLAIN,25));
        add(labelemail);
        JLabel lblemail = new JLabel();
        lblemail.setBounds(200, 220, 100, 30);
        //labelemail.setFont(new Font("serif",Font.PLAIN,25));
        add(lblemail);
        
        try {
            conn c = new conn();
            String query = "select * from student where Addmission_No = '"+cempId.getSelectedItem()+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()) {
                lblname.setText(rs.getString("Name"));
                lblphone.setText(rs.getString("Phone_No"));
                lblemail.setText(rs.getString("Email_ID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        cempId.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                try {
                    conn c = new conn();
                    String query = "select * from student where Addmission_No = '"+cempId.getSelectedItem()+"'";
                    ResultSet rs = c.s.executeQuery(query);
                    while(rs.next()) {
                        lblname.setText(rs.getString("Name"));
                        lblphone.setText(rs.getString("Phone_No"));
                        lblemail.setText(rs.getString("Email_ID"));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        
        delete = new JButton("Delete");
        delete.setBounds(70, 300, 100,30);
        delete.setBackground(Color.BLACK);
        delete.setForeground(Color.WHITE);
        delete.addActionListener(this);
        add(delete);
        
        back = new JButton("Back");
        back.setBounds(210, 300, 100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        setSize(450, 400);
        setLocation(300, 150);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == delete) {
            try {
                conn c = new conn();
                String query = "delete from student where Addmission_NO = '"+cempId.getSelectedItem()+"'";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Student Information Deleted Sucessfully");
                setVisible(false);
                new Viewstudent();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new Home();
        }
    }


    public static void main(String[] args) {
        new Removestudent();
    }
}

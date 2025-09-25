import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class Updatestudent extends JFrame implements ActionListener {

    JTextField  tffname, tfaddress, tfphone, tfmis, tfemail, tfbatch, tfbranch;
    JLabel lbladdmission_no;
    JButton add, back;
    String Addmission_No;
    
    Updatestudent(String Addmission_No) {
        this.Addmission_No = Addmission_No;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Update Student Details");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);
        
        JLabel labelname = new JLabel("Name");
        labelname.setBounds(100, 150, 150, 30);
        labelname.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelname);
        JLabel lblname = new JLabel();
        lblname.setBounds(250, 150, 150, 30);
        add(lblname);
        
        JLabel labelfname = new JLabel("Father's Name");
        labelfname.setBounds(450, 150, 150, 30);
        labelfname.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelfname);
        tffname = new JTextField();
        tffname.setBounds(600, 150, 150, 30);
        add(tffname);
        
        JLabel labeldob = new JLabel("Date of Birth");
        labeldob.setBounds(100, 200, 150, 30);
        labeldob.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldob);
        JLabel lbldob = new JLabel();
        lbldob.setBounds(250, 200, 150, 30);
        add(lbldob);
        
        JLabel labeladdress = new JLabel("Address");
        labeladdress.setBounds(450, 200, 150, 30);
        labeladdress.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeladdress);
        tfaddress = new JTextField();
        tfaddress.setBounds(600, 200, 150, 30);
        add(tfaddress);
        
        JLabel labelphone = new JLabel("Phone No");
        labelphone.setBounds(100, 250, 150, 30);
        labelphone.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelphone);
        tfphone = new JTextField();
        tfphone.setBounds(250, 250, 150, 30);
        add(tfphone);
        
        JLabel labelemail = new JLabel("Email ID");
        labelemail.setBounds(450, 250, 150, 30);
        labelemail.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelemail);
        tfemail = new JTextField();
        tfemail.setBounds(600, 250, 150, 30);
        add(tfemail);
        
        JLabel labelbatch = new JLabel("Batch");
        labelbatch.setBounds(100, 300, 150, 30);
        labelbatch.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelbatch);
        tfbatch = new JTextField();
        tfbatch.setBounds(250, 300, 150, 30);
        add(tfbatch);

        JLabel labelmis = new JLabel("Mis No");
        labelmis.setBounds(450, 300, 150, 30);
        labelmis.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelmis);
        JLabel lblmis = new JLabel();
        lblmis.setBounds(600, 300, 150, 30);
        add(lblmis);
        
        JLabel labeleducation = new JLabel("Course");
        labeleducation.setBounds(100, 350, 150, 30);
        labeleducation.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeleducation);
        JLabel tfeducation = new JLabel();
        tfeducation.setBounds(250, 350, 150, 30);
        add(tfeducation);
        
        JLabel labelbranch = new JLabel("Branch");
        labelbranch.setBounds(450, 350, 150, 30);
        labelbranch.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelbranch);
        tfbranch = new JTextField();
        tfbranch.setBounds(600, 350, 150, 30);
        add(tfbranch);
          
        JLabel labeladdmission_no = new JLabel("Addmission No");
        labeladdmission_no.setBounds(100, 400, 150, 30);
        labeladdmission_no.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeladdmission_no);
        lbladdmission_no = new JLabel();
        lbladdmission_no.setBounds(250, 400, 150, 30);
        lbladdmission_no.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbladdmission_no);
        
        try {
            conn c = new conn();
            String query = "select * from student where Addmission_No = '"+Addmission_No+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()) {
                lblname.setText(rs.getString("Name"));
                tffname.setText(rs.getString("Father_Name"));
                lbldob.setText(rs.getString("Date_of_Birth"));
                tfaddress.setText(rs.getString("Address"));
                tfbranch.setText(rs.getString("Branch"));
                tfphone.setText(rs.getString("Phone_No"));
                tfemail.setText(rs.getString("Email_ID"));
                tfeducation.setText(rs.getString("Course"));
                lblmis.setText(rs.getString("Mis_No"));
                lbladdmission_no.setText(rs.getString("Addmission_No"));
                tfbatch.setText(rs.getString("Batch"));
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        add = new JButton("Update Details");
        add.setBounds(250, 550, 150, 40);
        add.addActionListener(this);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add(add);
        
        back = new JButton("Back");
        back.setBounds(450, 550, 150, 40);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);
        
        setSize(900, 700);
        setLocation(300, 50);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String Father_Name = tffname.getText();
            String Branch = tfbranch.getText();
            String Address = tfaddress.getText();
            String Phone_No = tfphone.getText();
            String Email_ID = tfemail.getText();
            String Batch = tfbatch.getText();
            
            try {
                conn conn = new conn();
                String query = "update student set Father_Name = '"+Father_Name+"', Address = '"+Address+"', Phone_No = '"+Phone_No+"', Email_ID =  '"+Email_ID+"', Batch = '"+Batch+"', Branch = '"+Branch+"'  where Addmission_No = '"+Addmission_No+"'";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details updated successfully");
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
        new Updatestudent(" ");
    }
}

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import net.proteanit.sql.DbUtils;

public class Viewstudent extends JFrame implements ActionListener {
    JButton search, print, back,update;
    JTable table;
    Choice caddmission_no;
    Viewstudent(){

        getContentPane().setBackground(Color.white);
        setLayout(null);

        JLabel labelsearch = new JLabel("Search by Addmission No");
        labelsearch.setBounds(20,20,150,20);
        add(labelsearch);
        caddmission_no = new Choice();
        caddmission_no.setBounds(180,20,150,20);
        add(caddmission_no);
        try {
            conn c = new conn();
            ResultSet rs = c.s.executeQuery("select * from student");
            while(rs.next()){
                caddmission_no.add(rs.getString("Addmission_No"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }


        table = new JTable();
        try {
            conn c = new conn();
            ResultSet rs = c.s.executeQuery("select * from student");
            table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0,120,900,600);
        add(jsp); 

        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        update = new JButton("Update");
        update.setBounds(220,70,80,20);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(320,70,80,20);
        back.addActionListener(this);
        add(back);

        setSize(900,700);
        setLocation(300,100);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == search){
            String query = "select * from student where Addmission_No = '"+caddmission_no.getSelectedItem()+"'";
            try {
                conn c = new conn();
                ResultSet rs = c.s.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));

                
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
        else if(ae.getSource() == print){
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
        else if(ae.getSource() == update){
            setVisible(false);
            new Updatestudent(caddmission_no.getSelectedItem());

        }
        else {
            setVisible(false);
            new Home();

        }

    }
    public static void main(String[] args) {
        new Viewstudent();
    }
}

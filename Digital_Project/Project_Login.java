import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class GradientButton extends JButton {
    public GradientButton(String text) {
        super(text);
        setContentAreaFilled(false);
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setFont(new Font("Segoe UI", Font.BOLD, 20));
    }
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        // Orange Gradient from #FFA500 to #FF4500
        g2.setPaint(new GradientPaint(0, 0, new Color(255, 165, 0), 0, getHeight(), new Color(255, 69, 0)));
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        super.paintComponent(g);
        g2.dispose();
    }
}
public class Project_Login extends JFrame implements ActionListener
{
  JLabel lb1,lb2,lb3,lb4,lbtitle,lbusername,lbpassword;
  JTextField tfusername;
  JPasswordField tfpassword;
  GradientButton butlogin;
  Project_Login()
  {
    setSize(1275,750);
    setVisible(true);
    setLayout(null);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    getContentPane().setBackground(new Color(245, 245, 245));
    Font fTitle = new Font("Segoe UI", Font.BOLD, 30);
    Font fSubTitle = new Font("Segoe UI", Font.BOLD, 24);
    Font fLabel = new Font("Segoe UI", Font.PLAIN, 20);
    lb1=new JLabel("A Software Project");
    lb2=new JLabel("Digital Products Invoicing and Outsourcing");
    lb3=new JLabel("developed for");
    lb4=new JLabel("Reliance Digital Mall, MG Road, Shivajinagar 5, Pune");
    lbtitle=new JLabel("Login");
    lbusername=new JLabel("Username");
    lbpassword=new JLabel("Password");
    tfusername=new JTextField();
    tfpassword=new JPasswordField();
    butlogin = new GradientButton("Login");
    
    butlogin.addActionListener(this);
   
    
    lb1.setFont(fLabel);
    lb2.setFont(fTitle);
    lb3.setFont(fLabel);
    lb4.setFont(fSubTitle);
    lbtitle.setFont(fSubTitle);
    lbusername.setFont(fLabel);
    lbpassword.setFont(fLabel);
    tfusername.setFont(fLabel);
    tfpassword.setFont(fLabel);
    

    add(lb1);
    add(lb2);
    add(lb3);
    add(lb4);
    add(lbtitle);
    add(lbusername);
    add(tfusername);
    add(lbpassword);
    add(tfpassword);
    add(butlogin);
    
    
    lb1.setBounds(550, 50, 200, 30);
    lb2.setBounds(330, 95, 650, 40);
    lb3.setBounds(575, 150, 200, 30);
    lb4.setBounds(350, 195, 650, 30);
    lbtitle.setBounds(600, 350, 100, 30);
    lbusername.setBounds(450, 400, 120, 30);
    tfusername.setBounds(570, 400, 200, 30);
    lbpassword.setBounds(450, 450, 120, 30);
    tfpassword.setBounds(570, 450, 200, 30);
    butlogin.setBounds(590, 520, 100, 40);
    
    
    tfpassword.addKeyListener(new KeyAdapter() {//for directloin 
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            ActionEvent ae = new ActionEvent(butlogin, ActionEvent.ACTION_PERFORMED, null);
            actionPerformed(ae);
        }
    }
});
    ImageIcon ii=new ImageIcon("Image_Login.jpeg");
    JLabel lbimage=new JLabel(ii);
    add(lbimage); 
    lbimage.setBounds(50,250,750,450);

}
  
  public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == butlogin) {
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "tiger");
                PreparedStatement pst = con.prepareStatement("select count(*) from company_users_login_password where user_name=? AND user_password=?");
                pst.setString(1, tfusername.getText());
                pst.setString(2, new String(tfpassword.getPassword()));
                ResultSet rs = pst.executeQuery();
                rs.next();
                if (rs.getInt(1) > 0) {
                    new Project_Menu();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Sorry you are unauthorized user");
                }
                con.close();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Connection Error: " + e);
            }
          }
        }
  public static void main(String args[])
  {
    new Project_Login();    
  }
}
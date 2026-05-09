import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;

import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.awt.*;

import java.io.File;
import java.io.IOException;

class demo{
    public static void main(String[] args) throws Exception{
        MyFrame m = new MyFrame();
        m.setVisible(true);
    }
}

class MyFrame extends JFrame implements ActionListener,ChangeListener{
    
    // Navigation Variables
    JLabel top_nav;
    JButton service, home, profile, logIn, registration;

    // Helper Variables
    Toolkit tk;
    int w, h;
    Calculate cal;// This is our class to calculate percentage
    static int no = 1;
    Bridge bridge;

    // Service page table variables
    JPanel panel_1, panel_2;
    DefaultTableModel t_model,t_model2;
    JTable tb;
    
    // Service page Form variables 
    JLabel res, inc, exp, dt, ratio,ratio2,ratio3, q1,q2;
    JLabel Er_dt,Er_inc,Er_exp;
    JTextField resTf, incTf, expTf, dtTf;
    JButton service_Add, service_Cancel, service_Calculate, service_ClearAll;

    // LogIn Page variables
    JPanel logIn_panel;
    JLabel LU_name, LU_pass, LU_Title;
    JLabel LEr_Name;
    JTextField LU_nameTf;
    JButton Log_Submit, Log_Cancel;
    JPasswordField LU_passPf;

    // Registration page variables
    JPanel reg_panel;
    JLabel RU_name, RU_pass, RU_pass2, RU_email, RU_Title;
    JLabel REr_name, REr_email, REr_pass, REr_pass2;
    JTextField RU_nameTf, RU_emailTf;
    JButton Reg_Submit, Reg_Cancel;
    JPasswordField RU_passPf, RU_passPf2;
    Validation validator;

    // Profile Page Variables
    JPanel prf_Panel, prf_Panel2, prf_Panel3;
    JTextArea entries_ta, info_ta;
    JButton Monthly, Yearly, Weekly, profile_Search;
    JLabel user_ph, en_month, en_year;
    JLabel PEr_yr,PEr_notFound;
    JTextField mnt_tf, yr_tf;
    static JList<String> mnt_list;
    JSpinner mnt_sp;
    int month;
    int year;
    boolean month_on = true;
    boolean year_on = false;

    // This is used for background image
    JLabel background;
    JLabel Reg_background;
    JLabel log_background;

     MyFrame()throws Exception{
         super("E-Hishob");

         cal = new Calculate();
         bridge = new Bridge();
         tk = Toolkit.getDefaultToolkit();
         w = ((int) tk.getScreenSize().getWidth());
         h = ((int) tk.getScreenSize().getHeight());
         Image icon = Toolkit.getDefaultToolkit().getImage("Logo.png");
         validator = new Validation();
         month = 1;
         
         setIconImage(icon);
         setSize(w,h);
         setDefaultCloseOperation(EXIT_ON_CLOSE);
         setLayout(null);
         getContentPane().setBackground(Color.LIGHT_GRAY);
        
         init_NavBar();
         init_Service_panel();
         init_Home_Panel();
         init_LogIn_Panel();
         init_Reg_Panel();
         init_Profile_Panel();
        
        
         
     }
    
     public void actionPerformed(ActionEvent ae){
        // Navigation buttons
        if(ae.getSource() == service){  
            // Remove other pages containt 
            remove_Panel(1);
            remove_Panel(5);
            
            // Add Service page
            add_Panel(2);

             repaint();
         }else if(ae.getSource() == home){           
             // Add home page  
             add_Panel(1);

             // Remove Other page 
             remove_Panel(2);
             remove_Panel(3);
             remove_Panel(4);
             remove_Panel(5);
             repaint();

         }else if(ae.getSource() == profile){       
             // Add Profile page  
             add_Panel(5);

             // Remove Other pages
             remove_Panel(1);
             remove_Panel(2);
             setSize(w-1,h);
             repaint();
         }else if(ae.getSource() == logIn){
            add_Panel(3);

            remove_Panel(1);
            remove_Panel(2);
            remove_Panel(4);
            
            repaint();
        }else if(ae.getSource() == registration){
            add_Panel(4);

            remove_Panel(1);
            remove_Panel(2);
            remove_Panel(3);
            
            repaint();
        }
              
        // Buttons which are used inside the pages
        if(ae.getSource() == service_Add){
            if(validator.isDateValid(dtTf.getText()) != true){
                dtTf.setText("");
                Er_dt.setText(" Please enter (DD/mm/yyyy)");
                repaint();
            }else if(validator.checkNumbers(incTf.getText()) != true){
                incTf.setText("");
                panel_1.add(Er_inc);
                repaint();
            }else if(validator.checkNumbers(expTf.getText()) != true){
                expTf.setText("");
                panel_1.add(Er_exp);
                repaint();
            }else{
                t_model.addRow(new Object[] {dtTf.getText(),resTf.getText(), incTf.getText(),expTf.getText()});
                
                // Move values for calculation
                cal.addExpense(Double.parseDouble(expTf.getText()));
                cal.addIncome(Double.parseDouble(incTf.getText()));
                bridge.addInBooks(dtTf.getText(), resTf.getText(), Double.parseDouble(incTf.getText()), Double.parseDouble(expTf.getText()));
                Er_dt.setText(" (DD/mm/yyyy)");
                panel_1.remove(Er_inc);
                panel_1.remove(Er_exp);
            }

        }else if(ae.getSource() == service_Cancel){
            resTf.setText(" ");
            incTf.setText(" ");
            expTf.setText(" ");
            dtTf.setText(" ");
        }else if(ae.getSource() == service_Calculate){
            // set parat kelay karan donda claculate dabl tr
            ratio.setText(" Total Expense   :");
            ratio.setText(ratio.getText()+" "+cal.getCurrentExpense()+"/-");
            
            ratio2.setText(" Total Income   :");
            ratio2.setText(ratio2.getText()+" "+cal.getCurrentIncome()+"/-");
            
            ratio3.setText(" Ratio Of Inc & Exp :");
            ratio3.setText(ratio3.getText()+" "+cal.getCurrentRatio()+"%");
            revalidate();
        }else if(ae.getSource() == service_ClearAll){
            resTf.setText(" ");
            incTf.setText(" ");
            expTf.setText(" ");
            dtTf.setText(" ");
            ratio.setText(" Total Expense   :");
            ratio2.setText(" Total Income   :");
            ratio3.setText(" Ratio Of Inc & Exp :");
            
            t_model.getDataVector().removeAllElements();
            repaint();
        }else if(ae.getSource() == Log_Submit){
            boolean rs = bridge.logInClient(LU_nameTf.getText(),String.valueOf(LU_passPf.getPassword()));
            
            if(rs){
                
                remove(logIn);
                remove(registration);
                remove(top_nav);

                add(profile);
                add(service);
                add(top_nav);

                info_ta.setAlignmentX(RIGHT_ALIGNMENT);
                info_ta.setText(""+bridge.finder+"\n"+bridge.getEmail());
                
                remove_Panel(3);
                add_Panel(1);
                logIn_panel.remove(LEr_Name);
                repaint();
            }else{
                logIn_panel.add(LEr_Name);
                LU_nameTf.setText("");
                LU_passPf.setText("");
                repaint();

            }

        }else if(ae.getSource() == Log_Cancel){
            LU_nameTf.setText(" ");
            LU_passPf.setText("");
        }else if(ae.getSource() == Reg_Submit){
            if(validator.isEmailValid(RU_emailTf.getText()) != true){
                RU_emailTf.setText("");
                reg_panel.add(REr_email);
                repaint();
            }else if(validator.isNameValid(String.valueOf(RU_nameTf.getText())) != true){
                RU_nameTf.setText("");
                reg_panel.add(REr_name);
                repaint();
            }else if(validator.isPassValid(String.valueOf(RU_passPf.getPassword())) != true){
                RU_passPf.setText("");
                reg_panel.add(REr_pass);
                repaint();
            }else if(validator.confirmPassword(String.valueOf(RU_passPf.getPassword()), String.valueOf(RU_passPf2.getPassword())) != true){
                RU_passPf2.setText("");
                reg_panel.add(REr_pass2);
                repaint();
            }else{
                bridge.RegisterClient(RU_nameTf.getText(), RU_emailTf.getText(), String.valueOf(RU_passPf.getPassword()));   
                reg_panel.remove(REr_name);
                reg_panel.remove(REr_email);
                reg_panel.remove(REr_pass);
                reg_panel.remove(REr_pass2);

                remove_Panel(4);
                add_Panel(3);
                repaint();
            }

        }else if(ae.getSource() == Reg_Cancel){
            RU_emailTf.setText("");
            RU_nameTf.setText("");
            RU_passPf.setText("");
            RU_passPf2.setText("");
        }else if(ae.getSource() == profile_Search){
            
            if(validator.isYearValid(yr_tf.getText()) != true){
                yr_tf.setText("");
                prf_Panel3.add(PEr_yr);
            }else{
                String d = "Date";
                String r = "Reasons";
                String in = "Income";
                String ex = "Expense";

                year = Integer.parseInt(yr_tf.getText());
                String[] data = null;

                if(month_on){
                    data = bridge.getData(bridge.getID(bridge.finder), month, year);  
                                  
                }else if(year_on){
                   data = bridge.getData(bridge.getID(bridge.finder), year);                
                }else{
                }

                if(data[0] == null){
                  prf_Panel3.add(PEr_notFound);    
                }

                int i = 0;
                entries_ta.setText(String.format("%8s %50s %40s %40s\n", d,r,in,ex));
                entries_ta.append("____________________________________________________________________________________________\n");
                while (data[i] != null) {
                    entries_ta.append(data[i]+"\n");               
                    entries_ta.append("____________________________________________________________________________________________\n");
                    i++;
                }
            }
            repaint();
        }else if(ae.getSource() == Monthly){
            prf_Panel3.add(en_month);
            prf_Panel3.add(mnt_sp);
            repaint();
            year_on = false;
            month_on = true;
        }else if(ae.getSource() == Yearly){
            prf_Panel3.remove(en_month);
            prf_Panel3.remove(mnt_sp);
            repaint();
            year_on = true;
            month_on = false;
        }else{

        }
       
    }
     public void stateChanged(ChangeEvent ce){
        month = monthNumber(String.valueOf(mnt_sp.getValue()));
    }
    
    void init_Service_panel(){
        // ---------- PANEL 1 ----------------------------------------------------------------------------------------
        ratio = new JLabel(" Total Expense   :");
        ratio.setBounds(700, 20, 400, 100);
        ratio.setOpaque(true);
        ratio.setBackground(Color.DARK_GRAY);
        ratio.setFont(new Font("Times New Roman", Font.BOLD, 20));
        ratio.setForeground(Color.ORANGE);

        ratio2 = new JLabel(" Total Income   :");
        ratio2.setBounds(700, 120, 400, 100);
        ratio2.setOpaque(true);
        ratio2.setBackground(Color.DARK_GRAY);
        ratio2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        ratio2.setForeground(Color.ORANGE);

        ratio3 = new JLabel(" Ratio Of Inc & Exp :");
        ratio3.setBounds(700, 220, 400, 100);
        ratio3.setOpaque(true);
        ratio3.setBackground(Color.DARK_GRAY);
        ratio3.setFont(new Font("Times New Roman", Font.BOLD, 20));
        ratio3.setForeground(Color.ORANGE);

         // Enter Reason Lable
         res = new JLabel(" Enter Reason  ");
         res.setBounds(50, 20, 250, 30);
         res.setOpaque(true);
         res.setBackground(Color.DARK_GRAY);
         res.setFont(new Font("Times New Roman", Font.BOLD, 20));
         res.setForeground(Color.ORANGE);
         
         // Text Field
         resTf = new JTextField(25);
         resTf.setBounds(250,20,200,30);
         resTf.setCursor(new Cursor(2));
         
         // --------------------------------------------------------------------------
       // Enter Income Lable
        inc = new JLabel(" Enter Income  ");
        inc.setBounds(50, 80, 250, 30);
        inc.setOpaque(true);
        inc.setBackground(Color.DARK_GRAY);
        inc.setFont(new Font("Times New Roman", Font.BOLD, 20));
        inc.setForeground(Color.ORANGE);
        
         // Error Lable for Income
         Er_inc = new JLabel(" Wrong input please enter numbers !!");
         Er_inc.setBounds(50, 110, 450, 30);
         Er_inc.setOpaque(true);
         Er_inc.setBackground(Color.GRAY);
         Er_inc.setFont(new Font("Arial Black", Font.BOLD, 15));
         Er_inc.setForeground(new Color(159, 0, 0 ));
         
        // Text Field
        incTf = new JTextField(25);
        incTf.setBounds(250,80,200,30);
        incTf.setCursor(new Cursor(2));
        
        // --------------------------------------------------------------------------
        // Enter Expences Lable
        exp = new JLabel(" Enter Expences  ");
         exp.setBounds(50, 140, 250, 30);
         exp.setOpaque(true);
         exp.setBackground(Color.DARK_GRAY);
         exp.setFont(new Font("Times New Roman", Font.BOLD, 20));
         exp.setForeground(Color.ORANGE);
         
         // Error Lable for Expense
         Er_exp = new JLabel(" Wrong input please enter numbers !!");
         Er_exp.setBounds(50, 170, 450, 30);
         Er_exp.setOpaque(true);
         Er_exp.setBackground(Color.GRAY);
         Er_exp.setFont(new Font("Arial Black", Font.BOLD, 15));
         Er_exp.setForeground(new Color(159, 0, 0 ));
         
         // Text Field
         expTf = new JTextField(25);
         expTf.setBounds(250,140,200,30);
         expTf.setCursor(new Cursor(2));
         

         // --------------------------------------------------------------------------
         // Enter Date Lable
         dt = new JLabel(" Enter Date  ");
         dt.setBounds(50, 200, 250, 30);
         dt.setOpaque(true);
         dt.setBackground(Color.DARK_GRAY);
         dt.setFont(new Font("Times New Roman", Font.BOLD, 20));
         dt.setForeground(Color.ORANGE);
         
         // Error Lable for Date
         Er_dt = new JLabel(" (DD/MM/YYYY)");
         Er_dt.setBounds(50, 230, 450, 30);
         Er_dt.setOpaque(true);
         Er_dt.setBackground(Color.GRAY);
         Er_dt.setFont(new Font("Arial Black", Font.BOLD, 15));
         Er_dt.setForeground(new Color(159, 0, 0 ));
         
         // Text Field
         dtTf = new JTextField(25);
         dtTf.setBounds(250,200,200,30);
         dtTf.setCursor(new Cursor(2));
         

         // --------------------------------------------------------------------------
         // add button
        service_Add = new JButton("Add");
        service_Add.setBounds(250, 270, 100, 40);
        service_Add.setBackground(Color.DARK_GRAY);
        service_Add.setForeground(Color.ORANGE);
        service_Add.setFocusPainted(false);
        service_Add.setVisible(true);
        service_Add.setFont(new Font("Times New Roman", Font.BOLD, 20));
        service_Add.addActionListener(this);

        // cancel button
        service_Cancel = new JButton("Cancel");
        service_Cancel.setBounds(150, 270, 100, 40);
        service_Cancel.setBackground(Color.DARK_GRAY);
        service_Cancel.setForeground(Color.ORANGE);
        service_Cancel.setFocusPainted(false);
        service_Cancel.setVisible(true);
        service_Cancel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        service_Cancel.addActionListener(this);

        // Calculate button
        service_Calculate = new JButton("Calculate");
        service_Calculate.setBounds(480, 20, 200, 40);
        service_Calculate.setBackground(Color.DARK_GRAY);
        service_Calculate.setForeground(Color.ORANGE);
        service_Calculate.setFocusPainted(false);
        service_Calculate.setVisible(true);
        service_Calculate.setFont(new Font("Times New Roman", Font.BOLD, 20));
        service_Calculate.addActionListener(this);

         // Clear All button
        service_ClearAll = new JButton("ClearAll");
        service_ClearAll.setBounds(480, 70, 200, 40);
        service_ClearAll.setBackground(Color.DARK_GRAY);
        service_ClearAll.setForeground(Color.ORANGE);
        service_ClearAll.setFocusPainted(false);
        service_ClearAll.setVisible(true);
        service_ClearAll.setFont(new Font("Times New Roman", Font.BOLD, 20));
        service_ClearAll.addActionListener(this);

        panel_1 = new JPanel();
        panel_1.setBounds((w/2)-600, 60, 1200, 400);
        panel_1.setLayout(null);
        panel_1.setBackground(Color.GRAY);
        panel_1.add(resTf);
        panel_1.add(res);
        panel_1.add(incTf);
        panel_1.add(inc);
        panel_1.add(expTf);
        panel_1.add(exp);
        panel_1.add(dtTf);
        panel_1.add(dt);
        panel_1.add(Er_dt);
        panel_1.add(service_Add);
        panel_1.add(service_Cancel);
        panel_1.add(service_Calculate);
        panel_1.add(service_ClearAll);
        panel_1.add(ratio);
        panel_1.add(ratio2);
        panel_1.add(ratio3);


    // ---------- PANEL 2----------------------------------------------------------------------------------------
    // Main Table 
    t_model = new DefaultTableModel();
    tb = new JTable(t_model);
    tb.setBackground(Color.GRAY);
    tb.setForeground(Color.ORANGE);
    tb.setGridColor(Color.BLACK);
    tb.setFont(new Font("Times New Roman", Font.BOLD, 20));
    tb.setRowHeight(30);
    // Set Columns
    t_model.addColumn("Date");
    t_model.addColumn("Reason");
    t_model.addColumn("Income");
    t_model.addColumn("Expences");


    // Dummy Table 
        t_model2 = new DefaultTableModel();
        JTable tb2 = new JTable(t_model2);
        tb2.setBackground(Color.DARK_GRAY);
        tb2.setForeground(Color.ORANGE);
        tb2.setGridColor(Color.BLACK);
        tb2.setFont(new Font("Times New Roman", Font.BOLD, 20));
        tb2.setRowHeight(30);

        // Set Columns
        t_model2.addColumn("Date");
        t_model2.addColumn("Reason");
        t_model2.addColumn("Income");
        t_model2.addColumn("Expences");
        t_model2.insertRow(0, new Object[]{"Date","Description","Income","Expences"});
    

        panel_2 = new JPanel();
        panel_2.setBounds((w/2)-600, 460, 1200, 300);
        panel_2.setBackground(Color.GRAY);
        panel_2.setLayout(new BoxLayout(panel_2, BoxLayout.Y_AXIS));
        panel_2.add(tb2);
        panel_2.add(tb);
    }
     void init_Home_Panel(){
        background=new JLabel(new ImageIcon("main.jpg"));
	    background.setBounds(0, 30, 1550, 800);

        /// Quotes --------------------------------------------------------------------------------------
        q1 = new JLabel("MONEY ISN'T EVERYTHING, But");
        q1.setBounds(100, 100, 1200, 80);
        q1.setFont(new Font("Times New Roman", Font.BOLD, 70));
        q1.setOpaque(true);
        q1.setForeground(Color.ORANGE);
        q1.setBackground(new Color(25, 25, 25, 98));
        
        q2 = new JLabel("EVERYTHING NEEDS MONEY");
        q2.setBounds(100, 190, 1200, 80);
        q2.setFont(new Font("Times New Roman", Font.BOLD, 70));
        q2.setOpaque(true);
        q2.setForeground(Color.ORANGE);
        q2.setBackground(new Color(25, 25, 25, 98));

        // Home Page
        add(q1);
        add(q2);
        add(background);
   }
     void init_LogIn_Panel(){
      
        log_background=new JLabel(new ImageIcon("main.jpg"));
	    log_background.setBounds(0, 30, 1550, 800);

         // Title Login
         LU_Title = new JLabel("                  Log In");
         LU_Title.setBounds(00, 0, 500, 60);
         LU_Title.setOpaque(true);
         LU_Title.setBackground(Color.DARK_GRAY);
         LU_Title.setFont(new Font("Times New Roman", Font.BOLD, 40));
         LU_Title.setForeground(Color.ORANGE);
         
        // Enter Name Lable
        LU_name = new JLabel(" Enter User Name : ");
        LU_name.setBounds(100, 120, 300, 30);
        LU_name.setOpaque(true);
        LU_name.setBackground(Color.DARK_GRAY);
        LU_name.setFont(new Font("Times New Roman", Font.BOLD, 20));
        LU_name.setForeground(Color.ORANGE);
        
        // Text Field
        LU_nameTf = new JTextField(25);
        LU_nameTf.setBounds(100,150,300,30);
        LU_nameTf.setCursor(new Cursor(2));
        
        
      // Enter Password Lable
       LU_pass = new JLabel(" Enter Password : ");
       LU_pass.setBounds(100, 200, 300, 30);
       LU_pass.setOpaque(true);
       LU_pass.setBackground(Color.DARK_GRAY);
       LU_pass.setFont(new Font("Times New Roman", Font.BOLD, 20));
       LU_pass.setForeground(Color.ORANGE);
        
       // Text Field
       LU_passPf = new JPasswordField(25);
       LU_passPf.setBounds(100,230,300,30);
       LU_passPf.setCursor(new Cursor(2));

       
        // Error name Lable
        LEr_Name = new JLabel("     Invalid User Name Or Password !! ");
        LEr_Name.setBounds(50, 280, 400, 40);
        LEr_Name.setOpaque(true);
        LEr_Name.setBackground(Color.GRAY);
        LEr_Name.setFont(new Font("Times New Roman", Font.BOLD, 25));
        LEr_Name.setForeground(new Color(159,0,0));
        
       Log_Submit = new JButton("Submit");
       Log_Submit.setBounds(100, 330, 300, 50);
       Log_Submit.setBackground(Color.DARK_GRAY);
       Log_Submit.setForeground(Color.ORANGE);
       Log_Submit.setFocusPainted(false);
       Log_Submit.setVisible(true);
       Log_Submit.setFont(new Font("Times New Roman", Font.BOLD, 20));
       Log_Submit.addActionListener(this);

       Log_Cancel = new JButton("Cancel");
       Log_Cancel.setBounds(100, 390, 300, 50);
       Log_Cancel.setBackground(Color.DARK_GRAY);
       Log_Cancel.setForeground(Color.ORANGE);
       Log_Cancel.setFocusPainted(false);
       Log_Cancel.setVisible(true);
       Log_Cancel.setFont(new Font("Times New Roman", Font.BOLD, 20));
       Log_Cancel.addActionListener(this);


       logIn_panel = new JPanel();
       logIn_panel.setBounds((w/2)-250, 90, 500, 500);
       logIn_panel.setLayout(null);
       logIn_panel.setBackground(Color.GRAY);
       logIn_panel.add(LU_Title);
       logIn_panel.add(LU_nameTf);
       logIn_panel.add(LU_name);
       logIn_panel.add(LU_passPf);
       logIn_panel.add(LU_pass);
       logIn_panel.add(Log_Cancel);
       logIn_panel.add(Log_Submit);

       

    } 
     void init_Reg_Panel(){
        Reg_background=new JLabel(new ImageIcon("main.jpg"));
	    Reg_background.setBounds(0, 30, 1550, 800);

        // Title Registration
        RU_Title = new JLabel("   Register Your Details");
        RU_Title.setBounds(50, 50, 440, 60);
        RU_Title.setOpaque(true);
        RU_Title.setBackground(Color.DARK_GRAY);
        RU_Title.setFont(new Font("Times New Roman", Font.BOLD, 40));
        RU_Title.setForeground(Color.ORANGE);
        
        // Enter Name Lable
        RU_name = new JLabel(" Enter User Name : ");
        RU_name.setBounds(70, 150, 250, 30);
        RU_name.setOpaque(true);
        RU_name.setBackground(Color.DARK_GRAY);
        RU_name.setFont(new Font("Times New Roman", Font.BOLD, 20));
        RU_name.setForeground(Color.ORANGE);
        
        // Error Lable for name
         REr_name = new JLabel(" User Name is Already Taken !!");
         REr_name.setBounds(70, 180, 400, 30);
         REr_name.setOpaque(true);
         REr_name.setBackground(new Color(115, 115,115, 255));
         REr_name.setFont(new Font("Arial Black", Font.BOLD, 15));
         REr_name.setForeground(new Color(159, 0, 0 ));
         
        // Text Field
        RU_nameTf = new JTextField(25);
        RU_nameTf.setBounds(270,150,200,30);
        RU_nameTf.setCursor(new Cursor(2));
        

        // Enter Email Lable
        RU_email = new JLabel(" Enter Email : ");
        RU_email.setBounds(70, 220, 250, 30);
        RU_email.setOpaque(true);
        RU_email.setBackground(Color.DARK_GRAY);
        RU_email.setFont(new Font("Times New Roman", Font.BOLD, 20));
        RU_email.setForeground(Color.ORANGE);
    
        // Error Lable for email
        REr_email = new JLabel(" PLEASE ENTER VALID EMAIL !!");
        REr_email.setBounds(70, 250, 400, 30);
        REr_email.setOpaque(true);
        REr_email.setBackground(new Color(115, 115,115, 255));
        REr_email.setFont(new Font("Arial Black", Font.BOLD, 15));
        REr_email.setForeground(new Color(159, 0, 0 ));
        
        // Text Field
        RU_emailTf = new JTextField(25);
        RU_emailTf.setBounds(270,220,200,30);
        RU_emailTf.setCursor(new Cursor(2));

      // Enter Password Lable
       RU_pass = new JLabel(" Enter Password : ");
       RU_pass.setBounds(70, 290, 250, 30);
       RU_pass.setOpaque(true);
       RU_pass.setBackground(Color.DARK_GRAY);
       RU_pass.setFont(new Font("Times New Roman", Font.BOLD, 20));
       RU_pass.setForeground(Color.ORANGE);
        
       // Error Lable for password
        REr_pass = new JLabel("At least one [0-9], [A-Z], [a-z], [@#$%^&+=]");
        REr_pass.setBounds(70, 320, 400, 30);
        REr_pass.setOpaque(true);
        REr_pass.setBackground(new Color(115, 115,115, 255));
        REr_pass.setFont(new Font("Arial Black", Font.BOLD, 15));
        REr_pass.setForeground(new Color(159, 0, 0 ));
        
       // Text Field
       RU_passPf = new JPasswordField(25);
       RU_passPf.setBounds(270,290,200,30);
       RU_passPf.setCursor(new Cursor(2));

        // Enter Password Lable
       RU_pass2 = new JLabel(" Confirm Password : ");
       RU_pass2.setBounds(70, 360, 250, 30);
       RU_pass2.setOpaque(true);
       RU_pass2.setBackground(Color.DARK_GRAY);
       RU_pass2.setFont(new Font("Times New Roman", Font.BOLD, 20));
       RU_pass2.setForeground(Color.ORANGE);
        
       // Error Lable for password
       REr_pass2 = new JLabel(" Password Doesn't Match !!");
       REr_pass2.setBounds(70, 390, 400, 30);
       REr_pass2.setOpaque(true);
       REr_pass2.setBackground(new Color(115, 115,115, 255));
       REr_pass2.setFont(new Font("Arial Black", Font.BOLD, 15));
       REr_pass2.setForeground(new Color(159, 0, 0 ));
       
       // Text Field
       RU_passPf2 = new JPasswordField(25);
       RU_passPf2.setBounds(270,360,200,30);
       RU_passPf2.setCursor(new Cursor(2));
       
        
        // Submit and Cancel button Properties

        Reg_Submit = new JButton("Submit");
        Reg_Submit.setBounds(300, 450, 120, 60);
        Reg_Submit.setBackground(Color.DARK_GRAY);
        Reg_Submit.setForeground(Color.ORANGE);
        Reg_Submit.setFocusPainted(false);
        Reg_Submit.setVisible(true);
        Reg_Submit.setFont(new Font("Times New Roman", Font.BOLD, 20));
        Reg_Submit.addActionListener(this);

        Reg_Cancel = new JButton("Cancel");
        Reg_Cancel.setBounds(100, 450, 120, 60);
        Reg_Cancel.setBackground(Color.DARK_GRAY);
        Reg_Cancel.setForeground(Color.ORANGE);
        Reg_Cancel.setFocusPainted(false);
        Reg_Cancel.setVisible(true);
        Reg_Cancel.setFont(new Font("Times New Roman", Font.BOLD, 20));
        Reg_Cancel.addActionListener(this);

        reg_panel = new JPanel();
        reg_panel.setBounds((w/2)-250, 90, 550, 580);
        reg_panel.setLayout(null);
        reg_panel.setBackground(new Color(115, 115,115, 255));
        reg_panel.add(RU_Title);

        reg_panel.add(RU_nameTf);
        reg_panel.add(RU_name);

        reg_panel.add(RU_emailTf);
        reg_panel.add(RU_email);
        
        reg_panel.add(RU_passPf);
        reg_panel.add(RU_pass);
        
        reg_panel.add(RU_passPf2);
        reg_panel.add(RU_pass2);
        
        reg_panel.add(Reg_Cancel);
        reg_panel.add(Reg_Submit);
  
    } 
     void init_NavBar(){
        top_nav = new JLabel("E - H i s h o b");
        top_nav.setBounds(0,0,2000,60);
        top_nav.setOpaque(true);
        top_nav.setBackground(Color.DARK_GRAY);
        top_nav.setForeground(Color.ORANGE);
        top_nav.setFont(new Font("Times New Roman", Font.BOLD, 40));

        home = new JButton("Home");
        home.setBounds(1100, 0, 100, 60);
        home.setBackground(Color.DARK_GRAY);
        home.setForeground(Color.ORANGE);
        home.setFocusPainted(false);
        home.setFont(new Font("Times New Roman", Font.BOLD, 20));
      
        logIn = new JButton("LogIn");
        logIn.setBounds(1220, 0, 100, 60);
        logIn.setBackground(Color.DARK_GRAY);
        logIn.setForeground(Color.ORANGE);
        logIn.setFocusPainted(false);
        logIn.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
        service = new JButton("Service");
        service.setBounds(1220, 0, 100, 60);
        service.setBackground(Color.DARK_GRAY);
        service.setForeground(Color.ORANGE);
        service.setFocusPainted(false);
        service.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
          
        profile = new JButton("Profile");
        profile.setBounds(1340, 0, 100, 60);
        profile.setBackground(Color.DARK_GRAY);
        profile.setForeground(Color.ORANGE);
        profile.setFocusPainted(false);
        profile.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
        registration = new JButton("Registration");
        registration.setBounds(1340, 0, 150, 60);
        registration.setBackground(Color.DARK_GRAY);
        registration.setForeground(Color.ORANGE);
        registration.setFocusPainted(false);
        registration.setFont(new Font("Times New Roman", Font.BOLD, 20));
        
        service.addActionListener(this);
        logIn.addActionListener(this);
        registration.addActionListener(this);
        home.addActionListener(this);
        profile.addActionListener(this);

        add(home);
        add(logIn);
        add(registration);
        add(top_nav);

   }
   
    void init_Profile_Panel(){
        String[] month = {"January","February","March","April","May","June","July","August","September","October","November","December"};

        // _______________________________________________________________________________________________________________
        /// ------- PANEL 1(information of user)-----------------------------------------------------------------------------------
        // _______________________________________________________________________________________________________________
        Monthly = new JButton("MONTH");
        Monthly.setBounds(950,150,150,40);
        Monthly.setOpaque(true);
        Monthly.setBackground(Color.DARK_GRAY);
        Monthly.setForeground(Color.ORANGE);
        Monthly.setFocusPainted(false);
        Monthly.setVisible(true);
        Monthly.setFont(new Font("Times New Roman", Font.BOLD, 20));
        Monthly.addActionListener(this);

        Yearly = new JButton("YEAR");
        Yearly.setBounds(1110,150,150,40);
        Yearly.setOpaque(true);
        Yearly.setBackground(Color.DARK_GRAY);
        Yearly.setForeground(Color.ORANGE);
        Yearly.setFocusPainted(false);
        Yearly.setVisible(true);
        Yearly.setFont(new Font("Times New Roman", Font.BOLD, 20));
        Yearly.addActionListener(this);

        Weekly = new JButton("WEEk");
        Weekly.setBounds(1270,150,150,40);
        Weekly.setOpaque(true);
        Weekly.setBackground(Color.DARK_GRAY);
        Weekly.setForeground(Color.ORANGE);
        Weekly.setFocusPainted(false);
        Weekly.setVisible(true);
        Weekly.setFont(new Font("Times New Roman", Font.BOLD, 20));
        Weekly.addActionListener(this);

        info_ta = new JTextArea();
        info_ta.setBounds(140, 50, 710, 135);
        info_ta.setBackground(Color.DARK_GRAY);
        info_ta.setForeground(Color.ORANGE);
        info_ta.setFont(new Font("Times New Roman", Font.BOLD, 30));
        info_ta.setEditable(false);

        try{

            BufferedImage image = ImageIO.read(new File("profile.jpg"));
            Image scImage = image.getScaledInstance(130, 130, Image.SCALE_SMOOTH);
            ImageIcon imIcon = new ImageIcon(scImage);
            user_ph = new JLabel(imIcon);

        }catch(IOException ie){
            System.out.println(ie.getMessage());
        }
        user_ph.setBounds(10, 50, 130, 135);
        user_ph.setOpaque(true);
        user_ph.setBackground(Color.LIGHT_GRAY);

        prf_Panel = new JPanel();
        prf_Panel.setBounds(0, 20, w, 200);
        prf_Panel.setLayout(null);
        prf_Panel.setBackground(Color.GRAY);
        prf_Panel.add(Monthly);
        prf_Panel.add(Yearly);
        prf_Panel.add(Weekly);
        prf_Panel.add(user_ph);
        prf_Panel.add(info_ta);

        // _______________________________________________________________________________________________________________
        /// ------- PANEL 2(Enteries of books)-----------------------------------------------------------------------------------
        // _______________________________________________________________________________________________________________

        entries_ta = new JTextArea();
        entries_ta.setBounds(20, 20, 800, 500);
        entries_ta.setBackground(Color.DARK_GRAY);
        entries_ta.setForeground(Color.ORANGE);
        entries_ta.setFont(new Font("Times New Roman", Font.BOLD, 20));
        entries_ta.setEditable(false);

        JScrollPane sp = new JScrollPane(entries_ta,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        prf_Panel2 = new JPanel();
        prf_Panel2.setBounds(0, 218, 1270, 500);
        prf_Panel2.setLayout(new BorderLayout());
        prf_Panel2.setBackground(Color.GRAY);
        prf_Panel2.add(sp,BorderLayout.CENTER);
        
        // _______________________________________________________________________________________________________________
        /// ------- PANEL 3(Side Bar)-----------------------------------------------------------------------------------
        // _______________________________________________________________________________________________________________
       
        
        en_month = new JLabel(" Enter Month : ");
        en_month.setBounds(10,20,200,30);
        en_month.setOpaque(true);
        en_month.setBackground(Color.DARK_GRAY);
        en_month.setFont(new Font("Times New Roman", Font.BOLD, 25));
        en_month.setForeground(Color.ORANGE);

        mnt_sp = new JSpinner(new SpinnerListModel(month));
        mnt_sp.setBounds(10,50,200,30);
        mnt_sp.setFont(new Font("Times New Roman", Font.BOLD, 20));
        mnt_sp.addChangeListener(this);
        ((JSpinner.DefaultEditor)mnt_sp.getEditor()).getTextField().setEditable(false);

        
        en_year = new JLabel(" Enter Year : ");
        en_year.setBounds(10,120,200,30);
        en_year.setOpaque(true);
        en_year.setBackground(Color.DARK_GRAY);
        en_year.setFont(new Font("Times New Roman", Font.BOLD, 25));
        en_year.setForeground(Color.ORANGE);

        yr_tf = new JTextField();
        yr_tf.setBounds(10,150,200,30);
        yr_tf.setOpaque(true);
        yr_tf.setBackground(new Color(198,198,198));
        yr_tf.setFont(new Font("Times New Roman", Font.BOLD, 25));
        yr_tf.setForeground(Color.DARK_GRAY);

        PEr_yr = new JLabel("Please Enter Valid Year");
        PEr_yr.setBounds(10,190,200,20);
        PEr_yr.setOpaque(true);
        PEr_yr.setBackground(new Color(158,158,158));
        PEr_yr.setFont(new Font("Times New Roman", Font.BOLD, 18));
        PEr_yr.setForeground(new Color(159,0,0));
        
        profile_Search = new JButton("Search");
        profile_Search.setBounds(50, 220, 100, 60);
        profile_Search.setBackground(Color.DARK_GRAY);
        profile_Search.setForeground(Color.ORANGE);
        profile_Search.setFocusPainted(false);
        profile_Search.setVisible(true);
        profile_Search.setFont(new Font("Times New Roman", Font.BOLD, 20));
        profile_Search.addActionListener(this);

        PEr_notFound = new JLabel("No Entries Found");
        PEr_notFound.setBounds(10,340,200,20);
        PEr_notFound.setOpaque(true);
        PEr_notFound.setBackground(new Color(158,158,158));
        PEr_notFound.setFont(new Font("Times New Roman", Font.BOLD, 25));
        PEr_notFound.setForeground(new Color(159,0,0));
        

        prf_Panel3 = new JPanel();
        prf_Panel3.setBounds(1270, 218, 250, 500);
        prf_Panel3.setLayout(null);
        prf_Panel3.setBackground(new Color(158,158,158));
        prf_Panel3.add(en_month);
        prf_Panel3.add(mnt_sp);
        prf_Panel3.add(yr_tf);
        prf_Panel3.add(en_year);
        prf_Panel3.add(profile_Search);

    }
   
    void add_Panel(int ch){
    // 1 : home
    // 2 : Service
    // 3 : LogIn
    // 4 : Register
    // 5 : Profile

    switch (ch) {
        case 1:
            add(q1);
            add(q2);
            add(background);
            break;
        case 2:
            add(panel_1);
            add(panel_2);
            break;
        case 3:
            add(logIn_panel);
            add(log_background);
            break;
        case 4:
            add(reg_panel);
            add(Reg_background);
            break;
        case 5:
            add(prf_Panel3);
            add(prf_Panel2);
            add(prf_Panel);
            break;
        default:
            break;
    }
    

   }
    void remove_Panel(int ch){
     // 1 : home
     // 2 : Service
     // 3 : LogIn
    // 4 : Register

         switch (ch) {
             case 1:
                 remove(q1);
                 remove(q2);
                 remove(background);
                 break;
             case 2:
                 remove(panel_1);
                 remove(panel_2);
                 break;
             case 3:
                 remove(logIn_panel);
                 remove(log_background);
                 break;
             case 4:
                    remove(reg_panel);
                    remove(Reg_background);
                    break;
             case 5:
                    remove(prf_Panel);
                    remove(prf_Panel2);
                    remove(prf_Panel3);
                    break;
             default:
                 break;
        }
    }
    int monthNumber(String month){
        switch(month){
            case "January":
                return 1;
            case "February":
                return 2;
            case "March":
                return 3;
            case "April":
                return 4;
            case "May":
                return 5;
            case "June":
                return 6;
            case "July":
                return 7;
            case "August":
                return 8;
            case "September":
                return 9;
            case "October":
                return 10;
            case "November":
                return 11;
            case "December":
                return 12;
            default:
                return 0;            
        }
        
    }
   
}


// To Do List
// 3. Validation // 25
// 4. Better UI // 26
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Bridge { 
    Connection con = null;
    PreparedStatement preStm = null;
    Statement stm = null;
    String finder = null;

    public Bridge(){
        try{
            Class.forName("org.sqlite.JDBC");
            con = DriverManager.getConnection("jdbc:sqlite:e_hishob.db");

        }catch(ClassNotFoundException ce){
            System.out.println(ce.getMessage());

        }catch(SQLException se){
            System.out.println(se.getMessage());

        }
    }

    
    void RegisterClient(String name, String email, String password){
        int c_no = getLast();
        finder = name;

       String client = "insert into registration values("+c_no+",'"+name+"','"+email+"','"+password+"');";

       try{          
            preStm = con.prepareStatement(client);
            preStm.execute(); // hya pn work hot
            // ResultSet rs = preStm.executeUpdate();
        }catch(SQLException se){
            System.out.println("SQL Exception");
            System.out.println(se.getMessage());
        }
    }

    boolean logInClient(String name, String password){
        finder = name;
       String target = "Select * From registration where name='"+name+"' and pass='"+password+"';";
       try{        
         stm = con.createStatement();
         ResultSet rs = stm.executeQuery(target);
         
         int id = rs.getInt("c_no");
        if(id == 0){
            return false;
        }else{
            return true;            
        }
        
    } catch(SQLException se){
         System.out.println("SQL Exception");
         System.out.println(se.getMessage());
     }
     return false;
     
    }

    void addInBooks(String date, String reason, double inc, double exp){
        int ac_no = getID(finder);
        int day = getDayFromString(date);
        int month = getMonthFromString(date);
        int year = getYearFromString(date);

        String client = "insert into ac_book values('"+ac_no+"','"+day+"','"+month+"','"+year+"','"+reason+"','"+inc+"','"+exp+"');";
 
        try{          
             preStm = con.prepareStatement(client);
             preStm.execute(); // hya pn work hot
             // ResultSet rs = preStm.executeUpdate();
         }catch(SQLException se){
             System.out.println("SQL Exception");
             System.out.println(se.getMessage());
         }
    }
    int getID(String name){
        String target = "Select * from registration where name='"+name+"';";
        int id = 0;

        try{        
          stm = con.createStatement();
          ResultSet rs = stm.executeQuery(target);
           
          while(rs.next()){
            id = rs.getInt("c_no");
            }  
            return(id);
        } catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }
        return(id);
    }
    int getLast(){
        String target = "Select * from registration";
        int id = 0;

        try{        
          stm = con.createStatement();
          ResultSet rs = stm.executeQuery(target);
           
          while(rs.next()){
            id = rs.getInt("c_no");
            }  
            return(++id);
        } catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }
        return(++id);
    }
    String getEmail(){
        String target = "Select * from registration where name='"+finder+"';";
        String email = null;

        try{        
          stm = con.createStatement();
          ResultSet rs = stm.executeQuery(target);
           
            email = rs.getString("email");
            return(email);

        } catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }
        return(email);
    }
    String[] getData(int id){
        String target = "Select * from ac_book where ac_no="+id+";\"";
        String[] data = new String[100];
        int i =0;
        try{        
          stm = con.createStatement();
          ResultSet rs = stm.executeQuery(target);
            
          while(rs.next()){
            int day = rs.getInt("day");
            int year = rs.getInt("year");
            int month = rs.getInt("month");
            String reason = rs.getString("reason");
            String inc = rs.getString("inc");
            String exp = rs.getString("exp");

            data[i] = String.format("| %02d / %02d / %d | %-20s | %-20s | %-20s |",day,month,year,reason,inc,exp);

            i++;    
        }  
            return(data);
        } catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }
        return(data);
    }
    String[] getData(int id, int mnt, int yr){
        String target = "Select * from ac_book where ac_no="+id+" and month ="+mnt+" and year ="+yr+";";
        String[] data = new String[100];
        int i =0;
        try{        
          stm = con.createStatement();
          ResultSet rs = stm.executeQuery(target);
            
          while(rs.next()){
            int day = rs.getInt("day");
            int year = rs.getInt("year");
            int month = rs.getInt("month");
            String reason = rs.getString("reason");
            String inc = rs.getString("inc");
            String exp = rs.getString("exp");

            data[i] = String.format(" %02d / %02d / %04d  %40s %40s %40s",day,month,year,reason,inc,exp);

            i++;    
        }  
            return(data);
        } catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }
        return(data);
    }
    String[] getData(int id, int yr){
        String target = "Select * from ac_book where ac_no="+id+" and year ="+yr+";";
        String[] data = new String[100];
        int i =0;
        try{        
          stm = con.createStatement();
          ResultSet rs = stm.executeQuery(target);
            
          while(rs.next()){
            int day = rs.getInt("day");
            int year = rs.getInt("year");
            int month = rs.getInt("month");
            String reason = rs.getString("reason");
            String inc = rs.getString("inc");
            String exp = rs.getString("exp");

            data[i] = String.format(" %02d / %02d / %04d  %40s %40s %40s",day,month,year,reason,inc,exp);

            i++;    
        }  
            return(data);
        } catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }
        return(data);
    }

    double getInc(int id){
        String target = "Select * from ac_book where ac_no="+id+";";
        double inc = 0.0;

        try{        
          stm = con.createStatement();
          ResultSet rs = stm.executeQuery(target);
           
          while(rs.next()){
            inc = inc + rs.getDouble("inc");
            }  
        } catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }
        return(inc);
    }

    double getExp(int id){
        String target = "Select * from ac_book where ac_no="+id+";";
        double exp = 0.0;

        try{        
          stm = con.createStatement();
          ResultSet rs = stm.executeQuery(target);
           
          while(rs.next()){
            exp = exp + rs.getDouble("exp");
            }  
        } catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }
        return(exp);
    }

    int getMonthFromString(String date){
        int mnt = 0;

        mnt = Integer.parseInt(date.substring(3, 5));
        
        return(mnt);
    }

    int getYearFromString(String date){
        int yr = 0;
        int start = date.length()-1;
        int end = date.length();

        while(start > 0 ){
            if(date.charAt(start) == '/'){
                start++;
                break;
            }
            start--;
        }   

        yr = Integer.parseInt(date.substring(start, end));
        
        return(yr);
    }

    int getDayFromString(String date){
        int day = 0;

        day = Integer.parseInt(date.substring(0, 2));
        
        return(day);
    }

    boolean checkUserName(String name){
        String qr = "Select * from registration where name = '"+name+"';";

        try{
            stm = con.createStatement();
            ResultSet rs = stm.executeQuery(qr);

            if(rs.getString("name") != null){
                return false;
            }else{
                return true;
            }
            
        }catch(SQLException se){
            System.out.println("SQL Exception");
          System.out.println(se.getMessage());
        }

        return false;
    }
    public static void main(String[] args) {
        Bridge o = new Bridge();
        String[] data = o.getData(2);
        int  i = 0;
        while (data[i] != null) {
            System.out.println(data[i]);
            i++;
        }
    }
}


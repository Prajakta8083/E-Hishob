import java.util.regex.Pattern;

public class Validation {
    Bridge br;

    public boolean isEmailValid(String email) {
      
        // Regular expression to match valid email formats
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                            "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    
        // Compile the regex
        Pattern p = Pattern.compile(emailRegex);
      
        // Check if email matches the pattern
        return email != null && p.matcher(email).matches();
    }

    public boolean isPassValid(String pass){
        String passRegex = "^(?=.*[0-9])" // At least one digit
                       + "(?=.*[a-z])(?=.*[A-Z])" // At least one big and small alphabet
                       + "(?=.*[@#$%^&+=])" // At least one symbol
                       + "(?=\\S+$).{8,20}$"; // Must be 8-20 characters
    
        Pattern p = Pattern.compile(passRegex);
      
        return pass != null && p.matcher(pass).matches();
    }

    public boolean isNameValid(String name){
        br = new Bridge();
        
        if(br.checkUserName(name)){
            return(true);
        }else{
            return(false);
        }
    }
    public boolean confirmPassword(String pass1, String pass2){

        if(pass1.equals(pass2))
        {
            return true;
        }
        return false;
    }

    public boolean isDateValid(String date){
        String dateRegex = "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/([0-9]{4})$";
       
        Pattern p = Pattern.compile(dateRegex);
      
        // Check if email matches the pattern
         if(date != null && p.matcher(date).matches()){

            int Year = Integer.parseInt(date.substring(7, date.length()));
            int Month = Integer.parseInt(date.substring(3, 5));
            int Day = Integer.parseInt(date.substring(0, 2));


            if (Year < 0){
            }
            else{
            	switch (Month)
            	{
            	case 1:
            	case 3:
            	case 5:
            	case 7:
            	case 8:
            	case 10:
            	case 12:
            		if (Day < 1 || Day > 31)
            		{
                        return false;
            		}
            		break;
                
            	case 4:
            	case 6:
            	case 9:
            	case 11:
            		if (Day < 1 || Day >30)
            		{
                         return false;
            		}
            		break;
            	case 2:
            		if (Year % 400 == 0 || (Year % 4 == 0 && Year % 100 != 0))
            		{
            			if (Day < 1 || Day > 29)
            			{
                            return false;
            			}
            			
            		}
            		else
            		{
            			if (Day < 1 || Day >28)
            			{
                            return false;
            			}
            			
            		}
            		break;
            	default:
            		break;
                
            	}
            }
            return true;

        }else{
            return false;
        }
                 
    }

    public boolean checkNumbers(String val){
        int i = 0;
        while(i < val.length()){
            if(val.charAt(i) < 46 ||  val.charAt(i) > 57)
                return false;
            i++;
        }
       
        return true;

   }

    public boolean isYearValid(String year){
        int i = 0;
        if(year == null || year == "")
            return false;

        while(i<year.length()){
            if(year.charAt(i) < 48 || year.charAt(i) > 57){
                return false;
            }
            i++;
        }
        return true;
    }
   public static void main(String[] args) {
        Validation o = new Validation();
        
        if(o.isYearValid("")){
            System.out.println("Valid ");
        }else{
            System.out.println("not Valid");
        }
    }   
}

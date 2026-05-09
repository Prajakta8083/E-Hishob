
public class Calculate {
    double expense;
    double income;
    Bridge bridge;

    void addIncome(double inc){
        income = income + inc;
    }
    
    void addExpense(double exp){
        expense = expense + exp;
    }
    
    double getMonthlyRatio(double income, double expense){
        double result = 0l;
                
        result = expense / income;
        result = result * 100l;

        if(result == 0)
            return 0;            
        if(result > 100.0)
            return 100.0;

        return round(result, 2);
    }

    double getCurrentRatio(){
        double result = 0l;
                
        result = expense / income;
        result = result * 100l;

        if(result == 0)
            return 0;            
        if(result > 100.0)
            return 100.0;

        return round(result, 2);
    }

    double getCurrentIncome(){
        return income;
    }

    double getCurrentExpense(){
        return expense;
    }
    double round(double value, int places) {
        
        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }
}

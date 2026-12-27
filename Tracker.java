import java.util.*;

public class Tracker{
    private final String acountHolder = "";
    private float totalExpenses = 0;
    private final HashMap <String, Float> expenses = new HashMap<>();
    private final Scanner input = new Scanner(System.in);

    public void addExpense(){
        float amt;
        System.out.print("Name of expense: ");
        String expense = input.nextLine();
        
        while(true){
            try {
                System.out.print("Amount spent on " + expense + ": ");
                amt = input.nextFloat();
                input.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input, must enter a dollar amount.\nEx: \"20.99\"");
                input.next();
            }
        }
        expenses.put(expense, amt);
        totalExpenses += amt;
    }

    public void viewExpenses(){
        for(Map.Entry<String, Float> entry : expenses.entrySet()){
            System.out.println(entry.getKey() + " ~ $" + entry.getValue());
        }
        System.out.print("\n");
    }

    public void totalAmt(){
        System.out.println("Total amount spent: $" + totalExpenses + "\n");
    }

    public String getName(){
        return acountHolder;
    }

    @Override
    public String toString(){
        return "Expense Tracker Account Holder: " + acountHolder + "\nTotal Expenses: $" + totalExpenses + "\nExpenses: " + expenses;
    }
}

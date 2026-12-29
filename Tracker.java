import java.io.*;
import java.util.*;

public class Tracker{
    private float totalExpenses = 0;
    private final File csv;
    private final HashMap <String, Float> expenses = new HashMap<>();
    private final Scanner input = new Scanner(System.in);

    public Tracker(File path){
        csv = path;
        loadData();
    }

    public void loadData(){
        BufferedReader reader = null;
        String line;
        try{
            reader = new BufferedReader(new FileReader(csv));
            while((line = reader.readLine()) != null){
                String[] row = line.split(",");
                float price = Float.parseFloat(row[1]);
                totalExpenses += price;
                expenses.put(row[0], price);
            }
        }catch(Exception e){
            System.out.println("There was an error with the file: " + e);
        }
        finally{
            try{
                reader.close();
            }catch(IOException e){
                System.out.println("There was an error");
            }
        }
        System.out.println("Data has been loaded");
    }

    public void addExpense() throws IOException{
        FileWriter writer = new FileWriter(csv, true);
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
        writer.write(expense + ", " + amt + "\n");
        writer.close();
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

    @Override
    public String toString(){
        return "Total Expenses: $" + totalExpenses + "\nExpenses: " + expenses;
    }
}

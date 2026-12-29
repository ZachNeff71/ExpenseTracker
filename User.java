import java.io.*;
import java.util.*;
public class User{
    private final Tracker tracker;
    private final String acountHolder;
    public static ArrayList<User> users = new ArrayList<>();

    public User(String name){
        acountHolder = name;
        File csv = new File("C:\\Users\\zneff\\OneDrive - Widener University\\Widener Work\\VsCode\\ExpenseTracker\\CSVFiles\\" + name + ".csv");
        try{
            if(csv.createNewFile())
                System.out.println("File created");
            else
                System.out.println("File exists");
        }catch(IOException e){
            System.out.println("Loading file failed");
        }
        tracker = new Tracker(csv);
    }

    public void runAcount(){
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to your expense tracker " + acountHolder + "!\n");
        boolean running = true;
        while(running){
            System.out.println("What would you like to do?");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View total Expenses");
            System.out.print("4. Exit");
            int choice;           
            try{
                choice = input.nextInt();
                switch(choice){
                    case 1 -> tracker.addExpense();
                    case 2 -> tracker.viewExpenses();
                    case 3 -> tracker.totalAmt();
                    case 4 -> running = false;
                    default -> System.out.println("Invalid input, must enter a valid integer 1-4");
                }                   
            }
            catch(Exception e){
                System.out.println("Invalid input, must enter a valid integer between 1-4");
                input.next();
            }
        }
        System.out.println("Have a good day " + acountHolder);
    }
}

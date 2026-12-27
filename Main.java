import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Tracker t = new Tracker();
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to your expense tracker!\n");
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
                    case 1 -> t.addExpense();
                    case 2 -> t.viewExpenses();
                    case 3 -> t.totalAmt();
                    case 4 -> running = false;
                    default -> System.out.println("Invalid input, must enter a valid integer 1-4");
                }                   
            }
            catch(Exception e){
                System.out.println("Invalid input, must enter a valid integer between 1-4");
                input.next();
            }
        }
        System.out.println("Have a good day " + t.getName());
    }
}
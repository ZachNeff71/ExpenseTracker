public class Main {
    public static void main(String[] args) {
        CSVGarbageCollection();
        User zach = new User("Zach");
        User.users.add(zach);

        zach.runAcount();
    }

    
    public static void CSVGarbageCollection(){
        //Add garbage collection for the CSV file, so when users are no longer existent they delete
    }
}

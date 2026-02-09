import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        
        System.out.print("Enter your first number: ");
        int firstnum = myScanner.nextInt();
        
        while (true) {
            System.out.print("[1] - Addtion\n[2] - Subtraction\n[3] - Multiplication\n[4] - Division\n[5] - Exit\n");
            System.out.print("Enter your choice: ");
            int choice = myScanner.nextInt();
            System.out.print("Enter your second number: ");
            int secondnum = myScanner.nextInt();
            
            if (choice == 1) {
                firstnum += secondnum;
            } else if (choice == 2) {
                firstnum -= secondnum;
            } else if (choice == 3) {
                firstnum *= secondnum; 
            } else if (choice == 4) {
                firstnum /= secondnum;
            } else if (choice == 5) {
                System.exit(0);
            } else {
                System.out.println("Invalid choice. Please try to put a valid choice...");
            }
            
            System.out.println("Current value is: " + firstnum);

        }
    }
}
import java.util.Random;

public class Main {
    public static void main(String args[]) {
        Random rand = new Random();
        // Randomly choose 1: Delete, 2: Insert, 3: Update
        int choice = rand.nextInt(3) + 1;

        System.out.println("Selected operation: " + choice);

        switch (choice) {
            case 1:
                // Call Delete function with ID 1
                System.out.println("Running Delete operation...");
                Delete.deleteById(1);
                break;
            case 2:
                // Call Insert function with sample data
                System.out.println("Running Insert operation...");
                Insert.insertRecord(2, "new_user", "new_user@gmail.com");
                break;
            case 3:
                // Call Update function with sample data
                System.out.println("Running Update operation...");
                Update.updateById(1, "updated_name", "updated@email.com");
                break;
        }
    }
}
import java.util.Scanner;

public class CircularMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the Circular Queue: ");
        int size = sc.nextInt();

        CircularQueue queue = new CircularQueue(size);

        while (true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Insert");
            System.out.println("2. Remove");
            System.out.println("3. Display");
            System.out.println("4. Front Element");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the element to insert: ");
                    int item = sc.nextInt();
                    if (!queue.insert(item)) {
                        System.out.println("Queue is Full! Cannot insert.");
                    }
                    break;

                case 2:
                    try {
                        System.out.println("Removed Element: " + queue.remove());
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    queue.display();
                    break;

                case 4:
                    try {
                        System.out.println("Front Element: " + queue.front());
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please enter a valid option.");
            }
        }
    }
}

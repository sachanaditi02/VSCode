

import java.util.Scanner;
public class QueueMain 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter queue size: ");
        int size = sc.nextInt();
        CustomQueue queue = new CustomQueue(size);

        while (true) {
            System.out.println("\nChoose an operation:");
            System.out.println("1. Insert");
            System.out.println("2. Remove");
            System.out.println("3. Front");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter value to insert: ");
                        int value = sc.nextInt();
                        if (queue.insert(value)) {
                            System.out.println("Inserted " + value + " into the queue.");
                        }
                        break;

                    case 2:
                        System.out.println("Removed value: " + queue.remove());
                        break;

                    case 3:
                        System.out.println("Front value: " + queue.front());
                        break;

                    case 4:
                        queue.display();
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } 
            catch (Exception e) 
            {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }    
}

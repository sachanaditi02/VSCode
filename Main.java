

import java.util.*;
public class Main 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the stack size:");
        int size=sc.nextInt();
        CustomStack stack=new CustomStack(size);
        while(true)
        {
            System.out.println("Enter the operation");
            System.out.println("1.Push");
            System.out.println("2.Pop");
            System.out.println("3.Peek");
            System.out.println("4.Exit");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();
            try 
            {
                switch (choice) 
                {
                    case 1:
                        System.out.print("Enter value to push: ");
                        int value = sc.nextInt();
                        if (stack.push(value)) {
                            System.out.println("Pushed " + value + " into the stack.");
                        }
                        break;

                    case 2:
                        System.out.println("Popped value: " + stack.pop());
                        break;

                    case 3:
                        System.out.println("Top value: " + stack.peek());
                        break;

                    case 4:
                        System.out.println("Exiting program...");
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

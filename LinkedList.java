import java.util.*;
public class LinkedList 
{
    Node head;
    class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }
    public void insert (int data)
    {
        Node newNode = new Node(data);
        if(head==null)
        {
            head = newNode;
            return;
        }
        Node temp=head;
        while(temp.next!=null)
        {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    public void insertAtBeginning(int data)
    {
        Node newNode = new Node(data);
        newNode.next=head;
        head = newNode;
    }
    public void insertAtPosition(int data, int position)
    {
        Node newNode = new Node(data);
        if(position==0)
        {
            insertAtBeginning(data);
            return;
        }
        Node temp = head;
        for(int i=0;temp!=null&&i<position-1;i++)
        {
            temp = temp.next;
        }
        if(temp==null)
        {
            System.out.println("Position out of range");
            return;
        }
        newNode.next=temp.next;
        temp.next = newNode;
    }
    public void deleteFromBeginning()
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
    }
    public void deleteFromEnd()
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }
        if(head.next==null)
        {
            head = null;
            return;
        }
        Node temp=head;
        while(temp.next.next!=null)
        {
            temp = temp.next;
        }
        temp.next = null;
    }
    public void deleteFromPosition(int position)
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }
        if(position == 1)
        {
            deleteFromBeginning();
            return;
        }
        Node temp=head;
        for(int i=1; temp.next != null && i< position-1; i++)
        {
            temp = temp.next;
        }
        if(temp.next==null)
        {
            System.out.println("Position out of range");
            return;
        }
        temp.next=temp.next.next;
    }
    public boolean search(int key)
    {
        Node temp = head;
        while(temp!=null)
        {
            if(temp.data == key)
            {
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    public void reverse()
    {
        Node prev = null, current = head, next = null;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }
    public void display()
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        Scanner scanner= new Scanner(System.in);

        while (true) 
        {
            System.out.println("\nMenu:");
            System.out.println("1. Insert at end");
            System.out.println("2. Insert at beginning");
            System.out.println("3. Insert at position");
            System.out.println("4. Delete from beginning");
            System.out.println("5. Delete from end");
            System.out.println("6. Delete from position");
            System.out.println("7. Search");
            System.out.println("8. Reverse list");
            System.out.println("9. Display");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to insert: ");
                    list.insert(scanner.nextInt());
                    break;
                case 2:
                    System.out.print("Enter value to insert at beginning: ");
                    list.insertAtBeginning(scanner.nextInt());
                    break;
                case 3:
                    System.out.print("Enter value to insert: ");
                    int value = scanner.nextInt();
                    System.out.print("Enter position: ");
                    int position = scanner.nextInt();
                    list.insertAtPosition(value, position);
                    break;
                case 4:
                    list.deleteFromBeginning();
                    break;
                case 5:
                    list.deleteFromEnd();
                    break;
                case 6:
                    System.out.print("Enter position to delete: ");
                    list.deleteFromPosition(scanner.nextInt());
                    break;
                case 7:
                    System.out.print("Enter value to search: ");
                    System.out.println("Found: " + list.search(scanner.nextInt()));
                    break;
                case 8:
                    list.reverse();
                    break;
                case 9:
                    list.display();
                    break;
                case 10:
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

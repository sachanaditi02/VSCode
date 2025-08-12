
import java.util.*;
class Tree
{
    static class Node
    {
        int data;
        Node left, right;

        public Node(int item)
        {
            data=item;
            left=right=null;
        }
    }

    Node root;
    
    public Node insert(Node root, int key)
    {
        if (root==null)
        {
            return new Node(key);
        }
        if(key <root.data)
        {
            root.left=insert(root.left,key);
        }
        else if(key>root.data)
        {
            root.right=insert(root.right,key);
        }
        return root;
    }

    public boolean search(Node root, int key)
    {
        if (root == null){
            return false;
        }
        if (root.data == key){
            return true;
        }
        else if(key<root.data)
        {
            return search(root.left, key);
        }
        else
        {
            return search(root.right, key);
        }
    }

    public Node delete(Node root, int key)
    {
        if (root == null)
        {
            return root;
        }
        if(key<root.data)
        {
            root.left=delete(root.left,key);

        }
        else if( key> root.data)
        {
            root.right=delete(root.right, key);
        }
        else{
            if(root.left==null)
            {
                return root.right;
            }
            else if(root.right==null)
            {
                return root.left;
            }

            Node temp=minValueNode(root.right);
            root.data=temp.data;
            root.right=delete(root.right, temp.data);
        }
        return root;
    }
    
    private Node minValueNode(Node node)
    {
        Node current = node;
        while (current.left != null)
        {
            current = current.left;
        }
        return current;
    }
    
    public void inorder(Node root)
    {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public void preorder(Node root)
    {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }
    
    public void postorder(Node root)
    {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public int height(Node root)
    {
        if (root == null)
        {
            return -1;
        }
        return Math.max(height(root.left), height(root.right))+1;
    }

    public void levelOrder(Node root)
    {
        if (root == null)
        {
            System.out.println("Tree is Empty");
            return;
        }
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()){
            Node temp=queue.poll();
            System.out.print(temp.data + " ");
            if (temp.left != null) {
                queue.add(temp.left);
            }
            if (temp.right != null) {
                queue.add(temp.right);
            }
        }
        System.out.println();
    }

    public void display(Node root, int level)
    {
        if(root==null)
        {
            return;
        }
        display(root.right, level+1);
        System.out.println(" ".repeat(level)+root.data);
        display(root.left, level+1);
    }

    public static void main(String args[])
    {
        Tree tree = new Tree();
        Scanner sc=new Scanner(System.in);
        int choice, value;

        while (true) {
            System.out.println("\n====== Binary Search Tree (BST) Operations ======");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Search");
            System.out.println("4. Inorder Traversal");
            System.out.println("5. Preorder Traversal");
            System.out.println("6. Postorder Traversal");
            System.out.println("7. Levelorder Traversal");
            System.out.println("8. Height of BST");
            System.out.println("9. Display BST Structure");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            
            switch (choice) 
            {
                case 1:
                    System.out.print("Enter value to insert: ");
                    value = sc.nextInt();
                    tree.root = tree.insert(tree.root, value);
                    System.out.println(value + " inserted successfully.");
                    break;
                
                case 2:
                    System.out.print("Enter value to delete: ");
                    value = sc.nextInt();
                    if (tree.search(tree.root, value)) {
                        tree.root = tree.delete(tree.root, value);
                        System.out.println(value + " deleted successfully.");
                    } else {
                        System.out.println(value + " not found in the BST.");
                    }
                    break;
             
                case 3:
                    System.out.print("Enter value to search: ");
                    value = sc.nextInt();
                    if (tree.search(tree.root, value)) {
                        System.out.println(value + " found in the BST.");
                    } else {
                        System.out.println(value + " not found in the BST.");
                    }
                    break;

                case 4:
                    System.out.println("Inorder Traversal:");
                    tree.inorder(tree.root);
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Preorder Traversal:");
                    tree.preorder(tree.root);
                    System.out.println();
                    break;

                case 6:
                    System.out.println("Postorder Traversal:");
                    tree.postorder(tree.root);
                    System.out.println();
                    break;

                case 7:
                    System.out.println("Level Order Traversal:");
                    tree.levelOrder(tree.root);
                    break;

                case 8:
                    System.out.println("Height of BST: " + tree.height(tree.root));
                    break;

                case 9:
                    System.out.println("Tree Structure:");
                    tree.display(tree.root, 0);
                    break;

                case 10:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a valid option.");
            }
        }
    }
}
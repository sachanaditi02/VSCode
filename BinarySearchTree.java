import java.util.*;
class TreeNode 
{
    int val;
    TreeNode left, right;
    TreeNode(int item) 
    {
        val = item;
        left = right = null;
    }
}

class BinarySearchTree 
{
    TreeNode root;
    void insert(int key) 
    {
        root = insertRec(root, key);
    }

    TreeNode insertRec(TreeNode root, int key) 
    {
        if (root == null) 
        {
            root = new TreeNode(key);
            return root;
        }
        if (key < root.val)
        {
            root.left = insertRec(root.left, key);
        }
        else if (key > root.val)
        {
            root.right = insertRec(root.right, key);
        }
        return root;
    }
    
    void deleteKey(int key) 
    {
        root = deleteRec(root, key);
    }
    TreeNode deleteRec(TreeNode root, int key) 
    {
        if (root == null) return root;
        {
        if (key < root.val)
        {
            root.left = deleteRec(root.left, key);
        }
        else if (key > root.val)
        {
            root.right = deleteRec(root.right, key);
        }
        else 
        {
            if (root.left == null)
            {
                return root.right;
            }
            else if (root.right == null)
            {
                return root.left;
            }
            root.val = minValue(root.right);
            root.right = deleteRec(root.right, root.val);
        }
        }
        return root;
    }

    int minValue(TreeNode root) 
    {
        int minv = root.val;
        while (root.left != null) 
        {
            minv = root.left.val;
            root = root.left;
        }
        return minv;
    }

    void levelOrderTraversal() 
    {
        if (root == null) 
            return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) 
        {
            TreeNode tempNode = queue.poll();
            System.out.print(tempNode.val + " ");
            if (tempNode.left != null) queue.add(tempNode.left);
            if (tempNode.right != null) queue.add(tempNode.right);
        }
    }

    
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        BinarySearchTree tree = new BinarySearchTree();
        System.out.print("Enter no nodes");
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            int x=sc.nextInt();
            tree.insert(x);
        }
        

        System.out.println("Level order traversal of the BST:");
        tree.levelOrderTraversal();

        System.out.println("\nInsert a node:");
        int u=sc.nextInt();
        tree.insert(u);
        tree.levelOrderTraversal();

        sc.close();
    }
}

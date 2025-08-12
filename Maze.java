import java.util.*;
public class Maze
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        //System.out.println("Enter the dimension of the maze:");
        //int n=sc.nextInt();
        //System.out.println(countpath(n,n));
        //paths("",n,n);
        boolean arr[][]={
            {true, true, true},
            {true, true, true},
            {true, true, true},
        };
        int[][] path=new int[arr.length][arr[0].length];
        allPathPrint("", arr, 0, 0,path,1);        
        sc.close();
    }

    static int countpath(int r, int c)
    {
        if(r==1 || c==1)
        { 
            return 1;
        }

        int left=countpath(r-1, c);
        int right=countpath(r, c-1);

        return right+left;

    }

    static void paths(String Processed, int r, int c)
    {
        if(r==1&& c==1)
        {
            System.out.println(Processed);
        }

        if(r>1)
        {
            paths(Processed+"D", r-1, c);
        }

        if(c>1)
        {
            paths(Processed+"R",r, c-1);
        }

    }

    static ArrayList<String> pathList(String Processed, int r, int c)
    {
        if(r==1&& c==1)
        {
            ArrayList<String> list=new ArrayList<>();
            list.add(Processed);
            return list;
        }

        ArrayList<String> list=new ArrayList<>();

        if(r>1)
        {
            list.addAll(pathList(Processed+"D", r-1, c));
        }

        if(c>1)
        {
            list.addAll(pathList(Processed+"R",r, c-1));
        }
        return list;
    }

    static ArrayList<String> pathDiagonal(String Processed, int r, int c)
    {
        if(r==1&& c==1)
        {
            ArrayList<String> list=new ArrayList<>();
            list.add(Processed);
            return list;
        }

        ArrayList<String> list=new ArrayList<>();

        if(r>1 && c>1)
        {
            list.addAll(pathDiagonal(Processed+"N", r-1, c-1));
        }
        if(r>1)
        {
            list.addAll(pathDiagonal(Processed+"D", r-1, c));
        }

        if(c>1)
        {
            list.addAll(pathDiagonal(Processed+"R",r, c-1));
        }
        return list;
    }

    static void allPath(String Processed, boolean[][] maze, int r, int c)
    {
        if(r==maze.length-1 && c==maze[0].length-1)
        {
            System.out.println(Processed);
            return;
        }
        if(!maze[r][c])
        {
            return;
        }

        maze[r][c]=false;
        
        if(r<maze.length-1)
        {
            allPath(Processed+"D",maze, r+1, c);
        }

        if(c<maze[0].length-1)
        {
            allPath(Processed+"R",maze,r, c+1);
        }

        if(r>0)
        {
            allPath(Processed+"U",maze, r-1, c);
        }

        if(c>0)
        {
            allPath(Processed+"L",maze,r, c-1);
        }

        maze[r][c]=true;
    } 
    
    static ArrayList<String> allPathList(String Processed, boolean[][] maze, int r, int c)
    {
        if(r==maze.length-1 && c==maze[0].length-1)
        {
            ArrayList<String> list=new ArrayList<>();
            list.add(Processed);
            return list;
        }
        ArrayList<String> list=new ArrayList<>();
        if(!maze[r][c])
        {
            return list;
        }
        
        maze[r][c]=false;
        
        if(r<maze.length-1)
        {
            list.addAll(allPathList(Processed+"D",maze, r+1, c));
        }

        if(c<maze[0].length-1)
        {
            list.addAll(allPathList(Processed+"R",maze,r, c+1));
        }

        if(r>0)
        {
            list.addAll(allPathList(Processed+"U",maze, r-1, c));
        }

        if(c>0)
        {
            list.addAll(allPathList(Processed+"L",maze,r, c-1));
        }

        maze[r][c]=true;
        return list;
    }
    
    
    static void allPathPrint(String Processed, boolean[][] maze, int r, int c, int[][] path, int step)
    {
        if(r==maze.length-1 && c==maze[0].length-1)
        {
            path[r][c]=step;
            for(int[] arr:path)
            {
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(Processed);
            System.out.println();
            return;
        }
        if(!maze[r][c])
        {
            return;
        }

        maze[r][c]=false;
        path[r][c]=step;
        
        if(r<maze.length-1)
        {
            allPathPrint(Processed+"D",maze, r+1, c, path, step+1);
        }

        if(c<maze[0].length-1)
        {
            allPathPrint(Processed+"R",maze,r, c+1, path, step+1);
        }

        if(r>0)
        {
            allPathPrint(Processed+"U",maze, r-1, c, path, step+1);
        }

        if(c>0)
        {
            allPathPrint(Processed+"L",maze,r, c-1, path, step+1);
        }

        maze[r][c]=true;
        path[r][c]=0;
    } 
}

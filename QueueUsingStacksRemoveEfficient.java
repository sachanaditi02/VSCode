package DSA.StacksQueues;

import java.util.Stack;

public class QueueUsingStacksRemoveEfficient 
{
    public static void main(String args[])
    {

    }
    
}
class StacksQueues
{
    private Stack<Integer> first;
    private Stack<Integer> sec;
    public StacksQueues()
    {
        first = new Stack<Integer>();
        sec = new Stack<Integer>();
    }
    public void add(int item)
    {
        while(!first.isEmpty())
        {
            sec.push(first.pop());
        }
        first.push(item);
        while(!sec.isEmpty())
        {
            first.push(sec.pop());
        }
    }
    public int remove()
    {
        return first.pop();
    }
    public int peek() throws Exception
    {
        return first.peek();
    }
    public boolean isEmpty()
    {
        return first.isEmpty();
    }
}



package DSA.StacksQueues;
import java.util.*;
public class QueueUsingStack 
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
        first.push(item);
    }
    public int remove()
    {
        while(!first.isEmpty())
        {
            sec.push(first.pop());
        }
        int removed=sec.pop();
        while(!sec.isEmpty())
        {
            first.push(sec.pop());
        }
        return removed;
    }
    public int peek() throws Exception
    {
        while(!first.isEmpty())
        {
            sec.push(first.pop());
        }
        int peeked=sec.pop();
        while(!sec.isEmpty())
        {
            first.push(sec.pop());
        }
        return peeked;
    }
    public boolean isEmpty()
    {
        return first.isEmpty();
    }
}

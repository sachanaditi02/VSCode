import java.util.*;
public class SkipChar
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String/Word");
        String str=sc.nextLine();
        System.out.println(Skip1(str));
        sc.close();
    }
    static void Skip(String processed, String unprocessed)
    {
        if(unprocessed.isEmpty())
        {
            System.out.println(processed);
            return;
        }
        char ch=unprocessed.charAt(0);
        if(ch=='a')
        {
            Skip(processed, unprocessed.substring(1));
        }
        else
        {
            Skip(processed+ch, unprocessed.substring(1));
        }
    }
    static String Skip1( String unprocessed)
    {
        if(unprocessed.isEmpty())
        {
            return "";
        }
        char ch=unprocessed.charAt(0);
        if(ch=='a')
        {
           return Skip1(unprocessed.substring(1));
        }

        return ch+ Skip1(unprocessed.substring(1));
       
    }
}

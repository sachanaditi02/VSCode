import java.util.*;
public class SkipString 
{
        public static void main(String[] args) 
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the String/Word");
            String str=sc.nextLine();
            Skip("",str);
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
            
            if(unprocessed.startsWith("apple"))
            {
                Skip(processed, unprocessed.substring(5));
            }
            else
            {
                Skip(processed+unprocessed.charAt(0), unprocessed.substring(1));
            }
        }
        static String Skip1( String unprocessed)
        {
            if(unprocessed.isEmpty())
            {
                return "";
            }

            if(unprocessed.startsWith("apple"))
            {
               return Skip1(unprocessed.substring(5));
            }
    
            return unprocessed.charAt(0)+ Skip1(unprocessed.substring(1));
           
        }
    }
       


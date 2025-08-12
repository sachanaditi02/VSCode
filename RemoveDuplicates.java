import java.util.*;
class RemoveDuplicates
{
    public static String RemoveDupli(String s)
    {
        if(s.length()<=1)
            return s;

        StringBuilder sb=new StringBuilder();
        int i =0;
        boolean hasDuplicate=false;

        while(i<s.length())
        {
            int j=i+1;
            while(j<s.length()&&s.charAt(i)==s.charAt(j))
            {
                j++;
            }
            if(j==i+1)
            {
                sb.append(s.charAt(i));
            }
            else
            {
                hasDuplicate=true;
            }
            i=j;
        }
        if(hasDuplicate)
        {
            return RemoveDupli(sb.toString());
        }
        else{
            return sb.toString();
        }
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.println(RemoveDupli(s));
    }
}
import java.util.*;
public class ZeroCount 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int L=sc.nextInt();
        int K=sc.nextInt();

        System.out.println(longestZeroBlock(L,K));
        sc.close();
    }
    public static int longestZeroBlock(int L, int K)
    {
        if(K==0)
        {
            return L;
        }
        if(K==L)
        {
            return 0;
        }
        int Zero = L - K;
        int gaps = K + 1; 

        int minZeros = Zero / gaps;
        int extraZeros = Zero % gaps;

        return (extraZeros > 0) ? minZeros + 1 : minZeros;
    }
}

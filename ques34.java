import java.util.*;
class q34
{
    public static void main(String args[])
    {
        int i,j,c;
        for(i=5;i>=1;i--)
        {
            c=1;
            for(j=1;j<=i;j++)
            {
                System.out.print(c);
                c++;
            }
            System.out.println();
        }
    }
}
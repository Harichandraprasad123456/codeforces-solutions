import java.util.*;

public class Main 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner (System.in);
        int t=sc.nextInt();
        while(t-->0)
        {
            int n=sc.nextInt();
            int a[]=new int[n];
             for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            double max_avg=0;
            for(int i=0;i<n;i++)
            {
                int sum=0;
                for(int j=i;j<n;j++)
                {
                    sum+=a[j];
                    double avg=(double)sum/(j-i+1);
                    max_avg=Math.max(max_avg,avg);

                }
            }
            System.out.println(max_avg);
        }

    }
    
}

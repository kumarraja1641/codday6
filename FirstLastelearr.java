import java.util.*;
public class FirstLastelearr
{
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args)
    {
        System.out.println("enter the size of array");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("enter the  array elements");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("enter the target elemnt");
        int k=sc.nextInt();
        
        int[] res=firstlast(arr,k);
        System.out.println(Arrays.toString(res));

    }
    public static int[] firstlast(int[] arr,int k)
    {
        int z=leftmost(arr,k);
        int z2=rightmost(arr,k);
        return new int[]{z,z2};

    }
    public static int leftmost(int[] arr,int k)
    {
        int l=0,r=arr.length-1;
        while(l<=r)
        {
            int mid=l+(r-l)/2;
            if(arr[mid]<=k)
            {
                l=mid+1;
            }
            else
                r=mid-1;
        }

        if(r<0 || arr[r]!=k)
            return -1;
        else
            return r;
    }
     public static int rightmost(int[] arr,int k)
     {
         int l=0,r=arr.length-1;
        while(l<=r)
        {
            int mid=l+(r-l)/2;
            if(arr[mid]>=k)
            {
                r=mid-1;
            }
            else
                l=mid+1;
        }

        if(l>=arr.length || arr[l]!=k)
            return -1;
        else
            return l;
     }
}

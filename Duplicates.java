import java.util.Arrays;

public class Duplicates {
    public static void main(String[] args) {
        int arr[]={1,2,2,3,4,4,5};
        int arr1[]=new int[arr.length];int j=0;
        for(int i=0;i<arr.length;i++)
        {
            if(i==0 || arr[i]!=arr[i-1])
            {
                arr1[j]=arr[i];
                j++;
            }
        }System.out.println(Arrays.toString(arr1));
    }
    
}

public class Seperate {
    public static void main(String[] args) {
        int arr[]={1,-2,0,3,-4,0};
        int p=0,n=0,z=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>0)
            {
                p++;
            }
            else if(arr[i]<0)
            {
                n++;
            }
            else{
                z++;
            }
        }System.out.println("positive:"+p);
        System.out.println("negative:"+n);
        System.out.println("zero:"+z);
    }
    
}

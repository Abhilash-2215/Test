public class Array3 {
    public static void main(String[] args) {
        int arr[]={2,3,2,5,3,2,5,7};
        boolean[] flag= new boolean[arr.length];
        for(int i=0;i<arr.length;i++)
        {
            if(flag[i])
            {
                continue;
            }
            int count=0;
            for(int j=0;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                    flag[i]=true;
                }
            }System.out.println("num of"+arr[i]+"times"+count);
        }
        
    }
    
}

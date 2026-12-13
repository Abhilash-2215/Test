public class Sum {
    public static void main(String[] args) {
        int num = 9876;
        while (num >= 10) {
            int sum = 0;
            while (num > 0) {
                int temp = num % 10;
                sum += temp;
                num /= 10;
            }
            num = sum;
        }
        System.out.println(num);
    }
}

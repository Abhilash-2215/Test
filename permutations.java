
public class permutations{

    static void permute(String s, int start) {

        if (start == s.length() - 1) {
            System.out.print(s + " ");
            return;
        }

        for (int i = start; i < s.length(); i++) {

            char arr[] = s.toCharArray();

            char temp = arr[start];
            arr[start] = arr[i];
            arr[i] = temp;

            permute(new String(arr), start + 1);
        }
    }

    public static void main(String[] args) {

        String s = "abc";

        permute(s, 0);
    }
}

public class Main {
    public static void main(String[] args) {

        String s = "abcabcbb";

        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            String temp = "";

            for (int j = i; j < s.length(); j++) {

                if (temp.indexOf(s.charAt(j)) == -1) {

                    temp = temp + s.charAt(j);

                    max = Math.max(max, temp.length());

                } else {
                    break;
                }
            }
        }

        System.out.println(max);
    }
}

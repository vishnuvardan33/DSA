
public class SubSets {

    public static void findsubsets(String str, String ans, int i) {
        //base case
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("Empty String");
            } else {
                System.out.println(ans);
            }
            return;
        }
        //include the current character
        findsubsets(str, ans + str.charAt(i), i + 1);
        //exclude the current character
        findsubsets(str, ans, i + 1);
    }

    public static void main(String[] args) {
        String str = "abc";
        findsubsets(str, "", 0);
    }
}

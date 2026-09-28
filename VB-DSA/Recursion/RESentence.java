
public class RESentence {

    static String reverse(String s) {
        if (s.indexOf(" ") == -1) {
            return s;
        }
        int index = s.indexOf(" ");
        String first = s.substring(0, index);
        String second = s.substring(index + 1);

        return reverse(second) + " " + first;
    }

    public static void main(String[] args) {
        System.out.print(reverse("vishnu is great"));
    }

}

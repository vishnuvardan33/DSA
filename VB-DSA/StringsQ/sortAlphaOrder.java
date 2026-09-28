
public class sortAlphaOrder {

    public static void main(String[] args) {
        String str = "helloa";
        char[] charArray = str.toCharArray();
        java.util.Arrays.sort(charArray);
        String sortedStr = new String(charArray);
        System.out.println("Sorted string in alphabetical order: " + sortedStr);
    }
}

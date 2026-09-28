
public class nameToascii {

    public static void main(String[] args) {
        String str = "Hello";
        for (int i = 0; i < str.length(); i++) {
            int ascii = (int) str.charAt(i);
            System.out.println("ASCII value of " + str.charAt(i) + " is: " + ascii);
        }
        char a = 'A';
        int s = (int) a;
        System.out.println("ASCII value of " + a + " is: " + s);
    }
}

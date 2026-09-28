
public class calculateSpace {

    public static void main(String[] args) {
        String str = "Hello World    hi\nThisisateststring.Itcontainsspaces,tabs,andnewlines.";
        int spacecount = 0;
        int tabcount = 0;
        int newlinecount = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                spacecount++;
            }
            if (str.charAt(i) == '\t') {
                tabcount++;
            }
            if (str.charAt(i) == '\n') {
                newlinecount++;
            }
        }
        System.out.println("Number of spaces: " + spacecount);
        System.out.println("Number of tabs: " + tabcount);
        System.out.println("Number of newlines: " + newlinecount);
    }
}

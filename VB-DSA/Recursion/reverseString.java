import java.util.*;
public class reverseString{
	
	static String reverse(String s, int i) {
    		if (i < 0) {
        		return "";
    		}

    		return s.charAt(i) + reverse(s, i - 1);
	}

	public static void main(String[] args){
		System.out.print(reverse("vishnu",5));
	}



}
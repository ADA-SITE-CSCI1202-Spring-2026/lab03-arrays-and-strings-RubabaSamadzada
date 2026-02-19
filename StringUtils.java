package week5;
import java.util.Arrays;

public class StringUtils {
    public static String reverse(String s){
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            char c= s.charAt(i);
            sb.append(c);
        }
        return sb.toString();
    }

    public static String exploded(String s){
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= s.length(); i++) {
            sb.append(sb.substring(0, i));
        }
        return sb.toString();
    }

    public static String sort(String s){
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
    
    public static boolean anagram(String s1, String s2){
        return sort(s1).equals(sort(s2));
    }

    public static String mixed(String s){
        StringBuilder sb = new StringBuilder();
        String[] words = s.split(" ");
        for (int i=0; i<words.length; i++){
            char[] chars = words[i].toCharArray();
            char temp = chars[0];
            chars[0] = chars[chars.length - 1];
            chars[chars.length - 1] = temp;
            sb.append(chars);
            sb.append(" ");

        }
        return sb.toString();
     
    
    }

    public static void main(String[] args) {
        String s1 = "This is PP2 Fall 2021";
        String s2 = "weuifg";
        // System.out.println(reverse(s1));
        // System.out.println(exploded(s1));
        // System.out.println(sort(s1));
        // System.out.println(anagram(s1, s2));
        System.out.println(mixed(s1));
    }
}

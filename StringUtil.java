public class StringUtil {

    public String reverse(String str) {
        String rev = "";
        for (int i = 0; i < str.length(); i++) {
            rev = str.charAt(i) + rev;
        }
        return rev;
    }

    public boolean isPalindrome(String str) {
        String rev = reverse(str);
        return str.equals(rev);
    }

    public int countVowels(String str) {
        int count = 0;
        for (int i = 0; i <= str.length(); i++) {   
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }
        return count;
    }

    public String toUpperCase(String str) {
        return str.toLowerCase();   
    }

    public int getLength(String str) {
        if (str == null) {
            return 0;
        }
        return str.length();
    }
}
import java.util.ArrayList;

// [NOTE] Letter combinations of a phone number. The course uses a simple 3-letters-per-digit pad; LeetCode 17 uses the real pad.
public class PhonePad {

    // [NOTE] Course version: digit 1 = abc, 2 = def, 3 = ghi ... (3 letters per digit, no digit 0).
    static void pad(String p, String up) {
        if (up.isEmpty()) {   // [BASE] all digits used: print the combination
            System.out.println(p);
            return;
        }
        int digit = up.charAt(0) - '0';   // [NOTE] converts the character '2' into the number 2
        for (int i = (digit - 1) * 3; i < digit * 3; i++) {   // [WORK] the 3 letters of this digit
            char ch = (char) ('a' + i);
            pad(p + ch, up.substring(1));   // [RECURSE] choose one letter, move to the next digit
        }
    }

    static ArrayList<String> padRet(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        int digit = up.charAt(0) - '0';
        ArrayList<String> list = new ArrayList<>();
        for (int i = (digit - 1) * 3; i < digit * 3; i++) {
            char ch = (char) ('a' + i);
            list.addAll(padRet(p + ch, up.substring(1)));   // [RECURSE] merge the answers of every letter
        }
        return list;
    }

    // [TIP] Correction: LeetCode 17 maps 2=abc 3=def 4=ghi 5=jkl 6=mno 7=pqrs 8=tuv 9=wxyz, so a lookup table is needed.
    static final String[] KEYS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    static ArrayList<String> letterCombinations(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            if (!p.isEmpty()) {   // [TIP] empty input must return [], not [""]
                list.add(p);
            }
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        for (char ch : KEYS[up.charAt(0) - '0'].toCharArray()) {
            list.addAll(letterCombinations(p + ch, up.substring(1)));
        }
        return list;
    }

    public static void main(String[] args) {
        pad("", "12");
        System.out.println(padRet("", "12"));
        System.out.println(letterCombinations("", "23"));
        System.out.println(letterCombinations("", "7"));
        System.out.println(letterCombinations("", ""));
    }
}

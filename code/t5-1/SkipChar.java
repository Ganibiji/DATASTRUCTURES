// [RECURSE] Remove every 'a' from a string using recursion: "baccad" -> "bccd".
public class SkipChar {

    // [NOTE] Way 1: pass the answer-so-far (processed) as an argument; the remaining input is "unprocessed".
    static void skip(String processed, String unprocessed) {
        if (unprocessed.isEmpty()) {                  // [BASE] base condition: nothing left to look at
            System.out.println(processed);
            return;
        }
        char ch = unprocessed.charAt(0);
        if (ch == 'a') {
            skip(processed, unprocessed.substring(1));            // [RECURSE] drop it
        } else {
            skip(processed + ch, unprocessed.substring(1));       // [RECURSE] keep it
        }
    }

    // [NOTE] Way 2: create the answer inside the function and RETURN it (no answer argument).
    static String skip2(String unprocessed) {
        if (unprocessed.isEmpty()) {   // [BASE] base condition: stop recursing here
            return "";
        }
        char ch = unprocessed.charAt(0);
        if (ch == 'a') {
            return skip2(unprocessed.substring(1));   // [RECURSE] calls itself on a smaller problem
        }
        return ch + skip2(unprocessed.substring(1));              // [RECURSE] this call's char + answer from below
    }

    public static void main(String[] args) {
        skip("", "baccad");
        System.out.println(skip2("baccad"));
        System.out.println("[" + skip2("aaa") + "]  <- all characters skipped");
        System.out.println("[" + skip2("") + "]  <- empty input");
        System.out.println(skip2("xyz") + "  <- nothing to skip");
    }
}

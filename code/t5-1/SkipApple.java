// [NOTE] Skip a whole word, not just one character: "bacapplecdah" -> "bacdah".
public class SkipApple {

    // [NOTE] Remove every "apple". startsWith looks at several characters, so we skip 5 at once.
    static String skipApple(String up) {
        if (up.isEmpty()) {   // [BASE] base condition: stop recursing here
            return "";
        }
        if (up.startsWith("apple")) {
            return skipApple(up.substring(5));                    // [RECURSE] drop the whole word
        }
        return up.charAt(0) + skipApple(up.substring(1));         // [RECURSE] keep one character
    }

    // [NOTE] Remove "app" but keep "apple": "bcappdapplefg" -> "bcdapplefg".
    static String skipAppNotApple(String up) {
        if (up.isEmpty()) {   // [BASE] base condition: stop recursing here
            return "";
        }
        if (up.startsWith("app") && !up.startsWith("apple")) {
            return skipAppNotApple(up.substring(3));   // [RECURSE] calls itself on a smaller problem
        }
        return up.charAt(0) + skipAppNotApple(up.substring(1));   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        System.out.println(skipApple("bacapplecdah"));
        System.out.println(skipApple("apple"));
        System.out.println(skipAppNotApple("bcappdapplefg"));
        System.out.println(skipAppNotApple("app"));
        System.out.println(skipAppNotApple("apple"));
    }
}

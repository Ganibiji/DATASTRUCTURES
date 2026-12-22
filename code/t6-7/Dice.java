import java.util.ArrayList;

// [NOTE] Dice throw: print every sequence of throws (1 to 6 each) that adds up to the target.
public class Dice {

    static void dice(String p, int target) {
        if (target == 0) {   // [BASE] the throws add up exactly to the target
            System.out.println(p);
            return;
        }
        for (int i = 1; i <= 6 && i <= target; i++) {   // [TIP] i <= target: never overshoot the target
            dice(p + i, target - i);   // [RECURSE] throw i, now the target is smaller by i
        }
    }

    static ArrayList<String> diceRet(String p, int target) {
        if (target == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        for (int i = 1; i <= 6 && i <= target; i++) {
            list.addAll(diceRet(p + i, target - i));   // [RECURSE] collect from every throw
        }
        return list;
    }

    // [NOTE] Generalised: a die with 'face' faces.
    static void diceFace(String p, int target, int face) {
        if (target == 0) {
            System.out.println(p);
            return;
        }
        for (int i = 1; i <= face && i <= target; i++) {
            diceFace(p + i, target - i, face);
        }
    }

    static ArrayList<String> diceFaceRet(String p, int target, int face) {
        if (target == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list = new ArrayList<>();
        for (int i = 1; i <= face && i <= target; i++) {
            list.addAll(diceFaceRet(p + i, target - i, face));
        }
        return list;
    }

    public static void main(String[] args) {
        dice("", 4);
        System.out.println(diceRet("", 4));
        diceFace("", 4, 3);
        System.out.println(diceFaceRet("", 4, 3));
    }
}

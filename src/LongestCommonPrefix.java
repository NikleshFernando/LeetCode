import java.util.Arrays;
import java.util.Stack;

public class LongestCommonPrefix {

    public static void main(String[] args){

        String[] q1 = {"flower","flow","flight"};

        String answer = solution(q1);

        System.out.println("This is the prefix: "+ answer);

    }

    public static String solution(String[] strs){

        if (strs == null || strs.length == 0) {
            return "";
        }

        String prefix = strs[0];

        for (int i = 0; i < strs.length - 1; i++) {

            char[] ithElement = prefix.toCharArray();
            char[] nextElement = strs[i + 1].toCharArray();

            int prefixCount = 0;
            int rounds = Math.min(ithElement.length, nextElement.length);

            for (int j = 0; j < rounds; j++) {
                if (ithElement[j] == nextElement[j]) {
                    prefixCount++;
                } else {
                    break;
                }
            }

            prefix = prefix.substring(0, prefixCount);

            if (prefix.isEmpty()) {
                break;
            }
        }

        return prefix;
    }
}

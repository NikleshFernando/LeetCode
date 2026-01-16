import java.math.BigInteger;
import java.util.Stack;

public class AddBinary {

    public static void main(String[] args){
        String ans = addBinary("10100000100100110110010000010101111011011001101110111111111101000000101111001110001111100001101","110101001011101110001111100110001010100001101011101010000011011011001011101111001100000011011110011");

        System.out.println("this is the answer :"+ans);
    }
    public static String addBinary(String a, String b){

        char[] num1 = a.toCharArray();
        char[] num2 = b.toCharArray();

        BigInteger realNum1 = BigInteger.ZERO;
        BigInteger realNum2 = BigInteger.ZERO;

        StringBuilder finalAnswer = new StringBuilder();

        for (int i = 0; i < num1.length; i++) {
            realNum1 = realNum1.shiftLeft(1)
                    .add(BigInteger.valueOf(num1[i] - '0'));
        }

        for (int i = 0; i < num2.length; i++) {
            realNum2 = realNum2.shiftLeft(1)
                    .add(BigInteger.valueOf(num2[i] - '0'));
        }

        BigInteger answer = realNum1.add(realNum2);
        return answer.toString(2);


    }
}

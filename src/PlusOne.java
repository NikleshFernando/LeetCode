import java.util.Arrays;
import java.util.Stack;

public class PlusOne {

    public static void main(String[] args){

        int[] q = {1,2,3};

        int[] answer = plusOne(q);

        System.out.println(Arrays.toString(answer));
    }

    public static int[] plusOne(int[] digits){

        Stack<Integer> answerStack = new Stack<>();

        int carry = 0;

        int lastIndex = digits[digits.length - 1];

        if(lastIndex + 1 == 10){
            answerStack.add(0);
            carry = 1;
        }else{
            answerStack.add(digits[digits.length - 1 ]+1);
        }

        for(int i = digits.length -2; i >= 0; i--){
            if(digits[i] + carry == 10){
                answerStack.add(0);
                carry = 1;
            }else{
                answerStack.add(digits[i]+carry);
                carry = 0;
            }
        }
        if(carry == 1){
            answerStack.add(carry);
        }

        int[] finalAnswer = new int[answerStack.size()];

        int size = answerStack.size();

        for(int j = 0; j < size ; j++){
            finalAnswer[j] = answerStack.pop();
        }

        return finalAnswer;

    }
}

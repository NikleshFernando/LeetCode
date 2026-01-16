import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlusOne {

    public static void main(String[] args){

        int[] q = {9};

        int[] answer = plusOne(q);

        System.out.println(Arrays.toString(answer));

    }

    public static int[] plusOne(int[] digits){

        ArrayList<Integer> arrayList = new ArrayList<>();

        for(int i = 0; i < digits.length ; i++){
            if(i == digits.length -1){
                if(digits[i] == 9){
                    arrayList.add(1);
                    arrayList.add(0);
                    break;
                }else{
                    arrayList.add(digits[i] + 1);
                    break;
                }
            }
            arrayList.add(digits[i]);
        }
        int[] answer = new int[arrayList.size()];
        for(int i = 0; i < arrayList.size() ; i++){
            answer[i] = arrayList.get(i);
        }

        return answer;
    }
}

public class DivideTwoIntegers {

    public static void main(String[] args){

        int answer = divide(2147483647,2);


        System.out.println("Answer is "+answer);


    }
    public static int divide(int dividend,int divisor){

        boolean isDividendNegative = false;
        boolean isDivisorNegative = false;

        int answer = 0;
        int temporary = 0;

        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        if (dividend == Integer.MIN_VALUE && divisor == 1) {
            return Integer.MIN_VALUE;
        }


        if(dividend < 0 ){
            isDividendNegative = true;
            dividend /= -1;
        }
        if(divisor < 0){
            isDivisorNegative = true;
            divisor /= -1;
        }

        while(temporary < dividend && temporary + divisor <= dividend) {
            temporary += divisor;
            answer ++;
        }

        if(isDividendNegative){
             answer *= -1;
        }
        if (isDivisorNegative){
            answer *= -1;
        }

        return answer;

    }

}

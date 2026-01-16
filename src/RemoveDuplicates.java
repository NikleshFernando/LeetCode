public class RemoveDuplicates {

    public static void main(String[] args){

        int[] array = {1,1,2,2,2,3,3};
        int k = removeDuplicates(array);

        System.out.print("Number of repeats: "+k);
    }

    public static int removeDuplicates(int[] nums){

        int[] uniqueValues = new int[nums.length];

        int k = 0;

        for(int i = 0; i < nums.length; i++){

            int current = nums[i];
            boolean exist = false;

            for(int j = 0; j < k;j++){

                if(uniqueValues[j] == current) {
                    exist = true;
                    break;
                }
            }

            if(!exist){
                uniqueValues[k] = current;
                k++;
            }
        }

        return k;


    }
}

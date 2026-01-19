import java.util.*;

public class ThreeSum {

    public static void main(String[] args){

        int[] nums = {-1,0,1,2,-1,-4};

        List<List<Integer>> answer = threeSum(nums);


    }
    public static List<List<Integer>> threeSum(int[] nums){

        Set<List<Integer>> uniqueTriplets = new HashSet<>();

        List<Integer> resultArray = new ArrayList<>();
            for(int i = 0; i < nums.length; i++){
                for(int j = 0; j < nums.length;j++){
                    for(int k = 0; k < nums.length;k++){
                        if(i != j && j != k && i != k){
                            if(resultArray.size() == 3){
                                uniqueTriplets.add(new ArrayList<>(resultArray));
                                resultArray = new ArrayList<>();
                                break;
                            }else{
                                if(nums[i] + nums[j] + nums[k] == 0){
                                    resultArray.add(nums[i]);
                                    resultArray.add(nums[j]);
                                    resultArray.add(nums[k]);

                                    Collections.sort(resultArray);
                                }
                            }
                        }

                    }
                }
            }

        return new ArrayList<>(uniqueTriplets);
    }
}

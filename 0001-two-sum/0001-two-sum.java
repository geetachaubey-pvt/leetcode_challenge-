import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {

        // HashMap<Integer, Integer> map = new HashMap<>();

        // for (int i = 0; i < nums.length; i++) {

        //     int complement = target - nums[i];

        //     if (map.containsKey(complement)) {
        //         return new int[] {map.get(complement), i};
        //     }

        //     map.put(nums[i], i);
        // }

        // return new int[] {};

        // 2nd approaches
        //Brute force approach
        // for (int i = 0 ; i<nums.length;i++){
        //     for(int j= i+ 1 ; j <nums.length; j++){
        //         if (nums[i] == target - nums[j]){
        //             return new int[] {i,j};
        //         }
        //     }
        // }
        // return null;


        /*3rd approach
        Map<Integer , Integer >map = new HashMap<>();
        for (int i = 0; i< nums.length ; i ++){
            map.put(nums[i],i);
        }
        for (int i =0; i<nums.length ; i++){
           map.put(nums[i],i);
           //int remain = target - nums[i];
           if(map.containskey(remain) && map.get(remain) != i){
            return new int[] {i , map.get(remain) };
           }
            map.put(nums[i] ,i);   
        }
         return null;
         */

         /* 3rd approach
         Map<Integer , Integer >map = new HashMap<>();
        for (int i = 0; i< nums.length ; i ++){
            map.put(nums[i],i);
        }
        for (int i =0; i<nums.length ; i++){
           int remain = target - nums[i];
           if(map.containsKey(remain) && map.get(remain) != i){
            return new int[] {i , map.get(remain) };
           }
            map.put(nums[i] ,i);   
        }
         return null;
         */

Map<Integer, Integer> map = new HashMap<>();

for (int i = 0; i < nums.length; i++) {
    map.put(nums[i], i);
}

for (int i = 0; i < nums.length; i++) {

    int remain = target - nums[i];

    if (map.containsKey(remain) && map.get(remain) != i) {
        return new int[] {i, map.get(remain)};
    }
}

return null;


    }
}


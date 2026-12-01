class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;

        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        for(int i = 0 ; i < n ; i++){
            if(!set.contains(reverse(nums[i]))){
                return nums[i];
            }
        }

        return -1;
    }

    public int reverse(int x){
        int sum = 0;
        
        while(x > 0){
            int rem = x % 10;
            sum = sum * 10 + rem;
            x = x / 10;
        }

        return sum;
    }
}
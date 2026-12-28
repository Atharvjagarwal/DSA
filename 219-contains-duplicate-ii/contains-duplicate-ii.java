class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        int left = 1;
        int right = nums.length;
        set.add(nums[0]);
        while(left<right && left<= k){
            if(set.contains(nums[left])) return true;
            set.add(nums[left]);
            left++;
        }

        while(left<right){
            set.remove(nums[left - k -1]);
            if(set.contains(nums[left])) return true;
            set.add(nums[left]);
            left++;
        }
        return false;
    }
}
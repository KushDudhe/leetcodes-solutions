class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int n : nums) {
            map.put(n,map.getOrDefault(n,0) + 1);
        }
        int s = 0;
        for(int i=0;i<=100;i++) {
            int count = map.getOrDefault(i,0);
            map.put(i,s);
            s += count;
        }
        int[] ans = new int[nums.length];
        for(int i=0;i<nums.length;i++) {
            ans[i]=map.get(nums[i]);
        }
        return ans;
    }
}
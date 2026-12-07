class Solution {
    public int repeatedNTimes(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int n = 0;
        for(int num : nums) {
            if(set.contains(num)) {
                n = num;
            }
            set.add(num);
        }
        return n;
    }
}
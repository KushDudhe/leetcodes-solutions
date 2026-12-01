class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;
        int digits = 0;
        for(int i:nums) {
            while(i>0) {
            digits++;
            i = i/10;
            }
            if(digits%2==0) {
                count++;
            } else {
                digits = 0;
            }
        }
        return count;
    }
}
class Solution {
    public int heightChecker(int[] heights) {
       int n = heights.length;
         int[] arr = new int[n];
         for(int i=0;i<n;i++) {
            arr[i] = heights[i];
         }
         
         for(int i=0;i<n-1;i++) {
            for(int j=0;j<n-i-1;j++) {
            if(heights[j]>heights[j+1]) {
                int temp = heights[j];
                heights[j] = heights[j+1];
                heights[j+1] = temp;
            }
            }
         }
        int count= 0;
        for(int i=0;i<heights.length;i++) {
            if(arr[i]!=heights[i]) {
                count++;
            }

        
        }
        return count;
    }
}
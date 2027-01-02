class Solution {
    public int secondHighest(String s) {
   HashSet<Integer> set = new HashSet<>();
   for(int i=0;i<s.length();i++) {
    if(Character.isDigit(s.charAt(i))) {
        int digit = s.charAt(i) - '0';
        set.add(digit);
    }
   }
   int max = -1;
   int second = -1;
   for(int n:set) {
    if(n > max) {
        second = max;
        max = n;
    } else if(n>second) {
        second = n;
    }
   }
   return second;
   }
}
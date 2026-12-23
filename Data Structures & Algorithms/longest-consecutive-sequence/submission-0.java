class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>set=new HashSet<>();
        int current=0;
        int maxcount=0;
        for(int n:nums){
            set.add(n);
        }
        for(int n:nums){
            if(!set.contains(n-1)){
                current=n;
                int count=1;
                while(set.contains(current+1)){
                    current++;
                    count++;
                }
                maxcount= Math.max(count,maxcount);
            }
        }
        return maxcount;
    }
}
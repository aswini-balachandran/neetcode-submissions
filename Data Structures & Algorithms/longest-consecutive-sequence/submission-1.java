class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>set=new HashSet<>();
        
        int maxcount=0;
        for(int n:nums){
            set.add(n);
        }
        for(int n:set){
            if(!set.contains(n-1)){
               
                int count=0;
                while(set.contains(n+count)){
                   
                    count++;
                }
                maxcount= Math.max(count,maxcount);
            }
        }
        return maxcount;
    }
}
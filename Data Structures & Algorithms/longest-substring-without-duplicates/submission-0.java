class Solution {
    public int lengthOfLongestSubstring(String s) {
            int i=0;
            int maxcount=0;
            Set<Character>set=new HashSet<>();
            for(int j=0;j<s.length();j++){
             while(!set.add(s.charAt(j))){
                set.remove(s.charAt(i));
                i++;
             }
                set.add(s.charAt(j));
                maxcount= Math.max(maxcount,j-i+1);


            }
            return maxcount;
        }
    }


class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       
//        Map<Integer,Integer>map=new HashMap<>();
//        for(int n:nums){
//         map.put(n,map.getOrDefault(n,0)+1); // {1=1,2=3,3=2}
//                }
//     List<Integer> list= new ArrayList<>(map.keySet());
//     list.sort((a,b)->map.get(b)-map.get(a));
//     int result[]=new int[k];
//     for(int i=0;i<k;i++){
//         result[i]=list.get(i);
//     }
// return result;
//     }
return Arrays.stream(nums).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().sorted(Map.Entry.<Integer,Long>comparingByValue().reversed()).limit(k).mapToInt(Map.Entry::getKey).toArray();
}
}

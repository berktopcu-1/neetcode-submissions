class Solution {
    public int majorityElement(int[] nums) {
        int max = 0;
        int ind= 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        HashSet<Integer> set = new HashSet<>();
        for(int a : nums){
            map.put(a,map.getOrDefault(a,0)+1);
            set.add(a);
        }
        for(int a : set){
            if(map.get(a) > max){
                max = map.get(a);
                ind = a;
            }
        }
return ind;
    }
}
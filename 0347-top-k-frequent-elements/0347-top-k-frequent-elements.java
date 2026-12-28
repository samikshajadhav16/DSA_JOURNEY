class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        ArrayList<Integer> arr = new ArrayList<>(map.keySet());
        arr.sort((a,b)->Integer.compare(map.get(b),map.get(a)));
        int answer[] = new int[k];

        for(int i=0;i<k;i++)
        {
            answer[i]=arr.get(i);
        }
    return answer;
    }
}
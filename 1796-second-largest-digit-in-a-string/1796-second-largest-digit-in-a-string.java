class Solution {
    public int secondHighest(String s) {
        int num = Integer.MIN_VALUE;
        List<Integer> arr = new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            char c = s.charAt(i);
            if(Character.isDigit(c))
            {
                if(!arr.contains(c-'0')) 
                {
                    arr.add(c-'0');
                }
            }
        }
        Collections.sort(arr);
        for(int i=0;i<arr.size();i++)
        {
            System.out.println(arr.get(i));
        }
        if(arr.isEmpty()) return -1;
        if(arr.size()<2)  return -1;
    return arr.get(arr.size()-2);
    }
}
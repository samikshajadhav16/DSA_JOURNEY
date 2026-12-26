class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ls = new ArrayList<>();
        Map<Integer,String> map = new HashMap<>();
        for(int i=0;i<bulbs.size();i++)
        {
            map.put(bulbs.get(i),"OFF");
        }
        for(int i=0;i<bulbs.size();i++)
        {
            Integer n = bulbs.get(i);
            String val = map.get(n);
            if(map.containsKey(bulbs.get(i)) && val.equals("OFF"))
            {
                map.put(n,"ON");
            } else {
                map.put(n,"OFF");
            }
        }
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            Integer key = entry.getKey();
            String value = entry.getValue();
            if(value.equals("ON"))
            {
                ls.add(key);
            }
        }
        Collections.sort(ls);
    return ls;
    }
}
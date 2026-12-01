class Solution {
    public String frequencySort(String s) {
        LinkedHashMap<Character, Integer> mp = new LinkedHashMap<>();
        ArrayList<Character> list = new ArrayList<>();
        ArrayList<Character> res = new ArrayList<>();
        String ans = "";
        for (int i = 0; i < s.length(); i++) {
            mp.merge(s.charAt(i),1,Integer::sum);
        }
        for (char a : mp.keySet()) {
            list.add(a);
        }
        while (list.size() > 0) {
            int max = mp.get(list.get(0));
            int j = 0;
            for (int i = 1; i < list.size(); i++) {
                if(mp.get(list.get(i)) > max)
                {
                    max = mp.get(list.get(i));
                    j = i;
                }
            }
            res.add(list.get(j));
            list.remove(j);
        }
        for(int i = 0;i < res.size();i++)
        {
            int k = mp.get(res.get(i));
            while(k > 0)
            {
                ans += res.get(i);
                k--;
            }
        }
        return ans;
    }
}
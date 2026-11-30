class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> mp = new HashMap<>();
        PriorityQueue<int []> pq = new PriorityQueue<>((a,b) -> b[1] != a[1] ? b[1] - a[1] : b[0] - a[0]);
        int res[] = new int[k];
        for(int num : nums)
        {
            mp.merge(num,1,Integer::sum);
        }
        for(int a : mp.keySet())
        {
            int arr[] = new int[2];
            arr[0] = a;
            arr[1] = mp.get(a);
            pq.offer(arr);
        }
        int idx = 0;
        while(k-- > 0 && !pq.isEmpty())
        {
            res[idx++] = pq.poll()[0];
        }
        Arrays.sort(res);
        return res;
    }
}
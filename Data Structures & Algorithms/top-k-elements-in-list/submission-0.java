class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int n : nums)
            freq.put(n, freq.getOrDefault(n,0)+1);

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a,b) -> a[1] - b[1]);

        for(int key : freq.keySet()){
            pq.offer(new int[]{key, freq.get(key)});
            if(pq.size() > k) pq.poll();
        }

        int[] res = new int[k];
        for(int i=k-1;i>=0;i--)
            res[i] = pq.poll()[0];

        return res;
    }
}
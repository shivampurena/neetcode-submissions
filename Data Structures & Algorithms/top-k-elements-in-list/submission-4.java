class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        int[] res = new int[k];
        Map<Integer, Integer> xMap = new HashMap<>();

        for(int num : nums){
            xMap.put(num, (xMap.getOrDefault(num, 0) + 1));
        }

        PriorityQueue<Integer> xqueue = new PriorityQueue(
            (a, b) -> xMap.get(a) - xMap.get(b)
        );

        for(Integer key : xMap.keySet()){
            xqueue.add(key);
            if(xqueue.size() > k){
                xqueue.poll();
            }
        }

        for(int i = 0; i < k; i++){
            res[i] = xqueue.poll();
        }

        return res;
    }
}

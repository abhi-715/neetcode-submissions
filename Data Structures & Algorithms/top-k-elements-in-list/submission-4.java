class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        if(k == nums.length){
            return nums;
        }
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for(int n : nums){
            freqMap.put(n, freqMap.getOrDefault(n,0)+1);
        }

        Queue<Integer> heap = new PriorityQueue<>((a,b)->freqMap.get(a)-freqMap.get(b));

        for(int n : freqMap.keySet()){
            heap.add(n);
            if(heap.size() > k){
                heap.poll();
            }
        }
        int[] ans = new int[k];
        for(int i = 0; i<k; i++){
            ans[i] = heap.poll();
        }
        return ans;
    }
}

class KthLargest {
    PriorityQueue<Integer> queue = new PriorityQueue<>();
    int K;
    public KthLargest(int k, int[] nums) {
        K = k;
        for(int a :  nums){
            queue.offer(a);
        }
    }
    
    public int add(int val) {
        queue.offer(val);
        while(queue.size() > K){
            queue.poll();
        }

        return queue.peek();
    }
}

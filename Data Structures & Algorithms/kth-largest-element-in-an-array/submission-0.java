class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for(int a : nums){
            queue.offer(a);
            while(queue.size()> k) queue.poll();
        }
        
        return queue.peek();
    }
}

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Collections.reverseOrder());
        for(int a : stones) queue.offer(a);
        while(queue.size() >1){
            int frst = queue.poll();
            int second = queue.poll();
            if(frst != second){
                queue.offer(Math.abs(frst-second));
            }

        }
    return (queue.size() == 1) ? queue.peek() : 0;
    }
}

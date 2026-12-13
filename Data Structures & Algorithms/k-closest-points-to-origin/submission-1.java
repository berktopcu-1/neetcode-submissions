class Solution {

    private int distance(int[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }

    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<int[]> queue = new PriorityQueue<>(
            (a, b) -> Integer.compare(distance(b), distance(a))
        );

        for(int i = 0 ; i < points.length;i++){
            queue.offer(points[i]);
            while(queue.size() > k){
                queue.poll();
            }
        }
        int[][] result = new int[k][2];

        for(int i = 0 ; i < k;i++){
             result[i] = queue.poll(); 
        }
        // Point'leri heap'e ekle

        // Heap size maksimum k olsun

        // Kalan point'leri result array'e aktar

        // Return
        return result;
    }
}
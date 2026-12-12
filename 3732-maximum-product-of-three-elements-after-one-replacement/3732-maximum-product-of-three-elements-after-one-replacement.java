class Solution {
    public long maxProduct(int[] nums) {
        
        PriorityQueue<Long> pq = new PriorityQueue<>((a,b) -> (int)(Math.abs(a)-Math.abs(b)));

        for(int num:nums){
            pq.add((long)Math.abs(num));

            if(pq.size()>3)
                pq.poll();
        }

        pq.poll();

        return pq.poll()*pq.poll()*(long)1e5;
    }
}



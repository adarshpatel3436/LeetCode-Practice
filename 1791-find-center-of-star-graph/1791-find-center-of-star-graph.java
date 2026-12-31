class Solution {
    public int findCenter(int[][] edges) {
        int[] firstNode = edges[0];
        int[] secNode = edges[1];

        if(firstNode[0] == secNode[0] || firstNode[0] == secNode[1]){
            return firstNode[0];
        }

        return firstNode[1];
    }
}
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n];

        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int v = lights[i];
                int L = Math.max(0, i - v);
                int R = Math.min(n-1, i + v);

                diff[L] += 1;

                if(R+1 < n){
                    diff[R+1] -= 1;
                }
            }
        }

        int cumSum = 0;
        int res = 0;

        for(int i = 0; i < n; i++){
            cumSum += diff[i];

            if(cumSum == 0){
                res++;

                cumSum += 1;

                int R = Math.min(n - 1, i + 2);

                if (R + 1 < n) {
                    diff[R + 1] -= 1;
                }
            }
        }
        return res;
    }
}
class Solution {
    public int pivotInteger(int n) {
        if( n == 1){
            return 1;
        }

        int x = n / 2;


        for(int i = x; i <= n; i++){

            int sum1 = 0;
            int sum2 = 0;

            for(int j = 1; j <= x; j++){
                sum1 += j;
            }

            for(int j = x; j <= n; j++){
                sum2 += j;
            }

            if(sum1 == sum2){
                return x;
            }else {
                x++;
            }
        }
        return -1;
    }
}
// O(Arr(max) X n)

// class Solution {
//     public int minEatingSpeed(int[] piles, int h) {
//         int max = piles[0];

//         for (int num : piles) {
//             if (num > max) {
//                 max = num;
//             }
//         }

//         for(int i = 1; i <= max; i++){
//             int eatPerHour = 0;
//             for(int j = 0; j < piles.length; j++){
//                 eatPerHour += (int)Math.ceil((double)piles[j] / i);
//             }
//             if(eatPerHour <= h) return i;
//         }
//         return -1;
        
//     }
// }


// O(log(max) X n)

class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int i = 1;
        int j = 0;

        for(int num : piles){
            j = Math.max(j, num);
        }

        int ans = 0;

        while(i <= j){
            int mid = i + (j - i) / 2;

            long sum = 0;

            for(int p = 0; p < piles.length; p++){
                sum += (piles[p] + (long)mid - 1) / mid;
            }

            if(sum > h) i = mid +  1;
            else{
                j = mid - 1;
                ans = mid;
            }
        }
        return ans;
    }
}
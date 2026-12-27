class Solution {
    public int longestOnes(int[] nums, int k) {

        int count = 0 ;
        int j = 0 ;
        int i = 0 ;
        int Max = 0 ;

        while( j < nums.length ){

            if( nums[j] == 0 ){
                count ++ ;
            }
            while( count > k ){
                if( nums[i] == 0 ){
                    count -- ;
                }
                i ++ ;
            }

                Max = Math.max( Max , j - i + 1 );

            j++ ;
        }
        return Max ;
    }
}
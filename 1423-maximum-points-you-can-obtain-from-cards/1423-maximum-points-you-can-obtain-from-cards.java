class Solution {
    public int maxScore(int[] cardPoints, int k) {

        int leftsum = 0 ;
        int rightsum = 0 ;
        int Max = 0 ;

        for( int i = 0 ; i < k ; i ++ ){
            leftsum = leftsum + cardPoints[i];
        }
        Max = leftsum ;
        int j = cardPoints.length - 1 ;

        for( int i = k - 1 ; i >= 0 ; i -- ){

            leftsum = leftsum - cardPoints[i];
            rightsum = rightsum + cardPoints[j];
            j -- ;
            int c = leftsum + rightsum ;

            Max = Math.max( Max , c );
        }
        return Max ;
    }
}
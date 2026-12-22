class Solution {
    public int findJudge(int n, int[][] trust) {

        int doTrust[] = new int[n+1];
        int trusted[] = new int[n+1];

        for(int row=0; row <trust.length; row++){
                doTrust[trust[row][0]]++;
                trusted[trust[row][1]]++;
        }

        for(int i = 1; i < doTrust.length;i++){
            if(doTrust[i]==0 && trusted[i] == n-1){
                return i;
            }
        }

        return -1;

    }
}
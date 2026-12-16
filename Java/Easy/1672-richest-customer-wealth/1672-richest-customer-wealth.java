class Solution {
    public int maximumWealth(int[][] accounts) {
        int res = 0;

        for(int i=0; i<accounts.length; i++)
        {
            int counter = 0;
            for(int j=0; j<accounts[i].length; j++)
            {
                 counter = counter += accounts[i][j];
            }

            if(counter > res) res = counter;
        }

        return res;
    }
}
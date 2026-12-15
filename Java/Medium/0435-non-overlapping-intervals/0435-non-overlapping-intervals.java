class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        
        int counter = 0;
        Arrays.sort(intervals, (a,b) -> a[1] - b[1]);
        int prev_end = intervals[0][1];

        for(int i=0; i<intervals.length; i++)
        {
            if(prev_end > intervals[i][0])
            {
                counter++;
            }
            else
            {
                prev_end = intervals[i][1];
            }
        }
        return counter - 1;
    }

}
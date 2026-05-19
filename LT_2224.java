class Solution {
    public int convertTime(String current, String correct) {
        String curr_time[]=current.split(":");
        String corr_time[]=correct.split(":");
        int diff=(Integer.parseInt(corr_time[0])*60+Integer.parseInt(corr_time[1]))-(Integer.parseInt(curr_time[0])*60+Integer.parseInt(curr_time[1]));
        int count=0;
        if(diff<0) diff+=24*60;
        int []jump={60,15,5,1};
        for (int step : jump) {
            count += diff / step; // Add the number of steps for the current jump
            diff %= step;         // Reduce the difference by the steps taken
        }
        return count;
    }
}
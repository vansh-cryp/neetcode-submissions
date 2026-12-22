class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min =1;
        int max = 0;
        for(int i : piles){
            max = Math.max(i,max);
        }
        while(min <= max){
            int rate = min + (max-min)/2;
            if(hours(piles,rate)<= h){
                max = rate-1;
            }else{
                min = rate+1;
            }
        }
        return min;
    }
    private int hours(int[] piles,int rate){
        int time = 0;
        for(int i : piles){
            time += Math.ceil((double)i /rate);
        }
        return time;
    }
}

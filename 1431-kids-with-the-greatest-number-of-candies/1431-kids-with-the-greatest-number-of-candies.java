class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int max = 0;
        LinkedList<Boolean> res = new LinkedList<>();
        for(int c:candies){
            max = Math.max(c,max);
        }
        for(int c:candies){
            int sum = c + extraCandies;
            if(sum >= max){
                res.add(true);
            }
            else{
                res.add(false);
            }
        }
        return res;
    }
}
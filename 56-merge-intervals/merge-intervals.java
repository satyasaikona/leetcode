class Solution {
    public int[][] merge(int[][] intervals) {
        int n=intervals.length;
        if(n<=1){
            return intervals;
        }
        Arrays.sort(intervals,Comparator.comparingInt(i -> i[0]));
        List<int[]> res=new ArrayList<>();
        int[] newintr=intervals[0];
        res.add(newintr);
        for(int[] intr:intervals){
            if(intr[0] <= newintr[1]){
                newintr[1]=Math.max(newintr[1],intr[1]);
            }else{
                newintr=intr;
                res.add(newintr);
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}
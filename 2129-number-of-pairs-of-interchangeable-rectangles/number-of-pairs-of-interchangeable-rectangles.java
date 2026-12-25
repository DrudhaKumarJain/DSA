class Solution {
    public long interchangeableRectangles(int[][] rectangles) {
        int n=rectangles.length;
        double[] arr=new double[n];
        for(int i=0;i<n;i++){
            arr[i]=(double)rectangles[i][0]/rectangles[i][1];
        }
        HashMap<Double,Long> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0L)+1);
        }
        long ans=0;
        for(Long value:map.values()){
            if(value>1){
                ans += value * (value - 1) / 2;
            }
        }
        return ans;
    }
}

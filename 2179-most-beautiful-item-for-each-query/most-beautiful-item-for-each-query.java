class Solution {
    public int findbeauty(int[][] items, int query){
        int l=0,h=items.length-1;
        int ans=0;
        while(l<=h){
            int m=l+(h-l)/2;
            if(items[m][0]<=query){
                ans=items[m][1];
                l=m+1;
            }
            else{
                h=m-1;
            }
        }
        return ans;
    }

    public int[] maximumBeauty(int[][] items, int[] queries) {
        Arrays.sort(items, (a, b) -> Integer.compare(a[0], b[0]));
        int maxbeauty=items[0][1];
        int n=items.length;
        int m=queries.length;
        int[] res=new int[m];
        for(int i=1;i<n;i++){
            maxbeauty=Math.max(maxbeauty,items[i][1]);
            items[i][1]=maxbeauty;
        }
        
        for(int i=0;i<m;i++){
            res[i]=findbeauty(items,queries[i]);
        }
        return res;

    }
}

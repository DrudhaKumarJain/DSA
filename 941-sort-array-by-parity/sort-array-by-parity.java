class Solution {
    public int[] sortArrayByParity(int[] nums) {
        List<Integer> list=new ArrayList<>();
        int i=0,j=0;
        int n=nums.length;
        while(i<n){
            if(nums[i]%2==0)list.add(nums[i]);
            i++;
        }
        while(j<n){
            if(nums[j]%2!=0)list.add(nums[j]);
            j++;
        }
        int[] ans=new int[n];
        for(int k=0;k<n;k++){
            ans[k]=list.get(k);
        }
        return ans;
    }
}
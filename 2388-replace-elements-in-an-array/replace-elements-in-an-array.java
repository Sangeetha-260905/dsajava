class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> p=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            p.put(nums[i],i);
        }
        for(int[] op:operations){
            int old=op[0];
            int newV=op[1];
            int idx=p.get(old);
            nums[idx]=newV;
            p.remove(old);
            p.put(newV,idx);
        }
        return nums;
    }
}
class Solution {
    public void reverserange(int[]nums,int left,int right){
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;

        }
        
    }
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        k=k%n;
        reverserange(nums,0,n-1);
        reverserange(nums,0,k-1);
        reverserange(nums,k,n-1);
        
    }
}
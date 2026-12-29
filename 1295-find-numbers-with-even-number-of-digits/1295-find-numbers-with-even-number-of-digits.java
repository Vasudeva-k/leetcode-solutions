class Solution {
    public int findNumbers(int[] nums) {

        int count=0;
       
        for(int i=0;i<nums.length;i++){
             int count1=0;
           int num=nums[i];
          while(num>0){
            int rem=num%10;
            count1++;
            num=num/10;
          }
          if(count1%2==0){
            count++;
          }


        }
        return count;
    }
}
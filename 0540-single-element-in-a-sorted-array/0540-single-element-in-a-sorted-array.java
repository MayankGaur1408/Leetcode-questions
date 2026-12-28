class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n=nums.length;
        int s=0;
        int e=n-1;
        while(s<=e){
            int mid=s+(e-s)/2;
  // agar array me ek hi element hai toh
            if(s==e){
                return nums[s];
            }
            int currentVal=nums[mid];

            int prevVal=-1;
            if(mid-1>=0){
                prevVal=nums[mid-1];
            }
            int nextVal=-1;
            if(mid+1<n){
                nextVal=nums[mid+1];
            }
            if(currentVal!=prevVal && currentVal!=nextVal){
                // curret hi hmaraa ans hoga
                return currentVal;
            }

            if(currentVal!=prevVal && currentVal==nextVal){
                int startingIndexPair=mid;

                if((startingIndexPair & 1)==1){
                    e=mid-1;
                }
                else{
                    s=mid+1;
                }
            }
            if(currentVal==prevVal && currentVal!=nextVal){
                int endingIndexPair=mid;

                if((endingIndexPair & 1)==1){
                    s=mid+1;
                }
                else{
                    e=mid-1;
                }
            }
        }
        return -1;
    }
}
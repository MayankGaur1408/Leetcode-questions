class Solution {
      static int FindPivotIndex(int[] nums){
        int n=nums.length;
        int start=0;
        int end=n-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;

            if(nums[mid]<=nums[n-1]){
                end=mid-1;
            }
            else{
                ans=mid;
                start=mid+1;
            }
        }
        return ans;
      }

    static int BinarySearch(int nums[],int start,int end,int target){
         int n=nums.length;
         while(start<=end){
            int mid=start+(end-start)/2;

            if(nums[mid]==target){
                return mid;
            }
            else if (target>nums[mid]){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
         }
         return -1;
    }

    public int search(int[] nums, int target) {
        int pivotIndex=FindPivotIndex(nums);
        int n=nums.length;
       // already sorted hai array
        if(pivotIndex==-1){
            int ans=BinarySearch(nums,0,n-1,target);
            return ans;
        }
        else{
        int startArray1=0;
        int endArray1=pivotIndex;
        if(target>=nums[startArray1] && target<=nums[endArray1]){
            int ans=BinarySearch(nums,startArray1,endArray1,target);
            return ans;
        }

        int startArray2=pivotIndex+1;
        int endArray2=n-1;

        if(target>=nums[startArray2] && target<=nums[endArray2]){
            int ans=BinarySearch(nums,startArray2,endArray2,target);
            return ans;
        }
        }
        return -1;

    }
}
package com.ctrip.tour.tripservice.binarySearch;

/**
 * @Author Andy Cao
 * @Date 2026/6/22 11:18
 * @Version 1.0
 * @Desc 搜索插入位置
 */
public class L35 {
    public static int searchInsert(int[] nums, int target) {
        int n=nums.length;
        int left=0,right=n-1,mid=0;
        while(left<=right){
            mid=(left+right)/2;
            if(nums[mid]<target){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        System.out.println(searchInsert(new int[]{1, 3, 5, 6}, 5));
    }
}

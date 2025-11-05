package binarySearch;

public class Solution {

	public int search (int []nums,int target) {
		int start =0;
		int end=nums.length-1;
		
		while(start<=end) {
			int mid =start+(end-start)/2;
			
			if(nums[mid]==target) {
				return mid; //found it
			}
			//Case 1 :The left half from start to mid is sorted
			if(nums[start]<=nums[mid]) {
				
				//Check if target is in the this sorted left half
				if(target>=nums[start ] && target<nums[mid]) {
					end=mid-1;//search left
				}else
				{
					start =mid+1;//search right 
				}
			}
			//case 2 the right half (from mid to end)must be sorted
			else {
				//Check if  target is in this sorted right half'
				if (target>nums[mid] &&target <=nums[end]) {
					start =mid+1; //search right
				}else
					end=mid-1;//search left
			}
		}
	
		
	
	return -1; //target not found
}
   public static void main(String[] args) {
	   Solution sol=new Solution();
	   int []nums= {4,5,6,7,0,1,2};
	   int target =0;
	   System.out.println("Index of "+target+"is "+sol.search(nums,target));
	   
	   target =3;
	   System.out.println("Index of"+target+"is"+sol.search(nums, target));
   }
   
}

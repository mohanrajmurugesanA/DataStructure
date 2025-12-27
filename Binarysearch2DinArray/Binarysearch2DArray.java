package Binarysearch2DinArray;

import java.util.Arrays;

public class Binarysearch2DArray {

	  public static void main(String[] args) {
		int [][]arr= {
				{1,2,3,4},
				{5,6,7,8},
				{9,10,11,12},
				{13,14,15,16}
		};
		int target=14;
		System.out.println(Arrays.toString(searchMatrix(arr,target)));
	  }
	  static int[] searchMatrix(int[][] matrix, int target) {
	   
		  int m = matrix.length;
		    int n = matrix[0].length;
		         int start = 0;
		    int end = m * n - 1;
		    
		    while (start <= end) {
		        int mid = start + (end - start) / 2;
		        
		        // Convert 1D index to 2D coordinates
		        int row = mid / n;
		        int col = mid % n;
		        
		        if (matrix[row][col] == target) {
		            return new int []{row,col};
		        } else if (matrix[row][col] < target) {
		            start = mid + 1;
		        } else {
		            end = mid - 1;
		        }
		    }
		    
		    return new int[]{-1,-1};
	  }
	}



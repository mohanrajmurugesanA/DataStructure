

//Input: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5
//Output: true

package Binarysearch2DinArray;
public class LeedCode240 {

	public static void main(String[] args) {
//		int [][]arr= {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30},};
		int [][]arr= {{1,4},{2,5}};
		int target=2;
		System.out.println(searchMatrix(arr,target));
	}
	static boolean searchMatrix(int[][] matrix, int target) {
//        int m = matrix.length;
//		    int n = matrix[0].length;
//		    int start = 0;
//		    int end = m * n-1;
//		    
//		    while (start <= end) {
//		        int mid = start + (end - start) / 2;
//		        
//		        // Convert 1D index to 2D coordinates
//		        int row = mid / n;
//		        int col = mid % n;
//		        
//		        if (matrix[row][col] == target) {
//		            return true;
//		        } else if (matrix[row][col] < target) {
//		            start = mid + 1;
//		        } else {
//		            end = mid - 1;
//		        }
//		    }
//		    
//		    return false;  it not run all the test case...
		
		 int m = matrix.length;
		    int n = matrix[0].length;

		    int row = 0, col = n - 1; // start from top-right

		    while (row < m && col >= 0) {
		        if (matrix[row][col] == target) {
		            return true;
		        } else if (matrix[row][col] > target) {
		            col--; // move left
		        } else {
		            row++; // move down
		        }
		    }
		    return false;
    }
}


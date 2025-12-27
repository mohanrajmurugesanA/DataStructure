package Binarysearch2DinArray;

import java.util.Arrays;

public class Matrix2Darray
{
  public static void main(String[] args) {
	int [][]arr= {
				{10,20,30,40},
				{15,20,25,30},
				{28,29,37,49},
				{33,34,38,50}  };
	int target=15;
	System.out.println(Arrays.toString(search(arr,target)));
  }
  static int []search(int[][]matrix,int target)
  {
	  int row=0;
	  int col=matrix.length-1;
	  while(row<matrix.length && col>=0)
	  {
		  if(matrix[row][col]==target)
		  {
			  return new int[] {row,col};
		  }
		  else if(matrix[row][col]<target) {
			  row++;
		  }
		  else {
			  col--;
		  }
	  }
	  return new int [] {-1,-1};
  }
  
}

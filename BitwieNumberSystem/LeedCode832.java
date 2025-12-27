


//Input: image = [[1,1,0],[1,0,1],[0,0,0]]
//Output: [[1,0,0],[0,1,0],[1,1,1]]
//Explanation: First reverse each row: [[0,1,1],[1,0,1],[0,0,0]].
//Then, invert the image: [[1,0,0],[0,1,0],[1,1,1]]



package BitwieNumberSystem;

import java.util.Arrays;

public class LeedCode832 {

	public static void main(String[] args) {
		
		int [][]arr= {{1,1,0},{1,0,1},{0,0,0}};
		int [][]arr1=(flipAndInvertImage(arr));
		System.out.println(Arrays.toString(arr1));
	}
	static int[][] flipAndInvertImage(int[][] image) {
        
		for(int[] row: image) {
			//reverse
			for(int i=0;i<(image[0].length+1)/2;i++) {
				
				//swap
				int temp=row[i]^1;
				row[i]=row[image[0].length-i-1]^1;
				row[image[0].length-i-1]=temp;
			}
		}
		return image;
    }
}

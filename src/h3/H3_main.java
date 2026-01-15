package h3;

import java.util.Arrays;

public class H3_main {
     public static void main(String []args) {
    	 
     }
     public static int[] merge(int[]left, int[]right) {
    	 int[] result= new int[left.length + right.length];
    	 
    	for(int i=0; i<=left.length; i++) {
    		for(int j= left.length+1; j<= result.length; j++ ) {
    			result[i]= left[i];
    			result[j]= right[j];
    		}
    	}
      return result;
     }
     
     public static int[] mergeSort( int[]a) {
    	 if(a.length<=1) {
    		 return a;
    	 } else {
    		 int mid= a.length/2;
    		 int[] left= Arrays.copyOfRange(a, 0, mid);
    		 int[] right= Arrays.copyOfRange(a, mid, a.length);
    		 left= mergeSort(left);
    		 right= mergeSort(right);
    		 
    		 return merge(left, right);
    	 }
     }
}

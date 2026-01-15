package p1;

public class P1_main {
     
     
     public static void main(String[]args) {
    	 
     }
     //a)
     public static double method(double a, int b) {
    	 if(b==0) {
    		 return 1;
    	 }
    	 return method(a,b);
     }
     
     //b)
     static double down(int b) {
    	 double result= 1;
    	 for(int i=1; i<= b; i++) {
    		 result+=a;
    	 }
    	return result;
     }
     
     
}

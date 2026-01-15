package p2;

public class P2_main {
    public static void main(String[]args) {
    	
    }
    private int x;
   //a
    public static int Log2recursiveMethod(int x){
    	if(x==1) {
    		return 0;
    	} else {
    		return 1+ Log2rekursiveMethod(x/2);
    	}
    	
    }
    
    //b
    public static int log2iterativeMethod( int x) {
    	if(x==1) {
    		return 0;
    	} else {
    		int i=1;
    		while(x/2 !=1) {
    			x/= 2;
    			i++;
    		}
    		return i;
    	}
    }
}

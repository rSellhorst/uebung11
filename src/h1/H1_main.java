package h1;

public class H1_main {
	
	 public static int distance(Node x, Node y) {
    	 if(x==y) {
    	 return 0;
    	 } else {
    		 return distance(x.getNext(),y);
    	 }
     }
     
}

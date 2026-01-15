package h2;

public class H2_main {
    		
    //rekursiv
    public static long fibonacci(int n) {
    	if(n>0 && n<=2) {
    		return 1;
    	} else {
    		return fibonacci(n-1) +  fibonacci(n-2);
    	}
    }
    
    private static int länge;     //zb 1000
	private static long [] array= new long [länge];
	
    public static long fibonacciCached(int n) {
    	if(n>0 && n<=2) {
    		return 1;
    	} else {
    	array[n]= fibonacciCached(n-1) + fibonacciCached(n-2);
    	return array[n];
    	}
    }
    
    //iterativ
    public static int fibonacciFolge(int n) {
    int vorherige=1;
 	int momentane=1;
    	for( int i=1; i<=n; i++) {
    		if(i<=2) {
    			return 1;
    		} else {
    		int next = vorherige + momentane;
                vorherige = momentane;
                momentane = next;
            }
    	}
        return momentane;
	}
    	
    	
    public static void benchmark(int n) {
    	
    	long beginning= System.nanoTime();
    	long f= fibonacci(n);
    	long end= System.nanoTime();
    	System.out.println("Fibonacci mit n: " + n + " = " + f);
        System.out.println("Time (fibonacci): " + (end - beginning));
        
         beginning= System.nanoTime();
    	long fC= fibonacciCached(n);
    	 end= System.nanoTime();
    	System.out.println("FibonacciCached mit n: " + n + " = " + fC);
        System.out.println("Time (fibonacciCached): " + (end - beginning));
        
        beginning= System.nanoTime();
    	long fF= fibonacciFolge(n);
    	 end= System.nanoTime();
    	System.out.println("FibonacciFolge mit n: " + n + " = " + fF);
    	System.out.println("Time (fibonacciFolge): " + (end - beginning));
    }
}

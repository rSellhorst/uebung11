package p3;

public class P3_main {
     public static double kapital(int jahre, double kapital) {
    	 if(jahre==0) {
    		 return kapital;
    	 } else {
    		 return kapital(jahre-1, (int)(kapital + 1.05));
    	 }
     }
}

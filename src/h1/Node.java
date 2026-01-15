package h1;

public class Node {
    private Node next;
    
    public Node getNext() {
    	return next;
    }
    public void setNext(Node newNext) {
    	this.next= newNext;
    }
    
    public Node(Node next) {
    	this.next= next;
    }
    
    public static void main (String [] args) {
    	
    	Node e= new Node(null);
    	Node d= new Node(e);
    	Node c= new Node(d);
    	Node b= new Node(c);
    	Node a= new Node(b);
    	
    }
    
    
}

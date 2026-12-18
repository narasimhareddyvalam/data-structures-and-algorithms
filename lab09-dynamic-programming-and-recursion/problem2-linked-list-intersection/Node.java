/*
 * DO NOT MODIFY THIS CLASS
 */


public class Node {
	int value;
	Node next;
	
	Node(){
		value = -1;
		this.next = null;
	}
	
	Node(int value){
		this.value = value;
		next = null;
	}
	
	Node(int value, Node next){
		this.value = value;
		this.next = next;
	}
}

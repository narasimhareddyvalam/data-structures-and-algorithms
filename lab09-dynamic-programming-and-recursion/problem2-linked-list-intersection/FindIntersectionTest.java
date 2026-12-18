/*
 * DO NOT MODIFY THIS CLASS
 */


public class FindIntersectionTest {
	
	public static void main(String args[]) {
		testIntersection();
		testDuplicateValues();
		testFirstNodeIntersection();
		testNoIntersection();
		testOneEmptyList();
		
		System.out.println("\nAll test cases completed.");
	}
	
	private static void testIntersection() {
		int[] link1 = {1, 2, 3, 4, 5, 6, 7};
		int[] link2 = {8, 9, 3, 4, 5, 6, 7};
		
		Node headA = createFirstList(link1);
		Node[] secondList = createSecondList(link2, headA, 2, 2);
		Node headB = secondList[0];
		
		Node result = FindIntersection.findNode(headA, headB);
		
		if(result == secondList[1])
			System.out.println("Test case 1 passed for input - {1, 2, 3, 4, 5, 6, 7} & {8, 9, 3, 4, 5, 6, 7}");
		else
			System.out.println("Test case 1 failed for input - {1, 2, 3, 4, 5, 6, 7} & {8, 9, 3, 4, 5, 6, 7}");
	}
	
	private static void testDuplicateValues() {
		int[] link1 = {4, 5, 3, 8, 9, 8, 10, 11};
		int[] link2 = {8, 6, 8, 9, 8, 10, 11};
		
		Node headA = createFirstList(link1);
		Node[] secondList = createSecondList(link2, headA, 3, 2);
		Node headB = secondList[0];
		
		Node result = FindIntersection.findNode(headA, headB);
		
		if(result == secondList[1])
			System.out.println("Test case 1 passed for input - {4, 5, 3, 8, 9, 8, 10, 11} & {8, 6, 8, 9, 8, 10, 11}");
		else
			System.out.println("Test case 2 failed for input - {4, 5, 3, 8, 9, 8, 10, 11} & {8, 6, 8, 9, 8, 10, 11}");
	}
	
	private static void testFirstNodeIntersection() {
		int[] link1 = {1, 2, 3, 4, 5};
		int[] link2 = {1, 2, 3, 4, 5};
		
		Node headA = createFirstList(link1);
		Node[] secondList = createSecondList(link2, headA, 0, 0);
		Node headB = secondList[0];
		
		Node result = FindIntersection.findNode(headA, headB);
		
		if(result == headA)
			System.out.println("Test case 3 passed for input - {1, 2, 3, 4, 5} & {1, 2, 3, 4, 5}");
		else
			System.out.println("Test case 3 failed for input - {1, 2, 3, 4, 5} & {1, 2, 3, 4, 5}");
	}
	
	private static void testNoIntersection() {
		int[] link1 = {1, 2, 3, 4, 5};
		int[] link2 = {6, 7, 8, 9, 10};
		
		Node headA = createFirstList(link1);
		Node[] secondList = createSecondList(link2, headA, -1, link2.length);
		Node headB = secondList[0];
		
		Node result = FindIntersection.findNode(headA, headB);
		
		if(result == null)
			System.out.println("Test case 4 passed for input - {1, 2, 3, 4, 5} & {6, 7, 8, 9, 10}");
		else
			System.out.println("Test case 4 failed for input - {1, 2, 3, 4, 5} & {6, 7, 8, 9, 10}");
	}
	
	private static void testOneEmptyList() {
		int[] link1 = {1, 2, 3, 4, 5};
//		int[] link2 = {};
		
		Node headA = createFirstList(link1);
		Node headB = null;
		
		Node result = FindIntersection.findNode(headA, headB);
		
		if(result == null)
			System.out.println("Test case 5 passed for input - {1, 2, 3, 4, 5} & {}");
		else
			System.out.println("Test case 5 failed for input - {1, 2, 3, 4, 5} & {}");
	}
	
	private static Node createFirstList(int[] arr) {
		int len = arr.length;
		
		Node head = null;
		Node ptr = null;
		
		for(int i = 0; i < len; i++) {
			if (head == null) {
				head = new Node(arr[i]);
				ptr = head;
			} else {
				ptr.next = new Node(arr[i]);
				ptr = ptr.next;
			}
		}
		
		return head;
	}
	
	private static Node[] createSecondList(int[] arr, Node firstHead, int idx1, int idx2) {		
		if(idx1 == 0)
			return new Node[] { firstHead, null };

		int ctr = 0;
		while(ctr != idx1 && idx1 != -1) {
			firstHead = firstHead.next;
			ctr++;
		}
		
		Node head = null;
		Node ptr = null;
		ctr = 0;
		
		while(ctr < idx2) {
			if (head == null) {
				head = new Node(arr[ctr]);
				ptr = head;
			} else {
				ptr.next = new Node(arr[ctr]);
				ptr = ptr.next;
			}
			
			ctr++;
		}
		
		if(idx1 != -1)
			ptr.next = firstHead;
		
		return new Node[] { head, firstHead };
	}
}

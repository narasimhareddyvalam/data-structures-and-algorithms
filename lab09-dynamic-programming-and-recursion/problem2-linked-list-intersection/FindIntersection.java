public class FindIntersection {

	/**
	* this method finds where two linked lists meet each other
	* we count how long both lists are and then line them up and walk together
	* @param headA this is the start of the first linked list
	* @param headB this is the start of the second linked list
	* @return gives back the node where they meet, or null if they dont meet
	*
	* pre-condition: headA and headB can be any linked list or even null thats fine
	* post-condition: we get back the node where the two lists come together or null if they dont
	*/
	public static Node findNode(Node headA, Node headB) {

		// if any list is empty then they cant meet
		if (headA == null || headB == null) {
			return null;
		}

		// first we count how long list A is
		int lengthA = 0;
		Node temp = headA;
		while (temp != null) {
			lengthA++;
			temp = temp.next;
		}

		// now we count how long list B is
		int lengthB = 0;
		temp = headB;
		while (temp != null) {
			lengthB++;
			temp = temp.next;
		}

		// set both pointers to the start
		Node pointerA = headA;
		Node pointerB = headB;

		// if list A is longer we move it forward by the difference
		if (lengthA > lengthB) {
			int diff = lengthA - lengthB;
			for (int i = 0; i < diff; i++) {
				pointerA = pointerA.next;
			}
		}

		// if list B is longer we move it forward by the difference
		if (lengthB > lengthA) {
			int diff = lengthB - lengthA;
			for (int i = 0; i < diff; i++) {
				pointerB = pointerB.next;
			}
		}

		// now both pointers are same distance from the end
		// walk together and check if they point to same node
		while (pointerA != null && pointerB != null) {
			if (pointerA == pointerB) {
				// we found where they meet
				return pointerA;
			}
			pointerA = pointerA.next;
			pointerB = pointerB.next;
		}

		// if we get here they never met
		return null;
	}
}

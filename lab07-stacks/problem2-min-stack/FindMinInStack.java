import java.util.Stack;

public class FindMinInStack {

	public static void main(String[] args) {

		System.out.println("This program shows the min value in the stack.");
		System.out.println();

		// creating the stack so we can test it
		MyStackWithMin stack = new MyStackWithMin();

		// showing what it look like when empty
		System.out.println("Initial state:");
		System.out.println("State of the stack is Stack" + stack + "*Top*");
		System.out.println();

		// test case 1: push 5, 6, 3, 7 then pop two times
		stack.push(5);
		stack.push(6);
		stack.push(3);
		stack.push(7);
		stack.pop();
		stack.pop();
		System.out.println("State of the stack is Stack" + stack + "*Top*\t//Test case: push 5, 6, 3, 7 + two pops");
		System.out.println("Min is " + stack.min());
		System.out.println();

		// test case 2: push 1, 2, 1 then pop once and push 4
		stack.push(1);
		stack.push(2);
		stack.push(1);
		stack.pop();
		stack.push(4);
		System.out.println("State of the stack is Stack" + stack + "*Top*\t//Test case: push 1, 2, 1 + one pop + push 4");
		System.out.println("Min is " + stack.min());
		System.out.println();

		// edge case: testing pop and min on empty stack
		MyStackWithMin emptyStack = new MyStackWithMin();
		System.out.println("Edge case: testing empty stack");
		emptyStack.pop();
		emptyStack.min();
		System.out.println();
	}

	/**
	 * so this class is extending the Stack class cuz we also need to find minimum value
	 * im using a extra stack inside to remember what the smallest number is at each point
	 *
	 * pre-condition: the values we pushing should be Integer type
	 * post-condition: push, pop and min all gonna work in O(1) time
	 */
	static class MyStackWithMin extends Stack<Integer>{

		// this extra stack keeps track of the minimum at each level
		Stack<Integer> minStack = new Stack<Integer>();

		/**
		 * so this method pushes a value onto the stack
		 * and also updates the min tracker if the value is small enough
		 * @param value the Integer number we wanna push
		 * @return the value that got pushed
		 *
		 * pre-condition: value gotta be a Integer type
		 * post-condition: value is on top of stack and minStack gets updated if needed
		 */
		public Integer push(Integer value) {
			// if value is null we cant push it so just print message
			if (value == null) {
				System.out.println("Cannot push null value onto the stack");
				return null;
			}
			// if minStack is empty or value is smaller or equal to current min
			// then we gotta push it to minStack too
			if (minStack.isEmpty() || value <= minStack.peek()) {
				minStack.push(value);
			}
			// pushing the value to the actual stack
			return super.push(value);
		}

		/**
		 * this method pops the top value from stack
		 * and also checks if the min tracker needs updating
		 * @return the value that got taken out from top
		 *
		 * pre-condition: stack should not be empty when we doing this
		 * post-condition: top value is removed and minStack updated if that was the min
		 */
		public Integer pop() {
			// if stack is empty we cant pop anything so just print message
			if (this.isEmpty()) {
				System.out.println("Stack is empty, nothing to pop");
				return null;
			}
			// taking out the top number
			int removed = super.pop();
			int currentMin = minStack.peek();
			// if the number we took out is same as current min, pop minStack too
			if (removed == currentMin) {
				minStack.pop();
			}
			return removed;
		}

		/**
		 * this method gives back the smallest number in the stack right now
		 * @return the minimum Integer value thats in the stack
		 *
		 * pre-condition: stack should have atleast one element in it
		 * post-condition: returns the min without changing anything in the stack
		 */
		public int min() {
			// if stack is empty there is no min so just print message
			if (this.isEmpty()) {
				System.out.println("Stack is empty, there is no min value");
				return -1;
			}
			// just peeking at top of minStack cuz thats always the smallest
			return minStack.peek();
		}

	}
	
}

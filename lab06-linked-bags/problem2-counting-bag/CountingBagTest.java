/* Implement CountingBag concrete class in order to run this test */

public class CountingBagTest {
    public static void main(String[] args) {
        
    	CountingBagInterface<String> bag1 = new CountingBag<>();
    	
    	// Test empty()
    	System.out.println("Test empty(): ");
    	System.out.println("Bag is empty? " + bag1.isEmpty()); // assert true
    	
    	System.out.println();
    	
        // Test add() and remove()
    	System.out.println("Test add() and remove(): ");
    	bag1.add("Apple");
    	System.out.println("Bag is empty? " + bag1.isEmpty()); // assert False
    	System.out.println("The next item in Bag is " + bag1.remove()); // assert the value is "Apple".
    	
    	System.out.println();
    	
    	// Test getCurrentSize()
    	System.out.println("Test getCurrentSize(): ");
    	System.out.println("Bag size is " + bag1.getCurrentSize()); // assert return value is 0.
    	bag1.add("Apple");
    	System.out.println("Bag size is " + bag1.getCurrentSize()); // assert return value is 1.
    	
    	System.out.println();
    	
    	// Test remove(Entry)
    	System.out.println("Test remove(Entry): ");
    	bag1.remove("Banana");
    	System.out.println("Bag size is " + bag1.getCurrentSize());// assert return value is 1.
    	bag1.remove("Apple");
    	System.out.println("Bag size is " + bag1.getCurrentSize());// assert return value is 0.
    	
    	System.out.println();
    	
    	// Test contains() and getFrequencyOf(T anEntry)
    	System.out.println("Test contains() and getFrequencyOf(T anEntry): ");
    	
    	System.out.println("Is Bag contains Apple? " + bag1.contains("Apple"));// assert False.
    	System.out.println("Is Bag contains Banana? " + bag1.contains("Banana"));// assert False.
    	
    	System.out.println("The number of Apple in Bag is " + bag1.getFrequencyOf("Apple"));// assert return value is 0.
    	System.out.println("The number of Banana in Bag is " + bag1.getFrequencyOf("Banana"));// assert return value is 0.
    	
    	bag1.add("Apple");
    	bag1.add("Apple");
    	bag1.add("Banana");
    	
    	System.out.println("Is Bag contains Apple? " + bag1.contains("Apple"));// assert True.
    	System.out.println("Is Bag contains Banana? " + bag1.contains("Banana"));// assert True.
    	System.out.println("The number of Apple in Bag is " + bag1.getFrequencyOf("Apple"));// assert return value is 2.
    	System.out.println("The number of Banana in Bag is " + bag1.getFrequencyOf("Banana"));// assert return value is 1.
    	bag1.remove("Apple");
    	bag1.remove("Apple");
    	bag1.remove("Banana");
    	
    	System.out.println();
    	
    	// Test countAndDisplay()
    	System.out.println("Test countAndDisplay(): ");
    	System.out.println("Part1 output: ");
    	bag1.countAndDisplay();
    	
    	System.out.println();
    	
    	System.out.println("Part2 output: ");
    	bag1.add("Blackberry");
    	bag1.add("Blackberry");
    	bag1.add("Blackberry");
    	bag1.add("Blackberry");
    	bag1.add("Dragon Fruit");
    	bag1.add("Dragon Fruit");
    	bag1.add("Dragon Fruit");
    	bag1.add("Lime");
    	bag1.countAndDisplay();
    	
    	for(int i = 0; i < 50; i++) {
    		if(i % 4 == 0) {
    			bag1.add("Pineapple");
    		}else if(i % 4 == 1) {
    			bag1.add("Strawberry");
    		}else if(i % 4 == 2) {
    			bag1.add("Pear");
    		}else {
    			bag1.add("Peach");
    		}
    	}
    	
    	System.out.println();
    	
    	System.out.println("Part3 output: ");
    	bag1.countAndDisplay();
    }
}

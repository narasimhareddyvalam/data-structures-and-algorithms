/**
    A class of bags whose entries are stored in a chain of linked nodes.
    The bag is never full.

    INCOMPLETE DEFINITION; includes definitions for the methods add,
    toArray, isEmpty, and getCurrentSize.
*/

public final class LinkedBag<T> implements BagInterface<T>
{
	private Node firstNode;       // Reference to first node
	private int numberOfEntries;

	public LinkedBag()
	{
		firstNode = null;
		numberOfEntries = 0;
	} // end default constructor

	/** Adds a new entry to this bag.
	    @param newEntry  The object to be added as a new entry.
	    @return  True. */
	public boolean add(T newEntry) // OutOfMemoryError possible
	{
		// Add to beginning of chain:
		Node newNode = new Node(newEntry);
		newNode.next = firstNode;  // Make new node reference rest of chain
        
		// (firstNode is null if chain is empty)
        firstNode = newNode;       // New node is at beginning of chain
		numberOfEntries++;
      
		return true;
	} // end add

	/** Retrieves all entries that are in this bag.
       @return  A newly allocated array of all the entries in this bag. */
	public T[] toArray()
	{
      // The cast is safe because the new array contains null entries.
      @SuppressWarnings("unchecked")
      T[] result = (T[])new Object[numberOfEntries]; // Unchecked cast
      
      int index = 0;
      Node currentNode = firstNode;
      while ((index < numberOfEntries) && (currentNode != null))
      {
         result[index] = currentNode.data;
         index++;
         currentNode = currentNode.next;
      } // end while
      
      return result;
      // Note: The body of this method could consist of one return statement,
      // if you call Arrays.copyOf
	} // end toArray
   
	/** Sees whether this bag is empty.
       @return  True if the bag is empty, or false if not. */
	public boolean isEmpty()
	{
		return numberOfEntries == 0;
	} // end isEmpty
   
	/** Gets the number of entries currently in this bag.
       @return  The integer number of entries currently in the bag. */
	public int getCurrentSize()
	{
		return numberOfEntries;
	} // end getCurrentSize
   

	/**
	 * Removes one random entry from the bag if possible.
	 *
	 * Preconditions:
	 * - The bag may be empty or contain items.
	 *
	 * Postconditions:
	 * - If bag not empty, one random item is removed.
	 * - Bag size decreases by 1.
	 * - If bag empty, nothing removed and null returned.
	 *
	 * @return the removed entry, or null if bag empty
	 */
	public T remove() {
	    T result = null;

	    // if bag empty, nothing to remove
	    if (firstNode == null) {
	        return result;
	    }

	    // pick random index from 0 to size-1
	    int randomIndex = (int)(Math.random() * numberOfEntries);

	    // go to that random node
	    Node currentNode = firstNode;
	    for (int i = 0; i < randomIndex; i++) {
	    	currentNode = currentNode.next;
	    }

	    // save the random value (this is what we remove)
	    result = currentNode.data;

	    // easy trick: copy first node value into random node
	    // now random value only exists at first node
	    currentNode.data = firstNode.data;

	    // remove first node (easy remove)
	    firstNode = firstNode.next;
	    numberOfEntries--;

	    return result;
	}


   	/** Removes one occurrence of a given entry from this bag.
       @param anEntry  The entry to be removed.
       @return  True if the removal was successful, or false otherwise. */
	public boolean remove(T anEntry) {
        boolean result = false;
        
        Node currentNode = getReferenceTo(anEntry);
        if (currentNode != null) {
        	currentNode.data = firstNode.data; // Replace located entry with entry in first node
            firstNode = firstNode.next;  // Remove first node
            numberOfEntries--;
            result = true;
        } // end if
        
        return result;
    } // end remove
        
        
	// Locates a given entry within this bag.
	// Returns a reference to the node containing the entry, if located,
	// or null otherwise.
    private Node getReferenceTo(T anEntry) {
        boolean found = false;
        Node currentNode = firstNode;
        while (!found && (currentNode != null)) {
            if (anEntry.equals(currentNode.data)) {
                found = true;
            } else {
                currentNode = currentNode.next;
            }
        } // end while
        return currentNode;
    } // end getReferenceTo

	/** Removes all entries from this bag. */
    public void clear() {
        while (!isEmpty()) {
            remove();
        }
    } // end clear
	
	/** Counts the number of times a given entry appears in this bag.
		 @param anEntry  The entry to be counted.
		 @return  The number of times anEntry appears in the bag. */
    public int getFrequencyOf(T anEntry) {
        int frequency = 0;
        int loopCounter = 0;
        Node currentNode = firstNode;
        while ((loopCounter < numberOfEntries) && (currentNode != null)) {
            if (anEntry.equals(currentNode.data)) {
                frequency++;
            }
            loopCounter++;
            currentNode = currentNode.next;
        } // end while
        return frequency;
    } // end getFrequencyOf

	
	/** Tests whether this bag contains a given entry.
		 @param anEntry  The entry to locate.
		 @return  True if the bag contains anEntry, or false otherwise. */
    public boolean contains(T anEntry) {
        boolean found = false;
        Node currentNode = firstNode;
        while (!found && (currentNode != null)) {
            if (anEntry.equals(currentNode.data)) 
                found = true;
             else 
                currentNode = currentNode.next;
        } // end while
        return found;
    } // end contains

	private class Node
	{
	  private T    data; // Entry in bag
	  private Node next; // Link to next node

		private Node(T dataPortion)
		{
			this(dataPortion, null);	
		} // end constructor
		
		private Node(T dataPortion, Node nextNode)
		{
			data = dataPortion;
			next = nextNode;	
		} // end constructor
	} // end Node


    
    /** Check to see if two bags are equals.  
     * @param aBag Another object to check this bag against.
     * @return True if the two bags contain the same objects with the same frequencies.
     */
	public boolean equals(LinkedBag<T> aBag) {

	    boolean result = false; // start thinking "not equal"

	    // edge case 1: other bag is null
	    if (aBag == null) {
	        return result;
	    }

	    // edge case 2: both are same object
	    if (this == aBag) {
	        result = true;
	        return result;
	    }

	    // edge case 3: sizes different, cannot be equal
	    if (this.numberOfEntries != aBag.numberOfEntries) {
	        return result;
	    }

	    // now size same, so we check frequencies
	    result = true; // assume equal first

	    // for-loop to go through each node in THIS bag
	    for (Node currentNode = this.firstNode; currentNode != null; currentNode = currentNode.next) {

	        T item = currentNode.data;

	        // check frequency in both bags
	        // (null safe) - getFrequencyOf should also handle null
	        if (this.getFrequencyOf(item) != aBag.getFrequencyOf(item)) {
	            result = false;
	            break; // stop early, no need check more
	        }
	    }

	    return result;
	}  // end equals
    
	/**
	 * Duplicates all the items in the bag.
	 *
	 * Preconditions:
	 * - Bag can be empty or not empty.
	 *
	 * Postconditions:
	 * - Every old item will appear one more time.
	 * - Bag size becomes double of old size.
	 *
	 * @return true if duplication is successful.
	 */
	public boolean duplicateAll() {
	    boolean success = true; // should always return true
	                            // if there is a problem allocating nodes
	                            // an exception will be thrown

	    // take snapshot of old items so we don't loop forever
	    T[] items = this.toArray();

	    // add each item again
	    for (int i = 0; i < items.length; i++) {
	        this.add(items[i]);
	    }

	    return success;
	}  // end duplicateAll
	
	/**
	 * Remove all duplicate items from the bag.
	 *
	 * Preconditions:
	 * - Bag can be empty or contain duplicates.
	 *
	 * Postconditions:
	 * - Only one copy of each item remains.
	 */
	public void removeDuplicates() {

	    // go through each node one by one
	    for (Node currentNode = firstNode; currentNode != null; currentNode = currentNode.next) {

	        Node prev = currentNode;

	        // check all nodes after current
	        for (Node check = currentNode.next; check != null; ) {

	            // if same value found, remove it
	            // (null safe compare)
	            boolean same = false;
	            if (currentNode.data == null) {
	                if (check.data == null) {
	                    same = true;
	                }
	            } else if (currentNode.data.equals(check.data)) {
	                same = true;
	            }

	            if (same) {
	                // skip this duplicate node
	                prev.next = check.next;
	                numberOfEntries--;

	                // move check forward after delete
	                check = prev.next;
	            }
	            else {
	                // move both pointers forward
	                prev = check;
	                check = check.next;
	            }
	        }
	    }

	    
	}
	
} // end LinkedBag




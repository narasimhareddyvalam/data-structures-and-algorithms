public interface MyBagInterface<T>{
	
	/*
	 * This method checks if bag is empty or not.
	 * If no items inside bag, it is empty.
	 *
	 * @return true if bag empty, else false
	 *
	 * pre-condition:
	 * Bag should be created
	 *
	 * post-condition:
	 * Does not change bag
	 */
	
	public abstract boolean isEmpty();
	
	/*
	 * This method checks if bag is full.
	 * Full means bag cannot take more items.
	 *
	 * @return true if bag full, else false
	 *
	 * pre-condition:
	 * Bag should exist
	 *
	 * post-condition:
	 * Does not change bag
	 */
	
	public abstract boolean isFull();
	
	/*
	 * This method gives how many items are inside bag.
	 *
	 * @return number of items in bag
	 *
	 * pre-condition:
	 * Bag should exist
	 *
	 * post-condition:
	 * Does not change bag
	 */
	
	public abstract int getCurrentSize();
	
	/*
	 * This method adds one item into bag.
	 *
	 * @param item object to add
	 * @return true if added, false if not added
	 *
	 * pre-condition:
	 * Item should not be null
	 *
	 * post-condition:
	 * Item is added if space available
	 */
	
	public abstract boolean add(T item);
	
	/*
	 * This method checks if item is present in bag.
	 *
	 * @param item object to search
	 * @return true if found, else false
	 *
	 * pre-condition:
	 * Item should not be null
	 *
	 * post-condition:
	 * Does not change bag
	 */
	
	public abstract boolean contains(T item);
	
	/*
	 * This method removes one item from bag
	 *
	 * @param item object to remove
	 * @return true if removed, else false
	 *
	 * pre-condition:
	 * Item should not be null
	 *
	 * post-condition:
	 * Item removed from bag if found
	 */
	
	public abstract boolean remove(T item);
	
	/*
	 * This method removes all items from bag.
	 *
	 * pre-condition:
	 * Bag should exist
	 *
	 * post-condition:
	 * Bag becomes empty
	 */
	
	public abstract void clear();

}

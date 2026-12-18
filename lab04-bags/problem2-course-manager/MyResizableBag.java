import java.util.Arrays;

	/*
	* This class is my own bag.
	* I use array inside to store items.
	* Bag can grow in size when it becomes full.
	* Max size is 50.
	*/

public class MyResizableBag<T> implements MyBagInterface<T> {

	private static final int DEFAULT_CAPACITY = 5;
	private static final int MAX_CAPACITY = 50;

	private T[] bag;
	private int numberOfEntries;

	/*
	 * This constructor is used to create the bag.
	 * Here I make the array first time.
	 * I start with small size.
	 *
	 * pre-condition:
	 * Object of MyResizableBag is created
	 *
	 * post-condition:
	 * Array is created with size 5
	 * Number of entries is set to 0
	 */
	@SuppressWarnings("unchecked")
	public MyResizableBag() {
		bag = (T[]) new Object[DEFAULT_CAPACITY];
		numberOfEntries = 0;
	}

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
	@Override
	public boolean isEmpty() {
		return numberOfEntries == 0;
	}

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

	@Override
	public boolean isFull() {
		return numberOfEntries >= MAX_CAPACITY;
	}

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
	@Override
	public int getCurrentSize() {
		return numberOfEntries;
	}

	/*
	 * This method is used to add item into bag.
	 *
	 * @param value item that we want to add
	 * @return true if item is added, else false
	 *
	 * pre-condition:
	 * Value should not be null
	 * Bag should not be full
	 *
	 * post-condition:
	 * Item is added if space is there
	 * Number of entries increases by 1
	 */
	@Override
	public boolean add(T value) {

		if (value == null)
			return false;

		if (isFull())
			return false;

		if (numberOfEntries >= bag.length) {
			if (!resize())
				return false;
		}

		bag[numberOfEntries] = value;
		numberOfEntries++;
		return true;
	}

	/*
	 * This method checks if item is already in bag.
	 *
	 * @param value item we want to find
	 * @return true if item is found, else false
	 *
	 * pre-condition:
	 * Value should not be null
	 *
	 * post-condition:
	 * Bag is not changed
	 */

	@Override
	public boolean contains(T value) {

		if (value == null)
			return false;

		for (int i = 0; i < numberOfEntries; i++) {
			if (value.equals(bag[i])) {
				return true;
			}
		}
		return false;
	}

	/*
	 * This method removes item from bag.
	 *
	 * @param value item we want to remove
	 * @return true if item is removed, else false
	 *
	 * pre-condition:
	 * Value should not be null
	 * Bag should not be empty
	 *
	 * post-condition:
	 * Item is removed if found
	 * Number of entries decreases by 1
	 */

	@Override
	public boolean remove(T value) {

		if (value == null || isEmpty())
			return false;

		int index = getIndexOf(value);
		if (index == -1)
			return false;

		bag[index] = bag[numberOfEntries - 1];
		bag[numberOfEntries - 1] = null;
		numberOfEntries--;

		return true;
	}

	/*
	 * This method removes all items from bag.
	 *
	 * pre-condition:
	 * Bag should exist
	 *
	 * post-condition:
	 * Bag becomes empty
	 * Number of entries becomes 0
	 */
	@Override
	public void clear() {

		for (int i = 0; i < numberOfEntries; i++) {
			bag[i] = null;
		}
		numberOfEntries = 0;
	}

	/*
	 * This method is created to find index of item.
	 *
	 * @param value T type object to search
	 * @return An integer value showing index or -1 if not found
	 *
	 * pre-condition:
	 * The input should be a T type object
	 *
	 * post-condition:
	 * Bag is not changed
	 */
	private int getIndexOf(T value) {

		for (int i = 0; i < numberOfEntries; i++) {
			if (value.equals(bag[i]))
				return i;
		}
		return -1;
	}

	/*
	 * This method finds where the item is in array.
	 * This method is created to resize the bag.
	 * It doubles the size of array 
	 * If size goes above max, we stop at max.
	 * @return A Boolean value indicating resize success or not
	 *
	 * pre-condition:
	 * Bag array is full
	 *
	 * post-condition:
	 * Bag size becomes bigger
	 */
	private boolean resize() {

		// if bag is already at max size, we cannot increase
		if (bag.length == MAX_CAPACITY)
			return false;

		// new size is double of old size
		int newSize = bag.length * 2;

		// if new size is more than max, set it to max
		if (newSize > MAX_CAPACITY)
			newSize = MAX_CAPACITY;

		// create new bigger array and copy old values
		bag = Arrays.copyOf(bag, newSize);

		return true;
	}
}

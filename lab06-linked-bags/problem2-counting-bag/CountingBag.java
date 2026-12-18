/**
 * This class is a Bag using linked nodes.
 * Bag can grow bigger and smaller.
 * Bag never full because using linked chain.
 */
public class CountingBag<T> implements CountingBagInterface<T> {

    private Node firstNode;       
    private int numberOfEntries;  

    /**
     * This constructor make a brand new empty bag.
     * At beginning, there is no node.
     * So firstNode is null.
     * Number of items is 0.
     *
     * pre-condition: nothing needed before create bag
     * post-condition: bag is empty and ready to use
     */
    public CountingBag() {
        firstNode = null;
        numberOfEntries = 0;
    }

    /**
     * This method tell how many items inside bag now.
     * We just return the number counter.
     * We do not change anything in bag.
     *
     * @return total number of items inside bag
     *
     * pre-condition: bag already created
     * post-condition: bag stays same, only number returned
     */
    @Override
    public int getCurrentSize() {
        return numberOfEntries;
    }

    /**
     * This method check if bag is empty or not.
     * If numberOfEntries is 0, bag is empty.
     * If more than 0, bag has items.
     *
     * @return true if bag empty, false if bag has items
     *
     * pre-condition: bag already created
     * post-condition: bag not changed
     */
    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    /**
     * This method add new item into bag.
     * We create new node.
     * We connect new node to front of chain.
     * New node become firstNode.
     * Size increase by 1.
     *
     * @param newEntry item we want to put inside bag
     * @return always true because linked bag never full
     *
     * pre-condition: input must be same type T
     * post-condition: new item added at beginning, size +1
     */
    @Override
    public boolean add(T newEntry) {

        Node newNode = new Node(newEntry);
        newNode.next = firstNode;
        firstNode = newNode;
        numberOfEntries++;

        return true;
    }

    /**
     * This method remove one specific item from bag 
     * We first find the node that has the item.
     * Then we put firstNode data into that found node.
     * Then we remove firstNode because removing first is easy.
     * Bag order does not matter
     *
     * @param anEntry item we want remove
     * @return true if removed, false if not found
     *
     * pre-condition: bag may empty or have items
     * post-condition: if found, one item removed and size -1
     */
    @Override
    public boolean remove(T anEntry) {

        boolean result = false;

        Node currentNode = getReferenceTo(anEntry); // find node with anEntry

        if (currentNode != null && firstNode != null) {
            currentNode.data = firstNode.data; // copy first data into found node
            firstNode = firstNode.next;        // remove first node
            numberOfEntries--;
            result = true;
        }

        return result;
    }
    
    /**
     * This method try to find one item inside bag.
     * We start from first node.
     * We go node by node using next.
     * If we find same data, we stop and return that node.
     * If we reach end and not find, we return null.
     *
     * @param anEntry item we want to search
     * @return the node that has this item,
     *         or null if not found
     *
     * pre-condition: bag can be empty or have items
     * post-condition: bag not changed, we only search
     */
    private Node getReferenceTo(T anEntry) {

        Node currentNode = firstNode;

        while (currentNode != null) {

            if ((anEntry == null && currentNode.data == null) ||
                (anEntry != null && anEntry.equals(currentNode.data))) {
                return currentNode;
            }

            currentNode = currentNode.next;
        }

        return null;
    }
 
    /**
     * This method remove one item from bag.
     * We remove first node because easiest.
     * If bag empty, we return null.
     * If not empty, we save first data,
     * move firstNode to next node,
     * and decrease size.
     *
     * @return removed item or null if bag empty
     *
     * pre-condition: bag may empty or not
     * post-condition: if not empty, size -1
     */
    @Override
    public T remove() {

        if (isEmpty()) {
            return null;
        }

        T result = firstNode.data;
        firstNode = firstNode.next;
        numberOfEntries--;

        return result;
    }

    /**
     * This method count how many times one item appears.
     * We start from first node.
     * We go step by step until end.
     * Every time data equals the item, we increase counter.
     * We do not change bag.
     *
     * @param anEntry item we want count
     * @return how many times this item appears
     *
     * pre-condition: bag may empty or not
     * post-condition: bag stays same
     */
    @Override
    public int getFrequencyOf(T anEntry) {

        int frequency = 0;
        Node currentNode = firstNode;

        while (currentNode != null) {

            if ((anEntry == null && currentNode.data == null) ||
                (anEntry != null && anEntry.equals(currentNode.data))) {
                frequency++;
            }

            currentNode = currentNode.next;
        }

        return frequency;
    }

   
    /**
     * This method check if bag has certain item.
     * We go through nodes one by one.
     * If we find matching data, return true.
     * If reach end and not find, return false.
     * We do not change bag.
     *
     * @param anEntry item we want check
     * @return true if found, false if not found
     *
     * pre-condition: bag may empty or not
     * post-condition: bag not changed
     */
    @Override
    public boolean contains(T anEntry) {

        Node currentNode = firstNode;

        while (currentNode != null) {

            if ((anEntry == null && currentNode.data == null) ||
                (anEntry != null && anEntry.equals(currentNode.data))) {
                return true;
            }

            currentNode = currentNode.next;
        }

        return false;
    }

    /**
     * This method print summary of bag.
     * It show each different item and how many times.
     * Important: we must NOT change bag here.
     *
     * We go through each node.
     * Before printing, we check if we already printed this item before.
     * If not printed yet, we call getFrequencyOf to count.
     * Then we print item and number.
     *
     * If bag empty, it just print [ and ].
     *
     * pre-condition: bag may empty or have many items
     * post-condition: bag content not changed at all
     */
    @Override
    public void countAndDisplay() {

        System.out.println("[");

        Node currentNode = firstNode;

        while (currentNode != null) {

            T item = currentNode.data;
            boolean alreadyPrinted = false;

            Node checkNode = firstNode;
            while (checkNode != currentNode) {

                if ((item == null && checkNode.data == null) ||
                    (item != null && item.equals(checkNode.data))) {
                    alreadyPrinted = true;
                    break;
                }

                checkNode = checkNode.next;
            }

            if (!alreadyPrinted) {
                int frequency = getFrequencyOf(item);
                System.out.println("  " + item + " " + frequency);
            }

            currentNode = currentNode.next;
        }

        System.out.println("]");
    }

    /**
     * This is inner Node class.
     * Node hold data and next pointer.
     */
    private class Node {
        private T data;
        private Node next;

        private Node(T dataPortion) {
            data = dataPortion;
            next = null;
        }
    }
}
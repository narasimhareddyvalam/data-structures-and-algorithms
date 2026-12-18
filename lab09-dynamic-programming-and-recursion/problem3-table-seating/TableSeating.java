import java.util.Scanner;

public class TableSeating {

    public static void main(String[] args) {
        
    	Scanner input = new Scanner(System.in);
    	
        System.out.print("Please enter the value of n: ");
        int n = input.nextInt();
        
        System.out.println();
        int count = generate("", n);
        System.out.println();
        
        System.out.println("Total number of arrangements is " + count + ".");
        
        input.close();
    }
    
    /**
	* this method makes all the valid seating arrangements for a round table
	* we build the string one letter at a time using recursion
	* rule is two kids C cant sit next to each other and its a circle so first and last are neighbors too
	* @param current this is the string we r building so far
	* @param n this is how many seats there are at the table
	* @return gives back how many good arrangements we found
	*
	* pre-condition: current starts as empty string and n is the number of seats
	* post-condition: we printed all valid arrangements and gave back the count
	*/
    public static int generate(String current, int n) {

    	// edge case if n is 0 or negative there is nothing to arrange
    	if (n <= 0) {
    		return 0;
    	}

    	// base case - our string is the right length now
    	if (current.length() == n) {

    		// check the circular rule - first and last cant both be C
    		if (n > 1 && current.charAt(0) == 'C' && current.charAt(n - 1) == 'C') {
    			// not valid so dont count it
    			return 0;
    		}

    		// its valid so we print it
    		System.out.println(current);
    		return 1;
    	}

    	// this is where we count how many valid ones we find
    	int count = 0;

    	// try putting A in the next spot - A is always ok
    	count = count + generate(current + "A", n);

    	// try putting C but only if the last one we put wasnt C
    	if (current.length() == 0 || current.charAt(current.length() - 1) != 'C') {
    		count = count + generate(current + "C", n);
    	}

    	// give back how many valid ones we found
    	return count;
    }

}

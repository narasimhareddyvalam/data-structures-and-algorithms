public class TileArrangements {
    
	/**
	* This method counts how many ways we can put black and white tiles in a row
	* the rule is two black tiles cant be next to each other
	* @param n this is how long the row of tiles is
	* @return gives back the number of ways we can arrange the tiles
	*
	* pre-condition: n should be a number, if its negative we just give back 0
	* post-condition: we get back how many good arrangements there are
	*/
	public static long countValidArrangements(int n) {

		// if n is negative its not allowed so we return 0
		if (n < 0) {
			return 0;
		}

		// if n is 0 there is only 1 way which is empty
		if (n == 0) {
			return 1;
		}

		// if n is 1 we can put black or white so 2 ways
		if (n == 1) {
			return 2;
		}

		// make array to store answers for each size
		long[] arr = new long[n + 1];

		// base cases
		arr[0] = 1;
		arr[1] = 2;

		/*
		 * idea: if we put white → remaining is i-1
		 * if we put black → next must be white → remaining is i-2
		 */
		for (int i = 2; i <= n; i++) {
			arr[i] = arr[i - 1] + arr[i - 2];
		}

		// give back the answer
		return arr[n];

    }

    public static void main(String[] args) {
    	
    	// Test cases
        int[] testCases = {0, 1, 2, 3, 4, 5, 10, 20, 30, 40, 50};
        
        // Record start time
        long startTime = System.nanoTime();
        
        for (int n : testCases) {
            System.out.println("The total number of valid tile arrangements for n = " + n + " is: " + countValidArrangements(n));
        }
        
        // Record end time
        long endTime = System.nanoTime();
        
        // Calculate elapsed time in milliseconds
        long duration = (endTime - startTime) / 1_000_000;
        
        // Print the result and time taken
        System.out.println("Time taken: " + duration + " ms");
    
    }

}

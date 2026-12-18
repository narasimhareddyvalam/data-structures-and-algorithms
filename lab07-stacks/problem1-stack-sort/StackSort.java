import java.util.*;

/**
 * StackSort is a program that will use two stacks to sort an array of integer values.
 */

public class StackSort {

    public static void main(String args[]) {

        int data[] = null;
        int result[] = null;

        Scanner input;
        input = new Scanner(System.in);

        System.out.println("This program sorts an array of integer values.");


        // Create an empty array of integers
        data = createArray(0, 1, 1);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        // Create an array with one integer
        data = createArray(1, 0, 9);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        // Create an array with two integers
        data = createArray(2, 0, 9);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        // Create an array with 10 integers
        data = createArray(10, 0, 9999);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        // Create an array with 20 integers
        data = createArray(20, 0, 9);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

        System.out.println("Please enter the number of values to sort");
        int size = getInt("It should be an integer value greater than or equal to 1.");
        // checking if size is less than 1 cuz we cant sort negative or zero amount of numbers
        if (size < 1) {
            System.out.println("Size cant be less than 1, so we will sort 1 value instead");
            size = 1;
        }
        // Create an array of the given size

        data = createArray(size, 0, 99);
        System.out.println("Original array is: " + representationOfArray(data));
        result = doStackSort(data);
        System.out.println("Sorted array is: " + representationOfArray(result));
        System.out.println();

    }


    /**
     * This method is doing sorting of the array using two stacks
     * it take numbers and put them in right order from small to big
     * @param data the array of int numbers that we want to sort
     * @return the array of int numbers but now they are in sorted order
     *
     * pre-condition: data need to be a int array, can be empty also
     * post-condition: return new array with same numbers but sorted from small to big
     */
    private static int[] doStackSort(int data[]) {

    	// edge case: basically if data is null we just returning empty array cuz theres nothing to sort
    	if (data == null) {
    	    int result[] = new int[0];
    	    return result;
    	}

    	int result[] = new int[data.length];

    	// edge case: if the array is empty then nothing to sort so just return empty array
    	if (data.length == 0) {
    	    return result;
    	}

    	// Step 2: so basically im making a stack for the smaller numbers and calling it lowerValues
    	VectorStack<Integer> lowerValues = new VectorStack<Integer>();
    	// Step 3: and this one is for the bigger numbers, its called upperValues
    	VectorStack<Integer> upperValues = new VectorStack<Integer>();

    	// Step 4: now im going thru each number in data array and putting them in the stacks
    	for (int i = 0; i < data.length; i++) {
    	    int value = data[i];

    	    // Step 6: before pushing, i gotta move stuff around between the two stacks
    	    // like if the top of upper is smaller then my value, i move it over to lower
    	    while (!upperValues.isEmpty() && upperValues.peek() < value) {
    	        lowerValues.push(upperValues.pop());
    	    }

    	    // and then if top of lower is bigger then my value, i send it back to upper
    	    while (!lowerValues.isEmpty() && lowerValues.peek() > value) {
    	        upperValues.push(lowerValues.pop());
    	    }

    	    // ok now i can finally push the value into upper stack
    	    upperValues.push(value);

    	    // just printing out both stacks so we can see whats going on
    	    System.out.println("  State of the stacks is " + lowerValues + "\t" + upperValues);
    	}

    	// Step 7: gotta move whatevers left in lower stack back into upper before we pop
    	while (!lowerValues.isEmpty()) {
    	    upperValues.push(lowerValues.pop());
    	}

    	// Step 5: now im just popping everything out of upper stack into the result array
    	// the small ones come out first so it ends up sorted which is pretty cool
    	for (int i = 0; i < result.length; i++) {
    	    result[i] = upperValues.pop();
    	}

        return result;

    }

    /**
     * Load an array with data values
     *
     * @param size The number of data values to generate and place in the array.
     * @param min The minimum value to generate.
     * @param max The maximum value to generate.
     * @return     An array of randomly generated integers. 
     */
    private static int[] createArray(int size, int min, int max) {

        Random generator = new Random();

        // If we get a negative size, just make the size 1
        if (size < 0) {
            size = 1;
        }
        // We need max > min for the random number generator to be happy

        if (max <= min) {
            max = min + 1;
        }

        int[] data = new int[size];

        for (int i = 0; i < size; i++) {
            data[i] = min + generator.nextInt(max - min);
        }

        return data;
    }

    /**
     * Create a string with the data values from an array
     *
     * @param data An array of integer values.
     * @return A string representation of the array.
     */
    private static String representationOfArray(int data[]) {
        String result = new String("< ");
        for (int i = 0; i < data.length; i++) {
            result += data[i] + " ";
        }
        result += ">";

        return result;
    }

    /**
     * Get an integer value
     *
     * @return     An integer. 
     */
    private static int getInt(String rangePrompt) {
        Scanner input;
        int result = 10;        //default value is 10
        try {
            input = new Scanner(System.in);
            System.out.println(rangePrompt);
            result = input.nextInt();

        } catch (NumberFormatException e) {
            System.out.println("Could not convert input to an integer");
            System.out.println(e.getMessage());
            System.out.println("Will use 10 as the default value");
        } catch (Exception e) {
            System.out.println("There was an error with System.in");
            System.out.println(e.getMessage());
            System.out.println("Will use 10 as the default value");
        }
        return result;

    }
}

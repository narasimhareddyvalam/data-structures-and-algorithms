import java.util.*;

/**
 * Hydra is a program that will simulate the work done for a computational task
 * that can be broken down into smaller subtasks.
 */

/**
 * This class is made to fight a hydra.
 * Hydra has heads with different sizes.
 * When we cut one head, it may grow more heads.
 * This program counts how many chops we do.
 */

public class Hydra {

	/*
	 * This is the main method.
	 * Program starts running from here.
	 * This method asks user to enter the starting head size.
	 * It creates head bag and work bag. 
	 * It keeps calling simulationStep method until hydra is dead or bag becomes full.
	 
	 * @param args command line arguments
	 * @return This method does not return any value
	 *
	 * pre-condition:
	 * User should enter an integer value
	 * Head size should be greater than 0
	 *
	 * post-condition:
	 * Prints head bag and work bag after each step
	 * Prints total number of chops Or prints overflow message if bag is full
	 
	 */
	
	// Step 1: I compiled Hydra and ArrayBag and ran the main method.
	public static void main(String args[]) {
		
		
		// Step 2: I created a new ArrayBag<Integer> and stored it in headBag.
		BagInterface<Integer> headBag = new ArrayBag<Integer>();
		
		//Step 4: I created a new ArrayBag<String> and stored it in workBag.
		BagInterface<String> workBag = new ArrayBag<String>();

		int startingSize;

		System.out.println("Please enter the size of the initial head.");
		
		startingSize = getInt("It should be an integer value greater than or equal to 1.");
		
		while (startingSize <= 0) {
		    System.out.println("Please enter a valid number. Heads can not be 0 or below 0.");
		    startingSize = getInt("It should be an integer value greater than or equal to 1.");
		}
		
		//Step 3: I added the starting head size into headBag.
		headBag.add(startingSize);
		
		
		// Step 7: I printed the head bag after calling the simulation step.
		System.out.println("The head bag is " + headBag);

		boolean noOverflow = true;
		
		//Step 8: I wrapped the simulation inside a while loop and The loop runs as long as head bag is not empty.
		
		//Step 10: I modified the while loop to stop if noOverflow becomes false.
		while (!headBag.isEmpty() && noOverflow) {
			// Step 6: calling simulationStep
			// Step 11: I captured return value from simulationStep() and assigned it to noOverflow.
			noOverflow = simulationStep(headBag, workBag);
			System.out.println("The head bag is now " + headBag);
			System.out.println("The work bag is now " + workBag);
		}

		if (noOverflow) {
			System.out.println("The number of chops required is " + workBag.getCurrentSize());
		} else {
			System.out.println("Computation ended early with a bag overflow");
		}

	}


	/*
	 * This method is created to do one step of hydra simulation.
	 * In this method one head is removed from the head bag.
	 * Every time a head is removed, one chop is added to work bag.
	 * If removed head size is greater than 1, then two smaller heads are added back to head bag.
	 * If head size is 1 or less, no new heads are added.
	 *
	 * @param heads bag which stores all hydra head sizes
	 * @param work bag which stores chop strings
	 * @return A Boolean value indicating if overflow happened or not
	 *
	 * pre-condition:
	 * Heads bag should be created and not empty.
	 * Work bag should be created.
	 *
	 * post-condition:
	 * One head is removed from heads bag.
	 * One chop is added to work bag.
	 * Two smaller heads are added if head size is greater than 1.
	 * Returns false if any bag becomes full.
	 */
	
	// Step 5: I completed the simulationStep() method.
	public static boolean simulationStep(BagInterface<Integer> heads, BagInterface<String> work) {

		// remove one head from the bag
		Integer headSize = heads.remove();
		boolean result = true;

		// always add one chop
		// Step 9: I used return value of add() to detect overflow
		result = work.add("chop");

		// if work bag is full, stop
		if (result == false) {
			return result;
		}
		// if headSize is null, do nothing
		if (headSize == null) {
			return result;
		}
		// if headSize is 0 or negative, treat like final head (no regrowth)
		if (headSize <= 0) {
			return result;
		}
		// if head size is greater than 1, add two smaller heads
		if (headSize != null && headSize > 1) {
			
			boolean addFirst = heads.add(headSize - 1);
			boolean addSecond = heads.add(headSize - 1);
			result = addFirst && addSecond;
		}

		return result;
	}

	/*
	 * This method is created to get integer input from user.
	 * It shows a message to user and reads input from keyboard.
	 * It uses Scanner to read the input.
	 * If user enters non integer input (like string or symbols), the method catches the error(Exception) and uses default value.
	 *
	 * @param rangePrompt message shown to user before taking input
	 * @return An integer value entered by user or default value if error happens
	 *
	 * pre-condition:
	 * Scanner should be available.
	 * System.in should work properly.
	 *
	 * post-condition:
	 * An integer value is returned.
	 * If input is not integer, default value is returned.
	 */
	
	@SuppressWarnings("resource")
	private static int getInt(String rangePrompt) {
		Scanner input;
		int result = 10; // default value is 10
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

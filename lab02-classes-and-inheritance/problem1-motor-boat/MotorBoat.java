public class MotorBoat {

	// how much fuel tank can hold
	private double tankCapacity;
	// how much fuel currently inside tank
	private double fuelInTank;
	// maximum speed boat can go
	private double maxSpeed;
	// current speed of boat
	private double currentSpeed;
	// efficiency of motor
	private double efficiency;
	// total distance traveled so far
	private double distanceTraveled;

	/* 
	 Aim: constructor will make new boat
	 Precondition:
	 tankCapacity must be bigger than 0
	 maxSpeed must be 0 or more
	 efficiency must be 0 or more
	 
	 Postcondition:
	 boat object is created
	 fuel is 0
	 speed is 0
	 distance is 0
	 */
	public MotorBoat(double tankCapacity, double maxSpeed, double efficiency) {
		// set tank capacity
		this.tankCapacity = tankCapacity;
		// set max speed
		this.maxSpeed = maxSpeed;
		// set efficiency value
		this.efficiency = efficiency;
		// start with no fuel
		this.fuelInTank = 0.0;
		// start speed zero
		this.currentSpeed = 0.0;
		// start distance zero
		this.distanceTraveled = 0.0;
	}

	/* 
	 Aim: to change boat speed
	 
	 Precondition:
	 newSpeed can be any number
	 
	 Postcondition:
	 speed is changed
	 speed is not less than 0
	 speed is not more than maxSpeed
	 
	 */
	public void changeSpeed(double newSpeed) {
		// stop negative speed
		if (newSpeed < 0.0) {
			newSpeed = 0.0;
		}

		// cap to max speed
		if (newSpeed > maxSpeed) {
			newSpeed = maxSpeed;
		}

		// update current speed
		this.currentSpeed = newSpeed;
	}

	/* 
	 * 
	 Aim: run boat for time
	 Precondition:
	 timeHours must be 0 or more
	 boat object already exist
	 
	 Postcondition:
	 distance is increased
	 fuel is decreased
	 if fuel finish, fuel becomes 0
	 boat may run only small time
	 
	 */
	public void operateForTime(double timeHours) {
		// ignore negative time
		if (timeHours <= 0.0) {
			return;
		}

		// if speed zero, nothing
		if (currentSpeed == 0.0) {
			return;
		}

		// fuel use per hour
		// formula: fuel = efficiency * speed^2 * time
		// here find fuel per hour (no time yet)
		
		double fuelRatePerHour = efficiency * currentSpeed * currentSpeed;

		// if rate is zero
		if (fuelRatePerHour == 0.0) {
			// just add distance
			distanceTraveled = distanceTraveled + (currentSpeed * timeHours);
			return;
		}

		// fuel needed full time
		// formula: fuel = efficiency * speed * speed * time
		double fuelNeeded = fuelRatePerHour * timeHours;

		// if enough fuel
		if (fuelInTank >= fuelNeeded) {
			// subtract used fuel
			fuelInTank = fuelInTank - fuelNeeded;

			// add full distance
			distanceTraveled = distanceTraveled + (currentSpeed * timeHours);
		} 
		else 
		{
			// travel only until fuel ends
			double actualTime = fuelInTank / fuelRatePerHour;

			// add partial distance
			distanceTraveled = distanceTraveled + (currentSpeed * actualTime);

			// fuel becomes zero
			fuelInTank = 0.0;
		}

	}

	/* 
	 Aim: add fuel again to tank
	 
	 Precondition:
	 gallons must be 0 or more
	 
	 Postcondition:
	 fuel is added to tank
	 fuel is not more than tank size
	 
	 */
	public void refuelBoat(double gallons) {
		// ignore negative gallons
		if (gallons <= 0.0) {
			return;
		}

		// add to current fuel
		fuelInTank = fuelInTank + gallons;

		// do not overflow tank
		if (fuelInTank > tankCapacity) {
			fuelInTank = tankCapacity;
		}
	}

	/*
	 Aim: return fuel left
	 
	 No Precondition
	 
	 Postcondition:
	 return how much fuel in tank
	 fuel value not change
	 */
	public double fuelRemaining() {

		// give current fuel
		return fuelInTank;
	}

	/*
	 Aim: return distance so far
	 
	 No Precondition
	 
	 Postcondition:
	 return how much distance traveled
	 distance value not change
	 */
	
	public double distance() {
		// give total distance
		return distanceTraveled;
	}
}

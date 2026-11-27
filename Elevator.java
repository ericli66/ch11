public class Elevator{
	private int floor, floorTravelled, topFloor;
	
	public Elevator(int num){
		floor = 1;
		floorTravelled = 0;
		topFloor = num;
	}
	
	public int getCurrentFloor() {
		return floor;
	}
	
	public int getFloorsTravelled() {
		return floorTravelled;
	}
	
	public boolean goTo(int num) {
		if(num <= topFloor && num >= 1 && num != floor){
			floorTravelled += Math.abs(num - floor);
			floor = num;
			return true;
		}
		return false;
	}
	
	public String toString() {
		return "Floor " + floor + " of " + topFloor;
	}
}

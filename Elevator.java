public class Elevator{
	
	private int CurrentFloor;
	private int FloorsTravelled;
	private int topFloor;
	
	public Elevator(int topFloor){
		this.CurrentFloor = 1;
		this.FloorsTravelled = 0;
		this.topFloor = topFloor;
		}
		
	public Elevator(int CurrentFloor, int FloorsTravelled){
		this.CurrentFloor = CurrentFloor;
		this.FloorsTravelled = FloorsTravelled;
		}
		
		public int getCurrentFloor(){
			return CurrentFloor;
		}
		
		public int getFloorsTravelled(){
			return FloorsTravelled;
		}
		
		public boolean goTo(int floor){
			if (floor>=1&& floor<=topFloor && floor!=getCurrentFloor()){
				FloorsTravelled += Math.abs(getCurrentFloor()-floor);
				CurrentFloor = floor;
				return true;
			}else{
				return false;
			}
		}
		
		public String toString(){
			return ("Floor " + CurrentFloor + " of " + topFloor);
}
}

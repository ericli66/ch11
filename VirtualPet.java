public class VirtualPet {
    private int hunger, happiness;
    private String name;

    public VirtualPet(String str) {
        name = str;
        hunger = 5;
        happiness = 5;
    }

    public VirtualPet(String str, int a, int b) {
        name = str;
        hunger = a;
        happiness = b;
    }
    
    public String getName() {
		return name;
	}
	
	public int getHunger() {
		return hunger;
	}
	
	public int getHappiness() {
		return happiness;
	}
	
	public void feed(){
		if(hunger >= 3) {
			hunger -= 3;
		} else {
			hunger = 0;
		}
	}
	
	public void play(){
		if(hunger <= 9) {
			hunger += 1;
		} 
		
		if (happiness <= 8){
			happiness += 2;
		} else {
			happiness = 10;
		}
	}
	
	public boolean isHappy(){
		return happiness >= 7 && hunger <=4;
	}
	
	public String toString(){
		return name + " (hunger "  + hunger + ", happiness " + happiness + ")";
	}
}

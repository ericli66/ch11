//I infered that the count can't be bigger than the max the 3/3 give it away
//because each clickcounter object needs to keep track of its own count independently

public class ClickCounter {
	private int count, max;
	
	public ClickCounter(int num) {
		count = 0;
		max = num;
	}
	
	public void click() {
		if(count < max) count++;
	}
	
	public int getCount() {
		return count;
	}
	
	public boolean isFull() {
		return count == max;
	}
	
	public void reset() {
		count = 0;
	}
	
	public String toString(){
		return "Count: " + count + "/" + max;
	}
}

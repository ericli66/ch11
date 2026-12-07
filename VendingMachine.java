//there isn't enough money and sold out
//because the product is soldout
//totalsold becuase VendingMachine.getTotalSold()

public class VendingMachine {
	private String product;
	private int stock, price, credits, sold;
	private static int totalSold = 0;
	
	public VendingMachine(String n, int s, int p) {
		product = n;
		stock = s;
		price = p;
		sold = 0;
	}
	
	public static int getTotalSold() {
		return totalSold;
	}
	
	public int getCredit() {
		return credits;
	}
	
	public int purchase() {
		if(credits >= price && !isSoldOut()) {
			sold++;
			totalSold++;
			stock--;
			int s = credits - price;
			credits = 0;
			return s;
		} else {
			return -1;
		}
	}
	
	public int cancel() {
		int s = credits;
		credits = 0;
		return s;
	}
	
	public boolean isSoldOut() {
		return stock == 0;
	}
	
	public boolean insert(int num) {
		if(!isSoldOut()) {
			credits += num;
			return true;
		} else {
			return false;
		}
	}
	
	public String toString() {
		return product + ": " + stock + " left @ " + price + "c, credits " + credits + "c";
	}
}

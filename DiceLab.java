public class DiceLab {
	public static void main(String[] args) {
		int Seven = 0;
		int rolls = 1000;
		double percent = 0;
		Die one = new Die();
		Die two = new Die();
		for(int i = 0; i < rolls; i++){
			if(one.roll() + two.roll() == 7) Seven++;
		}
		percent = (double)Seven / rolls *100;
		System.out.println(percent + "%");
		
		int Yahtzee = 0;
		int roll = 0;
		Die three = new Die(5);
		Die four = new Die(5);
		Die five = new Die(5);
		Die six = new Die(5);
		Die seven = new Die(5);
		while(Yahtzee == 0) {
			three.roll();
			four.roll();
			five.roll();
			six.roll();
			seven.roll();
			if(three.matches(four) && three.matches(five)
			&& three.matches(six) && three.matches(seven)) Yahtzee++;
			roll++;
		}
		System.out.println(roll);
		
		int fifteen = 0;
		int nine = 0;
		Die d20 = new Die(20);
		Die d6 = new Die();
		Die d62 = new Die();
		for(int i = 0; i < 10000; i++) {
			if(d20.roll() >= 15) fifteen++;
			if(d6.roll() + d62.roll() >= 9) nine++;
		}
		System.out.println("d20:" + fifteen);
		System.out.println("d6: " + nine);
		if(fifteen > nine){
			System.out.println("d20 roll of 15 or more is more likely");
		} else if(nine > fifteen) {
			System.out.println("2d6 roll totalling 9 or more is more likely");
		} else {
			System.out.println("They are the same");
		}
	}
}

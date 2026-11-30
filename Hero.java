public class Hero {
    private static int heroCount = 0; 
    private int maxHp, Hp, power;
    private String name;

    public Hero(String name, int maxHp, int power) {
        Hp = maxHp;
        maxHp = maxHp;
        heroCount++;
        name = name;
        power = power;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return Hp;
    }

    public int getPower() {
        return power;
    }

    public static int getHeroCount() {
        return heroCount;
    }

    public boolean isDefeated() {
        return Hp == 0;
    }

    public void takeDamage(int amount) {
        if (Hp >= amount) {
            Hp = Hp - amount;
        } else {
            Hp = 0;
        }
    }

    public void heal(int amount) {
        if (isDefeated()) {
            if (maxHp - amount >= amount) {
                Hp = Hp + amount;
            } else {
                Hp = maxHp;
            }
        }
    }

    public boolean attack(Hero target) { 
		if(target.isDefeated() || isDefeated() || target.equals(getName())) return false;
		
		target.takeDamage(power);
		return true;
	}
	
	public String toString() {
		if(isDefeated()){
			return name + " [DEFEATED]";
		} else {
			return name + " [HP " + Hp + "/" + maxHp + "]";
		}
	}
}

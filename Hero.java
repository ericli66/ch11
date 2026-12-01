public class Hero {
    private static int heroCount = 0; 
    private int maxHp, Hp, power;
    private String name;

    public Hero(String n, int mHp, int p) {
        Hp = mHp;
        maxHp = mHp;
        heroCount++;
        name = n;
        power = p;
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
        if (!isDefeated()) {
            if (Hp + amount >= maxHp) {
                Hp = maxHp;
            } else {
                Hp += amount;
            }
        }
    }

    public boolean attack(Hero target) { 
		if(target.isDefeated() || isDefeated() || target.getName().equals(name)) return false;
		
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

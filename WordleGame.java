public class WordleGame {
	private int guessLeft;
	private String word;
	private boolean solved, over;

	public WordleGame(String secret) {
		word = secret;
		guessLeft = 6;
		solved = false;
	}
	
	public int getGuessesLeft() {
		return guessLeft;
	}
	
	public boolean isSolved() {
		return solved;
	}
	
	public boolean isOver() {
		return solved || guessLeft == 0;
	}
	
	public String guess(String g) {
		if(isOver()){
			return "GAME OVER";
		} else {
			String r = "";
			guessLeft--;
			for(int i = 0; i < g.length(); i++) {
				if(g.substring(i, i + 1).equals(word.substring(i, i + 1))) {
					r += "G";
				} else if(word.indexOf(g.substring(i, i + 1)) != -1) {
					r += "Y";
				} else {
					r += "-";
				}
			}
			if(r.equals("GGGGG")) solved = true;
			return r;
		}
	}
}

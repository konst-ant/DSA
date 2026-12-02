package faang;


public class BowlingScore {

	public int calculateScore(int[] rolls) {
		int score = 0;
		int i = 0;

		for (int frame = 0; frame < 10; frame++) {

			// Strike
			if (rolls[i] == 10) {
				score += 10 + rolls[i + 1] + rolls[i + 2];
				i++;
			}

			// Spare
			else if (rolls[i] + rolls[i + 1] == 10) {
				score += 10 + rolls[i + 2];
				i += 2;
			}

			// Open frame
			else {
				score += rolls[i] + rolls[i + 1];
				i += 2;
			}
		}

		return score;
	}

	public int calculateScore(String input) {
		int[] rolls = new int[21];
		int count = 0;
		int previous = 0;

		for (char c : input.toCharArray()) {
			if (c == ' ') continue;

			if (c == 'X') {
				rolls[count++] = 10;
				previous = 0;
			} else if (c == '/') {
				rolls[count++] = 10 - previous;
				previous = 0;
			} else {
				int pins = (c == '-') ? 0 : c - '0';
				rolls[count++] = pins;
				previous = pins;
			}
		}

		int score = 0;
		int i = 0;

		for (int frame = 0; frame < 10; frame++) {
			if (rolls[i] == 10) {
				score += 10 + rolls[i + 1] + rolls[i + 2];
				i++;
			} else if (rolls[i] + rolls[i + 1] == 10) {
				score += 10 + rolls[i + 2];
				i += 2;
			} else {
				score += rolls[i] + rolls[i + 1];
				i += 2;
			}
		}

		return score;
	}

	public static void main(String[] args) {
		BowlingScore bowling = new BowlingScore();

		// All strikes: perfect game
		int[] perfectGame = {
				10, 10, 10, 10, 10, 10,
				10, 10, 10, 10, 10, 10
		};

		System.out.println(bowling.calculateScore(perfectGame)); // 300
	}
}


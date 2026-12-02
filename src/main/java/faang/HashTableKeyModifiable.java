package faang;

import java.util.HashMap;
import java.util.Map;

/**
 * Don't ever change fields involved in hashcode/equals contract in the Key class used in HashMap
 * Key must be immutable (in scope of hashcode/equals fields).
 *
 * Note: Key class' hashcode() and equals() are both being used to search in HashMap, the latter at bucket collision, when euqals() is required.
 * That means Key reference is stored inside the HashMap, cuz it's equals() method is required.
 *
 * The below snippet is bad and wrong, blame that out.
 */
public class HashTableKeyModifiable {

	private static class Key {
		int key;

		public Key(int key) {
			this.key = key;
		}

		public void setKey(int key) {
			this.key = key;
		}

		@Override
		public int hashCode() {
			return Integer.hashCode(key);
		}

		@Override
		public boolean equals(Object obj) {
			if (!(obj instanceof Key other)) return false;
			return key == other.key;
		}
	}

	public void isHashTableKeyModifiable() {
		Map<Key, Integer> map = new HashMap<>();

		Key key = new Key(0);
		for (int i = 0; i < 10; i++) {
			key.setKey(i);
			map.put(key, i);
		}
		for (int i = 0; i < 10; i++) {
			key.setKey(i);
			map.get(key);
		}
	}
}

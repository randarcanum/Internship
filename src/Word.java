public class Word {
    public String word;
    public int[] letters = new int[26];

    public Word(String word) {
        this.word = word;
        for (int i = 0; i < word.length(); i++) {
            letters[word.charAt(i) - 'a']++;
        }
    }

    @Override
    public String toString() {
        return word;
    }

    public int isAnagram(Word other) {
        for (int i = 0; i < 26; i++) {
            int comp = letters[i] - other.letters[i];
            if (comp != 0) return comp;
        }
        return 0;
    }
}

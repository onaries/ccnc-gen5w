package dev.ccnc.navi;

/** Joins two-beolsik compatibility jamo into precomposed Unicode Hangul. */
final class Hangul {
    private Hangul() {}

    // Unicode Hangul syllable order; a space stands for no final consonant.
    private static final String INITIAL = "ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ";
    private static final String MEDIAL = "ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ";
    private static final String FINAL = " ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ";
    private static final String[] VOWELS = {"ㅗㅏㅘ", "ㅗㅐㅙ", "ㅗㅣㅚ", "ㅜㅓㅝ", "ㅜㅔㅞ", "ㅜㅣㅟ", "ㅡㅣㅢ"};
    private static final String[] FINALS = {"ㄱㅅㄳ", "ㄴㅈㄵ", "ㄴㅎㄶ", "ㄹㄱㄺ", "ㄹㅁㄻ", "ㄹㅂㄼ",
            "ㄹㅅㄽ", "ㄹㅌㄾ", "ㄹㅍㄿ", "ㄹㅎㅀ", "ㅂㅅㅄ"};
    private static final char FIRST = '\uAC00', LAST = '\uD7A3';
    private static final int VOWEL_COUNT = 21, FINAL_COUNT = 28;

    static boolean isJamo(char key) { return INITIAL.indexOf(key) >= 0 || MEDIAL.indexOf(key) >= 0; }

    /** Null if the key starts a new glyph; two glyphs if a final consonant moves to the next syllable. */
    static String join(char active, char key) {
        int vowel = MEDIAL.indexOf(key);
        if (active < FIRST || active > LAST) {
            int onset = INITIAL.indexOf(active);
            if (onset >= 0 && vowel >= 0) return one(syllable(onset, vowel, 0));
            char compound = combine(VOWELS, active, key);
            return compound == 0 ? null : one(compound);
        }

        int code = active - FIRST;
        int last = code % FINAL_COUNT;
        char open = (char) (active - last);
        if (vowel >= 0) {
            if (last == 0) {
                int middle = code / FINAL_COUNT % VOWEL_COUNT;
                char compound = combine(VOWELS, MEDIAL.charAt(middle), key);
                return compound == 0 ? null : one((char) (open + (MEDIAL.indexOf(compound) - middle) * FINAL_COUNT));
            }
            char tail = FINAL.charAt(last);
            String pair = split(FINALS, tail);
            int kept = pair == null ? 0 : FINAL.indexOf(pair.charAt(0));
            int moved = INITIAL.indexOf(pair == null ? tail : pair.charAt(1));
            return new String(new char[]{(char) (open + kept), syllable(moved, vowel, 0)});
        }

        int nextFinal = FINAL.indexOf(key);
        if (nextFinal <= 0) return null;
        if (last == 0) return one((char) (open + nextFinal));
        char compound = combine(FINALS, FINAL.charAt(last), key);
        return compound == 0 ? null : one((char) (open + FINAL.indexOf(compound)));
    }

    /** Removes one jamo from an active glyph; zero means remove the glyph. */
    static char undo(char active) {
        if (active < FIRST || active > LAST) {
            String pair = split(VOWELS, active);
            return pair == null ? 0 : pair.charAt(0);
        }
        int code = active - FIRST;
        int last = code % FINAL_COUNT;
        if (last != 0) {
            String pair = split(FINALS, FINAL.charAt(last));
            return (char) (active - last + (pair == null ? 0 : FINAL.indexOf(pair.charAt(0))));
        }
        int middle = code / FINAL_COUNT % VOWEL_COUNT;
        int onset = code / FINAL_COUNT / VOWEL_COUNT;
        String pair = split(VOWELS, MEDIAL.charAt(middle));
        return pair == null ? INITIAL.charAt(onset) : syllable(onset, MEDIAL.indexOf(pair.charAt(0)), 0);
    }

    private static char syllable(int onset, int vowel, int tail) {
        return (char) (FIRST + (onset * VOWEL_COUNT + vowel) * FINAL_COUNT + tail);
    }

    private static String one(char ch) { return String.valueOf(ch); }

    private static char combine(String[] pairs, char first, char second) {
        for (String p : pairs) if (p.charAt(0) == first && p.charAt(1) == second) return p.charAt(2);
        return 0;
    }

    private static String split(String[] pairs, char compound) {
        for (String p : pairs) if (p.charAt(2) == compound) return p;
        return null;
    }
}

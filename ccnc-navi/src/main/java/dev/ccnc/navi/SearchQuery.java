package dev.ccnc.navi;

import java.util.Locale;

/** The search text; only the last glyph, while typing Hangul, is still composing. */
final class SearchQuery {
    private static final int LIMIT = 80;
    private final StringBuilder text = new StringBuilder();
    private boolean composing;

    String text() { return text.toString(); }

    boolean isEmpty() { return text.length() == 0; }

    void commit() { composing = false; }

    void clear() { text.setLength(0); commit(); }

    void type(String key) {
        int end = text.length();
        if (key.length() == 1 && Hangul.isJamo(key.charAt(0))) {
            String joined = composing ? Hangul.join(text.charAt(end - 1), key.charAt(0)) : null;
            if (joined != null) {
                if (end - 1 + joined.length() <= LIMIT) text.replace(end - 1, end, joined);
            } else if (end < LIMIT) {
                text.append(key);
                composing = true;
            }
            return;
        }
        if (end >= LIMIT) return;
        boolean wordStart = end == 0 || text.charAt(end - 1) == ' ';
        if (wordStart && " ".equals(key)) return;
        String plain = wordStart ? key : key.toLowerCase(Locale.getDefault());
        if (end + plain.length() <= LIMIT) {
            commit();
            text.append(plain);
        }
    }

    void delete() {
        if (isEmpty()) return;
        int last = text.length() - 1;
        char shorter = composing ? Hangul.undo(text.charAt(last)) : 0;
        if (shorter != 0) text.setCharAt(last, shorter);
        else { text.setLength(last); commit(); }
    }
}

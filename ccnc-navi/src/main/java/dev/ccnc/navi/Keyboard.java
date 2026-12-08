package dev.ccnc.navi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

import dev.ccnc.common.Fonts;
import dev.ccnc.common.Lang;
import dev.ccnc.common.Palette;

/**
 * ccNC's on-screen keyboard for the navigation search. The unit's own IME (PinyinIME / DioInputMethodService) and the
 * map's built-in keyboard are both stock-styled, so the search draws its own: English, two-beolsik Hangul, digits,
 * symbols, space, Delete (hold: clear) and Search. Keys are ccNC cards in design pixels.
 */
final class Keyboard extends Board {
    interface Listener {
        void onText(String s);
        void onCommit();
        void onDelete(boolean all);
        void onSearch();
    }

    private static final String[][] LETTERS = {
            {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0"},
            {"Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P"},
            {"A", "S", "D", "F", "G", "H", "J", "K", "L", "'"},
            {"Z", "X", "C", "V", "B", "N", "M", ",", ".", "-"}};
    private static final String[][] SYMBOLS = {
            {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0"},
            {"#", "&", "/", "(", ")", ":", ";", "@", "\"", "+"},
            {"°", "N", "S", "E", "W", "!", "?", "*", "_", "'"},
            {"$", "%", "=", "<", ">", "[", "]", ",", ".", "-"}};
    private static final String[][] KOREAN = {
            LETTERS[0],
            {"ㅂ", "ㅈ", "ㄷ", "ㄱ", "ㅅ", "ㅛ", "ㅕ", "ㅑ", "ㅐ", "ㅔ"},
            {"ㅁ", "ㄴ", "ㅇ", "ㄹ", "ㅎ", "ㅗ", "ㅓ", "ㅏ", "ㅣ", "'"},
            {"⇧", "ㅋ", "ㅌ", "ㅊ", "ㅍ", "ㅠ", "ㅜ", "ㅡ", ",", "."}};
    private static final String[] SHIFTED = {"ㅃ", "ㅉ", "ㄸ", "ㄲ", "ㅆ", "ㅛ", "ㅕ", "ㅑ", "ㅒ", "ㅖ"};

    private final Listener listener;
    private boolean symbols, korean, shift;

    Keyboard(Context c, Listener l) {
        super(c);
        listener = l;
    }

    @Override protected void paint(Canvas c) {
        float w = W(), h = H(), gap = 10f;
        int rows = 5;
        float kh = (h - gap * (rows - 1)) / rows, kw = (w - gap * 9) / 10f;
        boolean hangul = korean && !symbols;
        String[][] keys = symbols ? SYMBOLS : korean ? KOREAN : LETTERS;
        int active = Palette.alpha(Palette.ACCENT, 0x66);
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 10; col++) {
                final String s = hangul && shift && row == 1 ? SHIFTED[col] : keys[row][col];
                float l = col * (kw + gap), t = row * (kh + gap);
                if (hangul && row == 3 && col == 0) {
                    key(c, l, t, kw, kh, s, 34, shift ? active : Palette.CARD_HIGHLIGHT,
                            new Runnable() { @Override public void run() { shift = !shift; invalidate(); } }, null);
                } else {
                    key(c, l, t, kw, kh, s, 34, Palette.CARD,
                            new Runnable() { @Override public void run() { type(s); } }, null);
                }
            }
        }
        // Split the old space slot; the symbols, delete and search keys keep their positions.
        float t = 4 * (kh + gap);
        float symW = kw * 1.5f + gap * 0.5f, delW = kw * 1.5f + gap * 0.5f, goW = kw * 2.5f + gap * 1.5f;
        float langW = kw * 1.5f + gap * 0.5f, spaceW = w - symW - langW - delW - goW - gap * 4;
        float x = 0;
        key(c, x, t, symW, kh, symbols ? (korean ? "한글" : "ABC") : "#+=", 28, Palette.CARD_HIGHLIGHT,
                new Runnable() { @Override public void run() { symbols = !symbols; changeLayer(); } }, null);
        x += symW + gap;
        key(c, x, t, langW, kh, "한/영", 28, hangul ? active : Palette.CARD_HIGHLIGHT,
                new Runnable() { @Override public void run() { korean = !korean; symbols = false; changeLayer(); } }, null);
        x += langW + gap;
        key(c, x, t, spaceW, kh, Lang.t("Space"), 28, Palette.CARD, new Runnable() { @Override public void run() { type(" "); } }, null);
        x += spaceW + gap;
        key(c, x, t, delW, kh, Lang.t("Delete"), 28, Palette.CARD_HIGHLIGHT,
                new Runnable() { @Override public void run() { listener.onDelete(false); } },
                new Runnable() { @Override public void run() { listener.onDelete(true); } });
        x += delW + gap;
        int i = box(x, t, goW, kh, new Runnable() { @Override public void run() { listener.onSearch(); } }, null);
        card(c, x, t, goW, kh, 16, isDown(i), Palette.alpha(Palette.ACCENT, 0xCC));
        txtMid(c, Lang.t("Search"), x + goW / 2f, t + kh / 2f, 30, Palette.TEXT, Fonts.SEMIBOLD, Paint.Align.CENTER, goW - 16);
    }

    private void type(String s) {
        listener.onText(s);
        if (shift) { shift = false; invalidate(); }
    }

    private void changeLayer() {
        shift = false;
        listener.onCommit();
        invalidate();
    }

    private void key(Canvas c, float l, float t, float w, float h, String label, float size, int color, Runnable tap, Runnable hold) {
        int i = box(l, t, w, h, tap, hold);
        card(c, l, t, w, h, 16, isDown(i), color);
        txtMid(c, label, l + w / 2f, t + h / 2f, size, Palette.TEXT, Fonts.SEMIBOLD, Paint.Align.CENTER, w - 8);
    }
}

package dev.ccnc.navi;

import java.util.Arrays;

public final class SearchQueryTest {
    private static int checks;

    public static void main(String[] args) {
        typed("서울역", "ㅅㅓㅇㅜㄹㅇㅕㄱ");
        typed("강남", "ㄱㅏㅇㄴㅏㅁ");
        typed("광화문", "ㄱㅗㅏㅇㅎㅗㅏㅁㅜㄴ");
        typed("괜찮아요", "ㄱㅗㅐㄴㅊㅏㄴㅎㅇㅏㅇㅛ");
        typed("닭", "ㄷㅏㄹㄱ");
        typed("달가", "ㄷㅏㄹㄱㅏ");
        typed("같이", "ㄱㅏㅌㅇㅣ");
        typed("까치", "ㄲㅏㅊㅣ");
        typed("빵", "ㅃㅏㅇ");
        typed("예쁜", "ㅇㅖㅃㅡㄴ");
        typed("있어", "ㅇㅣㅆㅇㅓ");
        typed("ㅘ", "ㅗㅏ");
        typed("ㅅㅅ", "ㅅㅅ");
        typed("서울 Station 2", " ㅅㅓㅇㅜㄹ  STATION 2");
        typed("37.55, 126.97", "37.55, 126.97");

        SearchQuery q = keys("ㄷㅏㄹㄱ");
        for (String expected : new String[]{"달", "다", "ㄷ", "", ""}) {
            q.delete();
            expect("stepwise delete of a composing final cluster", expected, q);
        }
        q = keys("ㄱㅗㅏ");
        q.delete();
        expect("stepwise delete of a composing compound vowel", "고", q);
        q = keys("ㅅㅓㅇㅜㄹ");
        q.commit();
        q.delete();
        expect("delete committed syllable as one glyph", "서", q);
        q = keys("ㄱㅏㄴ");
        q.commit();
        q.type("ㅏ");
        expect("switching layers ends the active syllable", "간ㅏ", q);
        q.clear();
        q.type("ㅓ");
        expect("clearing drops the active syllable", "ㅓ", q);

        char[] digits = new char[79];
        Arrays.fill(digits, '1');
        String prefix = new String(digits);
        q = keys(prefix + "ㄱㅏㄴㅏ");
        expect("at the 80-character limit still compose, but do not split into an 81st glyph", prefix + "간", q);
        System.out.println("SearchQuery: " + checks + " checks passed");
    }

    private static SearchQuery keys(String sequence) {
        SearchQuery query = new SearchQuery();
        for (int i = 0; i < sequence.length(); i++) query.type(sequence.substring(i, i + 1));
        return query;
    }

    private static void typed(String expected, String keys) {
        expect("type " + keys, expected, keys(keys));
    }

    private static void expect(String reason, String expected, SearchQuery query) {
        if (!expected.equals(query.text())) {
            throw new AssertionError(reason + ": expected [" + expected + "], got [" + query.text() + "]");
        }
        checks++;
    }
}

package dev.ccnc.common;

import java.util.Locale;

public final class WeatherLabelsTest {
    private static void eq(String expected, String actual) {
        if (!expected.equals(actual)) throw new AssertionError(expected + " != " + actual);
    }

    public static void main(String[] args) {
        Locale original = Locale.getDefault();
        try {
            Locale.setDefault(Locale.KOREA);
            eq("날씨", Lang.t("Weather"));
            eq("예보", Lang.t("Forecast"));
            eq("구름 조금", WeatherLabels.condition(2));
            eq("흐림", WeatherLabels.condition(4, null));
            eq("약한 비", WeatherLabels.condition(4, "약한 비"));
            eq("눈", WeatherLabels.condition(4, "Snow"));
            eq("안개", WeatherLabels.condition(40));
            eq("Unknown", WeatherLabels.condition(41, "Unknown"));
            eq("12월 8일 (화)", WeatherLabels.dayLabel("202612080900", true));
            eq("화", WeatherLabels.dayLabel("20261208", false));
            for (int code = 1; code <= 40; code++) {
                String text = WeatherLabels.condition(code);
                if (!text.matches(".*[가-힣].*")) throw new AssertionError("Untranslated weather code " + code + ": " + text);
            }

            Locale.setDefault(Locale.US);
            eq("Forecast", Lang.t("Forecast"));
            eq("Few Clouds", WeatherLabels.condition(2));
            eq("Mostly Cloudy", WeatherLabels.condition(4, "Mostly Cloudy"));
            eq("", WeatherLabels.condition(4, null));
            eq("Tue, Dec 8", WeatherLabels.dayLabel("202612080900", true));
            eq("Tue", WeatherLabels.dayLabel("20261208", false));
            eq("", WeatherLabels.dayLabel("n/a", true));
            eq("", WeatherLabels.condition(0));
            eq("", WeatherLabels.condition(41));
        } finally {
            Locale.setDefault(original);
        }
        System.out.println("Weather labels: Korean, English, codes 1–40, stock text and date checks passed");
    }
}

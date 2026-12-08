package dev.ccnc.common;

import java.util.Calendar;

/** Display-only weather labels. Keep the source condition, code and timestamp intact. */
public final class WeatherLabels {
    private WeatherLabels() {}

    private static final String[] TEXT = {"", "Clear", "Few Clouds", "Broken Clouds", "Overcast", "Cloudy, Clearing Later",
            "Clear, Cloudy Later", "Showers", "Showers", "Showers", "Rain", "Rain", "Rain", "Rain", "Rain",
            "Rain, Clear Later", "Rain, Clear Later", "Rain, Clear Later", "Snow", "Snow", "Snow", "Snow", "Snow",
            "Snow, Clear Later", "Snow, Clear Later", "Snow, Clear Later", "Sleet", "Sleet", "Sleet", "Sleet", "Sleet",
            "Sleet", "Sleet", "Sleet", "Sleet", "Sleet", "Sleet, Clear Later", "Sleet, Clear Later", "Sleet, Clear Later",
            "Thunderstorms", "Misty"};
    private static final String[] DAYS = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    private static final String[] DAYS_KO = {"일", "월", "화", "수", "목", "금", "토"};
    private static final String[] MONTHS = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    public static String condition(int code) {
        return code > 0 && code < TEXT.length ? Lang.t(TEXT[code]) : "";
    }

    /** Prefer the stock launcher's Korean wording, then use ccNC's label or condition code. */
    public static String condition(int code, String stock) {
        if (stock == null) stock = "";
        if (!Lang.korean()) return stock;
        for (int i = 0; i < stock.length(); i++) {
            char ch = stock.charAt(i);
            if (ch >= '\uac00' && ch <= '\ud7a3') return stock;
        }
        String translated = Lang.t(stock);
        if (!translated.equals(stock)) return translated;
        String fallback = condition(code);
        return fallback.isEmpty() ? stock : fallback;
    }

    public static String dayLabel(String time, boolean withDate) {
        if (time == null || time.length() < 8 || !time.substring(0, 8).matches("\\d{8}")) return "";
        Calendar c = Calendar.getInstance();
        c.clear();
        c.set(Integer.parseInt(time.substring(0, 4)), Integer.parseInt(time.substring(4, 6)) - 1,
                Integer.parseInt(time.substring(6, 8)));
        int day = c.get(Calendar.DAY_OF_WEEK) - 1, month = c.get(Calendar.MONTH), date = c.get(Calendar.DAY_OF_MONTH);
        if (Lang.korean()) return withDate ? (month + 1) + "월 " + date + "일 (" + DAYS_KO[day] + ")" : DAYS_KO[day];
        return withDate ? DAYS[day] + ", " + MONTHS[month] + " " + date : DAYS[day];
    }
}

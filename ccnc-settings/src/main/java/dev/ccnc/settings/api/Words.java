package dev.ccnc.settings.api;

import android.content.Context;

import dev.ccnc.common.Fonts;
import dev.ccnc.common.Lang;
import dev.ccnc.settings.R;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/** ccNC's own menu wording (en_US titles from ccNC's menuTree.db, assets/tree.tsv) by node id. */
public final class Words {
    private Words() {}
    private static Map<Integer, String> map;
    private static Map<String, String> korean;

    public static synchronized String display(Context c, String title) {
        if (title == null) return null;
        String key = title.trim().toLowerCase(Locale.ROOT);
        if (Fonts.kia() && ("bluelink".equals(key) || "blue link".equals(key) || "uvo".equals(key))) return "Kia Connect";
        if (!"ko".equals(c.getResources().getConfiguration().locale.getLanguage())) return title;
        String upstream = Lang.koreanLabel(title.trim());
        if (upstream != null) return upstream;
        if (korean == null) {
            korean = new HashMap<String, String>();
            for (String pair : c.getResources().getStringArray(R.array.korean_labels)) {
                int separator = pair.indexOf('|');
                if (separator > 0) korean.put(pair.substring(0, separator).toLowerCase(Locale.ROOT), pair.substring(separator + 1));
            }
        }
        String translated = korean.get(key);
        return translated != null ? translated : title;
    }

    public static synchronized String get(Context c, int id, String fallback) {
        if (map == null) {
            map = new HashMap<Integer, String>();
            try {
                BufferedReader r = new BufferedReader(new InputStreamReader(c.getAssets().open("tree.tsv"), "UTF-8"));
                String l;
                while ((l = r.readLine()) != null) {
                    String[] p = l.split("\t", -1);
                    if (p.length >= 3) try { map.put(Integer.parseInt(p[0]), p[2]); } catch (NumberFormatException ignored) { }
                }
                r.close();
            } catch (Throwable ignored) { }
        }
        String s = map.get(id);
        return s != null ? s : fallback;
    }
}

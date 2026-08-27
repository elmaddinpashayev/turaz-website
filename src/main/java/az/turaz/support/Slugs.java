package az.turaz.support;

import java.text.Normalizer;
import java.util.Locale;

public final class Slugs {

    private Slugs() { }

    /** "Nar yigimi basladi" -> "nar-yigimi-basladi" */
    public static String of(String input) {
        if (input == null || input.isBlank()) {
            return "";
        }
        String s = input.toLowerCase(Locale.ROOT)
                .replace("ə", "e").replace("ı", "i").replace("ö", "o")
                .replace("ü", "u").replace("ğ", "g").replace("ş", "s")
                .replace("ç", "c").replace("й", "y").replace("ъ", "").replace("ь", "");
        s = Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        s = s.replaceAll("[^a-z0-9а-я\\s-]", "").trim().replaceAll("[\\s-]+", "-");
        return s.length() > 120 ? s.substring(0, 120) : s;
    }
}

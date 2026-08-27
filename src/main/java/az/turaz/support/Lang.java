package az.turaz.support;

import org.springframework.context.i18n.LocaleContextHolder;

/** Dil ile bagli kicik yardimci sinif. Desteklenen diller: az, en, ru. */
public final class Lang {

    public static final String AZ = "az";
    public static final String EN = "en";
    public static final String RU = "ru";

    private Lang() { }

    /** Cari sorgunun dili (default: az). */
    public static String current() {
        String code = LocaleContextHolder.getLocale().getLanguage();
        return switch (code) {
            case EN -> EN;
            case RU -> RU;
            default -> AZ;
        };
    }

    /**
     * Verilen dile uygun deyeri qaytarir. Terrcume bos olarsa AZ versiyasina qayidir.
     */
    public static String pick(String lang, String az, String en, String ru) {
        String value = switch (lang == null ? AZ : lang) {
            case EN -> en;
            case RU -> ru;
            default -> az;
        };
        return (value == null || value.isBlank()) ? az : value;
    }

    public static String pick(String az, String en, String ru) {
        return pick(current(), az, en, ru);
    }
}

package com.finance.security;

/** Minimal HTML text/attribute escaping for values rendered by JSP pages. */
public final class HtmlUtil {
    private HtmlUtil() { }

    public static String escape(Object value) {
        if (value == null) return "";
        String text = String.valueOf(value);
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
}

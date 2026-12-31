package snw.mods.transfer.everyone.util;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public final class Messages {
    private static final String BUNDLE_NAME = "snw.mods.transfer.everyone.messages";
    private static final ResourceBundle.Control CONTROL =
            ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_PROPERTIES);

    private Messages() {
    }

    public static String format(Locale locale, String key, Object... arguments) {
        Locale effectiveLocale = locale != null ? locale : Locale.getDefault();
        ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_NAME, effectiveLocale, CONTROL);
        return new MessageFormat(bundle.getString(key), effectiveLocale).format(arguments);
    }
}

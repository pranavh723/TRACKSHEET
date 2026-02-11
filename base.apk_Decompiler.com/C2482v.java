package n;

import android.os.LocaleList;
import android.widget.TextView;

/* renamed from: n.v  reason: case insensitive filesystem */
public abstract class C2482v {
    public static LocaleList a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    public static void b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}

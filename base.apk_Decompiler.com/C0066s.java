package B2;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: B2.s  reason: case insensitive filesystem */
public final class C0066s extends K0 {

    /* renamed from: u  reason: collision with root package name */
    public long f1309u;

    /* renamed from: v  reason: collision with root package name */
    public String f1310v;

    public final boolean s() {
        Calendar instance = Calendar.getInstance();
        this.f1309u = TimeUnit.MINUTES.convert((long) (instance.get(16) + instance.get(15)), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb.append(lowerCase);
        sb.append("-");
        sb.append(lowerCase2);
        this.f1310v = sb.toString();
        return false;
    }

    public final long v() {
        t();
        return this.f1309u;
    }

    public final String w() {
        t();
        return this.f1310v;
    }
}

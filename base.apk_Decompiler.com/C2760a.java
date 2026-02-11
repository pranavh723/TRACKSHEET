package v5;

import java.nio.charset.Charset;
import n5.h;

/* renamed from: v5.a  reason: case insensitive filesystem */
public abstract class C2760a {

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f22122a;

    /* renamed from: b  reason: collision with root package name */
    public static volatile Charset f22123b;

    /* renamed from: c  reason: collision with root package name */
    public static volatile Charset f22124c;

    static {
        Charset forName = Charset.forName("UTF-8");
        h.d("forName(...)", forName);
        f22122a = forName;
        h.d("forName(...)", Charset.forName("UTF-16"));
        h.d("forName(...)", Charset.forName("UTF-16BE"));
        h.d("forName(...)", Charset.forName("UTF-16LE"));
        h.d("forName(...)", Charset.forName("US-ASCII"));
        h.d("forName(...)", Charset.forName("ISO-8859-1"));
    }
}

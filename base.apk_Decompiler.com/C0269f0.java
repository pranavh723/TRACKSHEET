package O4;

import J2.c;
import M4.E;
import M4.X;
import M4.Z;
import M4.k0;
import java.nio.charset.Charset;
import java.util.Locale;

/* renamed from: O4.f0  reason: case insensitive filesystem */
public abstract class C0269f0 extends C0253a {

    /* renamed from: u  reason: collision with root package name */
    public static final X f4118u = E.a(":status", new d2(13));

    /* renamed from: q  reason: collision with root package name */
    public k0 f4119q;

    /* renamed from: r  reason: collision with root package name */
    public Z f4120r;

    /* renamed from: s  reason: collision with root package name */
    public Charset f4121s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f4122t;

    public static Charset h(Z z3) {
        String str = (String) z3.c(C0260c0.f4068i);
        if (str != null) {
            String[] split = str.split("charset=", 2);
            try {
                return Charset.forName(split[split.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return c.f2503b;
    }

    public static k0 i(Z z3) {
        char charAt;
        Integer num = (Integer) z3.c(f4118u);
        if (num == null) {
            return k0.f3178m.g("Missing HTTP status code");
        }
        String str = (String) z3.c(C0260c0.f4068i);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (charAt = lowerCase.charAt(16)) == '+' || charAt == ';')) {
                return null;
            }
        }
        k0 g6 = C0260c0.g(num.intValue());
        return g6.a("invalid content-type: " + str);
    }
}

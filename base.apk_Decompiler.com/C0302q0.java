package O4;

import M4.C0181d;
import M4.D;
import java.text.MessageFormat;
import java.util.logging.Level;

/* renamed from: O4.q0  reason: case insensitive filesystem */
public final class C0302q0 extends C0181d {

    /* renamed from: d  reason: collision with root package name */
    public D f4215d;

    public final void m(int i6, String str) {
        D d6 = this.f4215d;
        Level v6 = C0289m.v(i6);
        if (C0295o.f4196c.isLoggable(v6)) {
            C0295o.a(d6, v6, str);
        }
    }

    public final void n(int i6, String str, Object... objArr) {
        D d6 = this.f4215d;
        Level v6 = C0289m.v(i6);
        if (C0295o.f4196c.isLoggable(v6)) {
            C0295o.a(d6, v6, MessageFormat.format(str, objArr));
        }
    }
}

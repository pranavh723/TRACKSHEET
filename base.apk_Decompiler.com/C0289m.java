package O4;

import M4.C0181d;
import M4.C0201y;
import M4.C0202z;
import M4.D;
import java.text.MessageFormat;
import java.util.logging.Level;
import v.C2717e;
import w4.C2801C;

/* renamed from: O4.m  reason: case insensitive filesystem */
public final class C0289m extends C0181d {

    /* renamed from: d  reason: collision with root package name */
    public final C0295o f4187d;

    /* renamed from: e  reason: collision with root package name */
    public final d2 f4188e;

    public C0289m(C0295o oVar, d2 d2Var) {
        this.f4187d = oVar;
        C2801C.i("time", d2Var);
        this.f4188e = d2Var;
    }

    public static Level v(int i6) {
        int d6 = C2717e.d(i6);
        if (d6 == 1) {
            return Level.FINER;
        }
        if (d6 == 2 || d6 == 3) {
            return Level.FINE;
        }
        return Level.FINEST;
    }

    public final void m(int i6, String str) {
        C0201y yVar;
        C0295o oVar = this.f4187d;
        D d6 = oVar.f4198b;
        Level v6 = v(i6);
        if (C0295o.f4196c.isLoggable(v6)) {
            C0295o.a(d6, v6, str);
        }
        if (u(i6) && i6 != 1) {
            int d7 = C2717e.d(i6);
            if (d7 == 2) {
                yVar = C0201y.f3235s;
            } else if (d7 != 3) {
                yVar = C0201y.f3234r;
            } else {
                yVar = C0201y.f3236t;
            }
            C0201y yVar2 = yVar;
            long d8 = this.f4188e.d();
            C2801C.i("description", str);
            new C0202z(str, yVar2, d8, (C0304r0) null);
            synchronized (oVar.f4197a) {
                try {
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void n(int i6, String str, Object... objArr) {
        String str2;
        Level v6 = v(i6);
        if (u(i6) || C0295o.f4196c.isLoggable(v6)) {
            str2 = MessageFormat.format(str, objArr);
        } else {
            str2 = null;
        }
        m(i6, str2);
    }

    public final boolean u(int i6) {
        if (i6 != 1) {
            synchronized (this.f4187d.f4197a) {
            }
        }
        return false;
    }
}

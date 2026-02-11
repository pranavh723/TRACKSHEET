package x5;

import C5.o;
import C5.u;
import E5.e;
import y5.d;

/* renamed from: x5.x  reason: case insensitive filesystem */
public abstract class C2933x {

    /* renamed from: a  reason: collision with root package name */
    public static final C2935z f23070a;

    static {
        String str;
        boolean z3;
        C2932w wVar;
        int i6 = u.f1741a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            z3 = Boolean.parseBoolean(str);
        } else {
            z3 = false;
        }
        if (!z3) {
            wVar = C2932w.f23068A;
        } else {
            e eVar = E.f22977a;
            d dVar = o.f1735a;
            d dVar2 = dVar.f23140v;
            wVar = dVar;
            if (dVar == null) {
                wVar = C2932w.f23068A;
            }
        }
        f23070a = wVar;
    }
}

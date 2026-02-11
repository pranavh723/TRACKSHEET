package X2;

import P2.C0355h;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* renamed from: X2.n  reason: case insensitive filesystem */
public final class C0456n {

    /* renamed from: b  reason: collision with root package name */
    public static final C0456n f6675b = new C0456n();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6676a = new HashMap();

    public final synchronized void a(C0355h hVar, Class cls) {
        try {
            C0355h hVar2 = (C0355h) this.f6676a.get(cls);
            if (hVar2 != null) {
                if (!hVar2.equals(hVar)) {
                    throw new GeneralSecurityException("Different key creator for parameters class already inserted");
                }
            }
            this.f6676a.put(cls, hVar);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}

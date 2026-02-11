package X2;

import O2.i;
import P2.C0356i;
import P5.d;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* renamed from: X2.m  reason: case insensitive filesystem */
public final class C0455m {

    /* renamed from: b  reason: collision with root package name */
    public static final C0455m f6673b;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6674a = new HashMap();

    static {
        C0356i iVar = new C0356i(10);
        C0455m mVar = new C0455m();
        try {
            mVar.a(iVar, C0453k.class);
            f6673b = mVar;
        } catch (GeneralSecurityException e4) {
            throw new IllegalStateException("unexpected error.", e4);
        }
    }

    public final synchronized void a(C0356i iVar, Class cls) {
        try {
            C0356i iVar2 = (C0356i) this.f6674a.get(cls);
            if (iVar2 != null) {
                if (!iVar2.equals(iVar)) {
                    throw new GeneralSecurityException("Different key creator for parameters class " + cls + " already inserted");
                }
            }
            this.f6674a.put(cls, iVar);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final d b(i iVar, Integer num) {
        d a6;
        synchronized (this) {
            C0356i iVar2 = (C0356i) this.f6674a.get(iVar.getClass());
            if (iVar2 != null) {
                a6 = iVar2.a(iVar, num);
            } else {
                throw new GeneralSecurityException("Cannot create a new key for parameters " + iVar + ": no key creator for this class was registered.");
            }
        }
        return a6;
    }
}

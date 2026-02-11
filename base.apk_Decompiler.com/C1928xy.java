package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.xy  reason: case insensitive filesystem */
public final class C1928xy {

    /* renamed from: b  reason: collision with root package name */
    public static final C1928xy f17670b;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f17671a = new HashMap();

    static {
        C1268ix ixVar = new C1268ix(9);
        C1928xy xyVar = new C1928xy();
        try {
            xyVar.b(ixVar, C1752ty.class);
            f17670b = xyVar;
        } catch (GeneralSecurityException e4) {
            throw new IllegalStateException("unexpected error.", e4);
        }
    }

    public final I7 a(Rw rw, Integer num) {
        I7 a6;
        synchronized (this) {
            C1268ix ixVar = (C1268ix) this.f17671a.get(rw.getClass());
            if (ixVar != null) {
                a6 = ixVar.a(rw, num);
            } else {
                String obj = rw.toString();
                throw new GeneralSecurityException("Cannot create a new key for parameters " + obj + ": no key creator for this class was registered.");
            }
        }
        return a6;
    }

    public final synchronized void b(C1268ix ixVar, Class cls) {
        try {
            C1268ix ixVar2 = (C1268ix) this.f17671a.get(cls);
            if (ixVar2 != null) {
                if (!ixVar2.equals(ixVar)) {
                    String obj = cls.toString();
                    throw new GeneralSecurityException("Different key creator for parameters class " + obj + " already inserted");
                }
            }
            this.f17671a.put(cls, ixVar);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}

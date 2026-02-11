package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.yy  reason: case insensitive filesystem */
public final class C1972yy {

    /* renamed from: b  reason: collision with root package name */
    public static final C1972yy f17914b = new C1972yy();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f17915a = new HashMap();

    public final synchronized void a(C1226hx hxVar, Class cls) {
        try {
            C1226hx hxVar2 = (C1226hx) this.f17915a.get(cls);
            if (hxVar2 != null) {
                if (!hxVar2.equals(hxVar)) {
                    throw new GeneralSecurityException("Different key creator for parameters class already inserted");
                }
            }
            this.f17915a.put(cls, hxVar);
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }
}

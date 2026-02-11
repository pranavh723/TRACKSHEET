package com.google.android.gms.internal.ads;

import A.d;
import java.security.GeneralSecurityException;
import java.util.HashMap;

public final class Qy {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f11577a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f11578b;

    public /* synthetic */ Qy(Xr xr) {
        this.f11577a = new HashMap((HashMap) xr.f12763r);
        this.f11578b = new HashMap((HashMap) xr.f12764s);
    }

    public final Object a(I7 i7, Class cls) {
        Py py = new Py(i7.getClass(), cls);
        HashMap hashMap = this.f11577a;
        if (hashMap.containsKey(py)) {
            return ((Ny) hashMap.get(py)).f11175c.b(i7);
        }
        throw new GeneralSecurityException(d.k("No PrimitiveConstructor for ", py.toString(), " available"));
    }
}

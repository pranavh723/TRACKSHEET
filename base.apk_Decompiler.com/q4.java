package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import x3.u0;

public final class q4 extends C2053h {

    /* renamed from: t  reason: collision with root package name */
    public final C2135x2 f18522t;

    /* renamed from: u  reason: collision with root package name */
    public final HashMap f18523u = new HashMap();

    public q4(C2135x2 x2Var) {
        super("require");
        this.f18522t = x2Var;
    }

    public final C2083n a(D0 d02, List list) {
        C2083n nVar;
        u0.F("require", 1, list);
        String j = ((C2112t) d02.f18113s).c(d02, (C2083n) list.get(0)).j();
        HashMap hashMap = this.f18523u;
        if (hashMap.containsKey(j)) {
            return (C2083n) hashMap.get(j);
        }
        HashMap hashMap2 = (HashMap) this.f18522t.f18634r;
        if (hashMap2.containsKey(j)) {
            try {
                nVar = (C2083n) ((Callable) hashMap2.get(j)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(j)));
            }
        } else {
            nVar = C2083n.f18489f;
        }
        if (nVar instanceof C2053h) {
            hashMap.put(j, (C2053h) nVar);
        }
        return nVar;
    }
}

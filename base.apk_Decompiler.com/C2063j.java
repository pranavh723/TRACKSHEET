package com.google.android.gms.internal.measurement;

import A.d;
import java.util.ArrayList;
import n.C2477s;
import x3.u0;

/* renamed from: com.google.android.gms.internal.measurement.j  reason: case insensitive filesystem */
public interface C2063j {
    static C2083n f(C2063j jVar, C2098q qVar, D0 d02, ArrayList arrayList) {
        String str = qVar.f18517r;
        if (jVar.k(str)) {
            C2083n g6 = jVar.g(str);
            if (g6 instanceof C2053h) {
                return ((C2053h) g6).a(d02, arrayList);
            }
            throw new IllegalArgumentException(C2477s.d(str, " is not a function"));
        } else if ("hasOwnProperty".equals(str)) {
            u0.F("hasOwnProperty", 1, arrayList);
            if (jVar.k(((C2112t) d02.f18113s).c(d02, (C2083n) arrayList.get(0)).j())) {
                return C2083n.f18493k;
            }
            return C2083n.f18494l;
        } else {
            throw new IllegalArgumentException(d.j("Object has no function ", str));
        }
    }

    C2083n g(String str);

    boolean k(String str);

    void l(String str, C2083n nVar);
}

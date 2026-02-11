package com.google.android.gms.internal.ads;

import N2.c;

public final class Ev extends Gv {
    public final Object s(Object obj, Throwable th) {
        C1093ew ewVar = (C1093ew) obj;
        c k5 = ewVar.k(th);
        if (k5 != null) {
            return k5;
        }
        throw new NullPointerException(J7.A("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", ewVar));
    }

    public final /* synthetic */ void t(Object obj) {
        l((c) obj);
    }
}

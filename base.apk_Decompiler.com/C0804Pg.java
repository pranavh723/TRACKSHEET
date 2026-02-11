package com.google.android.gms.internal.ads;

import N2.c;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Pg  reason: case insensitive filesystem */
public final class C0804Pg implements Dn {

    /* renamed from: a  reason: collision with root package name */
    public final List f11397a;

    public C0804Pg(List list) {
        this.f11397a = list;
    }

    public final void o() {
        for (c cVar : this.f11397a) {
            C1509oa oaVar = new C1509oa(23);
            cVar.a(new C1575pw(0, cVar, oaVar), C1311jw.f14739r);
        }
    }

    public C0804Pg(C0776Lg lg) {
        this.f11397a = Collections.singletonList(C7.t0(lg));
    }
}

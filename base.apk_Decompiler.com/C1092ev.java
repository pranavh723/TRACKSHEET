package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.ev  reason: case insensitive filesystem */
public final class C1092ev extends Pu {

    /* renamed from: u  reason: collision with root package name */
    public final transient C1180gv f14063u;

    /* renamed from: v  reason: collision with root package name */
    public final transient C1136fv f14064v;

    public C1092ev(C1180gv gvVar, C1136fv fvVar) {
        this.f14063u = gvVar;
        this.f14064v = fvVar;
    }

    public final int b(int i6, Object[] objArr) {
        return this.f14064v.b(i6, objArr);
    }

    public final boolean contains(Object obj) {
        if (this.f14063u.get(obj) != null) {
            return true;
        }
        return false;
    }

    public final Mu g() {
        return this.f14064v;
    }

    public final C1618qv h() {
        return this.f14064v.listIterator(0);
    }

    public final /* synthetic */ Iterator iterator() {
        return this.f14064v.listIterator(0);
    }

    public final boolean j() {
        return true;
    }

    public final int size() {
        return this.f14063u.f14336w;
    }
}

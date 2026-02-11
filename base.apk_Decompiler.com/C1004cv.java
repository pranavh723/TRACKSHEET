package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.cv  reason: case insensitive filesystem */
public final class C1004cv extends Mu {

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ C1048dv f13755t;

    public C1004cv(C1048dv dvVar) {
        this.f13755t = dvVar;
    }

    public final /* bridge */ /* synthetic */ Object get(int i6) {
        C1048dv dvVar = this.f13755t;
        I7.i(i6, dvVar.f13950w);
        int i7 = i6 + i6;
        Object[] objArr = dvVar.f13949v;
        Object obj = objArr[i7];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i7 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    public final boolean j() {
        return true;
    }

    public final int size() {
        return this.f13755t.f13950w;
    }
}

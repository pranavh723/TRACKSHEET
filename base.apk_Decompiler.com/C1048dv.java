package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.dv  reason: case insensitive filesystem */
public final class C1048dv extends Pu {

    /* renamed from: u  reason: collision with root package name */
    public final transient C1180gv f13948u;

    /* renamed from: v  reason: collision with root package name */
    public final transient Object[] f13949v;

    /* renamed from: w  reason: collision with root package name */
    public final transient int f13950w;

    public C1048dv(C1180gv gvVar, Object[] objArr, int i6) {
        this.f13948u = gvVar;
        this.f13949v = objArr;
        this.f13950w = i6;
    }

    public final int b(int i6, Object[] objArr) {
        return g().b(i6, objArr);
    }

    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || !value.equals(this.f13948u.get(key))) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final C1618qv h() {
        return g().listIterator(0);
    }

    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    public final boolean j() {
        return true;
    }

    public final Mu n() {
        return new C1004cv(this);
    }

    public final int size() {
        return this.f13950w;
    }
}

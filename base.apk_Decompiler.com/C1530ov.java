package com.google.android.gms.internal.ads;

import A.d;
import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.ads.ov  reason: case insensitive filesystem */
public final class C1530ov extends Pu {

    /* renamed from: u  reason: collision with root package name */
    public final transient Object f15725u;

    public C1530ov(Object obj) {
        obj.getClass();
        this.f15725u = obj;
    }

    public final int b(int i6, Object[] objArr) {
        objArr[i6] = this.f15725u;
        return i6 + 1;
    }

    public final boolean contains(Object obj) {
        return this.f15725u.equals(obj);
    }

    public final Mu g() {
        return Mu.r(this.f15725u);
    }

    public final C1618qv h() {
        return new Su(this.f15725u);
    }

    public final int hashCode() {
        return this.f15725u.hashCode();
    }

    public final /* synthetic */ Iterator iterator() {
        return new Su(this.f15725u);
    }

    public final boolean j() {
        return false;
    }

    public final int size() {
        return 1;
    }

    public final String toString() {
        return d.k("[", this.f15725u.toString(), "]");
    }
}

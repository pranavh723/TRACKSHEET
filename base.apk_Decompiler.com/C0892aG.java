package com.google.android.gms.internal.ads;

import android.util.SparseBooleanArray;

/* renamed from: com.google.android.gms.internal.ads.aG  reason: case insensitive filesystem */
public final class C0892aG {

    /* renamed from: a  reason: collision with root package name */
    public final SparseBooleanArray f13236a;

    public /* synthetic */ C0892aG(SparseBooleanArray sparseBooleanArray) {
        this.f13236a = sparseBooleanArray;
    }

    public final int a(int i6) {
        SparseBooleanArray sparseBooleanArray = this.f13236a;
        C7.m(i6, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0892aG)) {
            return false;
        }
        C0892aG aGVar = (C0892aG) obj;
        int i6 = So.f11890a;
        SparseBooleanArray sparseBooleanArray = this.f13236a;
        if (i6 >= 24) {
            return sparseBooleanArray.equals(aGVar.f13236a);
        }
        if (sparseBooleanArray.size() != aGVar.f13236a.size()) {
            return false;
        }
        for (int i7 = 0; i7 < sparseBooleanArray.size(); i7++) {
            if (a(i7) != aGVar.a(i7)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i6 = So.f11890a;
        SparseBooleanArray sparseBooleanArray = this.f13236a;
        if (i6 >= 24) {
            return sparseBooleanArray.hashCode();
        }
        int size = sparseBooleanArray.size();
        for (int i7 = 0; i7 < sparseBooleanArray.size(); i7++) {
            size = (size * 31) + a(i7);
        }
        return size;
    }
}

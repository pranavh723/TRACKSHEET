package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.yD  reason: case insensitive filesystem */
public final class C1944yD {

    /* renamed from: a  reason: collision with root package name */
    public final String f17715a;

    /* renamed from: b  reason: collision with root package name */
    public final WG f17716b;

    /* renamed from: c  reason: collision with root package name */
    public final WG f17717c;

    /* renamed from: d  reason: collision with root package name */
    public final int f17718d;

    /* renamed from: e  reason: collision with root package name */
    public final int f17719e;

    public C1944yD(String str, WG wg, WG wg2, int i6, int i7) {
        boolean z3 = true;
        if (i6 != 0) {
            if (i7 == 0) {
                i7 = 0;
            } else {
                z3 = false;
            }
        }
        C7.V(z3);
        if (!TextUtils.isEmpty(str)) {
            this.f17715a = str;
            this.f17716b = wg;
            wg2.getClass();
            this.f17717c = wg2;
            this.f17718d = i6;
            this.f17719e = i7;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1944yD.class == obj.getClass()) {
            C1944yD yDVar = (C1944yD) obj;
            if (this.f17718d != yDVar.f17718d || this.f17719e != yDVar.f17719e || !this.f17715a.equals(yDVar.f17715a) || !this.f17716b.equals(yDVar.f17716b) || !this.f17717c.equals(yDVar.f17717c)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f17715a.hashCode();
        int hashCode2 = this.f17716b.hashCode();
        return this.f17717c.hashCode() + ((hashCode2 + ((hashCode + ((((this.f17718d + 527) * 31) + this.f17719e) * 31)) * 31)) * 31);
    }
}

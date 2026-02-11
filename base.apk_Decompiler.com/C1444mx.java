package com.google.android.gms.internal.ads;

import java.util.Objects;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.mx  reason: case insensitive filesystem */
public final class C1444mx extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final int f15313a;

    /* renamed from: b  reason: collision with root package name */
    public final int f15314b;

    /* renamed from: c  reason: collision with root package name */
    public final int f15315c;

    /* renamed from: d  reason: collision with root package name */
    public final int f15316d;

    /* renamed from: e  reason: collision with root package name */
    public final C1400lx f15317e;

    /* renamed from: f  reason: collision with root package name */
    public final C1356kx f15318f;

    public C1444mx(int i6, int i7, int i8, int i9, C1400lx lxVar, C1356kx kxVar) {
        this.f15313a = i6;
        this.f15314b = i7;
        this.f15315c = i8;
        this.f15316d = i9;
        this.f15317e = lxVar;
        this.f15318f = kxVar;
    }

    public final boolean a() {
        return this.f15317e != C1400lx.f15140e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1444mx)) {
            return false;
        }
        C1444mx mxVar = (C1444mx) obj;
        if (mxVar.f15313a == this.f15313a && mxVar.f15314b == this.f15314b && mxVar.f15315c == this.f15315c && mxVar.f15316d == this.f15316d && mxVar.f15317e == this.f15317e && mxVar.f15318f == this.f15318f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C1444mx.class, Integer.valueOf(this.f15313a), Integer.valueOf(this.f15314b), Integer.valueOf(this.f15315c), Integer.valueOf(this.f15316d), this.f15317e, this.f15318f});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f15317e);
        String valueOf2 = String.valueOf(this.f15318f);
        StringBuilder sb = new StringBuilder("AesCtrHmacAead Parameters (variant: ");
        sb.append(valueOf);
        sb.append(", hashType: ");
        sb.append(valueOf2);
        sb.append(", ");
        sb.append(this.f15315c);
        sb.append("-byte IV, and ");
        sb.append(this.f15316d);
        sb.append("-byte tags, and ");
        sb.append(this.f15313a);
        sb.append("-byte AES key, and ");
        return C2477s.g(sb, this.f15314b, "-byte HMAC key)");
    }
}

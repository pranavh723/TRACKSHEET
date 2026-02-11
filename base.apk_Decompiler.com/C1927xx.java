package com.google.android.gms.internal.ads;

import androidx.fragment.app.C0564w;
import java.util.Objects;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.xx  reason: case insensitive filesystem */
public final class C1927xx extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final int f17668a;

    /* renamed from: b  reason: collision with root package name */
    public final C1356kx f17669b;

    public C1927xx(int i6, C1356kx kxVar) {
        this.f17668a = i6;
        this.f17669b = kxVar;
    }

    public final boolean a() {
        return this.f17669b != C1356kx.f14912A;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1927xx)) {
            return false;
        }
        C1927xx xxVar = (C1927xx) obj;
        if (xxVar.f17668a == this.f17668a && xxVar.f17669b == this.f17669b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C1927xx.class, Integer.valueOf(this.f17668a), this.f17669b});
    }

    public final String toString() {
        return C2477s.g(C0564w.n("AesGcmSiv Parameters (variant: ", String.valueOf(this.f17669b), ", "), this.f17668a, "-byte key)");
    }
}

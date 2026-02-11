package com.google.android.gms.internal.ads;

import androidx.fragment.app.C0564w;
import java.util.Objects;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.qx  reason: case insensitive filesystem */
public final class C1620qx extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final int f16185a;

    /* renamed from: b  reason: collision with root package name */
    public final int f16186b;

    /* renamed from: c  reason: collision with root package name */
    public final C1576px f16187c;

    public C1620qx(int i6, int i7, C1576px pxVar) {
        this.f16185a = i6;
        this.f16186b = i7;
        this.f16187c = pxVar;
    }

    public final boolean a() {
        return this.f16187c != C1576px.f16006v;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1620qx)) {
            return false;
        }
        C1620qx qxVar = (C1620qx) obj;
        if (qxVar.f16185a == this.f16185a && qxVar.f16186b == this.f16186b && qxVar.f16187c == this.f16187c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C1620qx.class, Integer.valueOf(this.f16185a), Integer.valueOf(this.f16186b), 16, this.f16187c});
    }

    public final String toString() {
        StringBuilder n6 = C0564w.n("AesEax Parameters (variant: ", String.valueOf(this.f16187c), ", ");
        n6.append(this.f16186b);
        n6.append("-byte IV, 16-byte tag, and ");
        return C2477s.g(n6, this.f16185a, "-byte key)");
    }
}

package com.google.android.gms.internal.ads;

import androidx.fragment.app.C0564w;
import java.util.Objects;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.ux  reason: case insensitive filesystem */
public final class C1795ux extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final int f17115a;

    /* renamed from: b  reason: collision with root package name */
    public final Mw f17116b;

    public C1795ux(int i6, Mw mw) {
        this.f17115a = i6;
        this.f17116b = mw;
    }

    public final boolean a() {
        return this.f17116b != Mw.f10889y;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1795ux)) {
            return false;
        }
        C1795ux uxVar = (C1795ux) obj;
        if (uxVar.f17115a == this.f17115a && uxVar.f17116b == this.f17116b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C1795ux.class, Integer.valueOf(this.f17115a), 12, 16, this.f17116b});
    }

    public final String toString() {
        return C2477s.g(C0564w.n("AesGcm Parameters (variant: ", String.valueOf(this.f17116b), ", 12-byte IV, 16-byte tag, and "), this.f17115a, "-byte key)");
    }
}

package com.google.android.gms.internal.ads;

import androidx.fragment.app.C0564w;
import java.util.Objects;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.ez  reason: case insensitive filesystem */
public final class C1096ez extends C1534oz {

    /* renamed from: a  reason: collision with root package name */
    public final int f14069a;

    /* renamed from: b  reason: collision with root package name */
    public final int f14070b;

    /* renamed from: c  reason: collision with root package name */
    public final Mw f14071c;

    public C1096ez(int i6, int i7, Mw mw) {
        this.f14069a = i6;
        this.f14070b = i7;
        this.f14071c = mw;
    }

    public final boolean a() {
        return this.f14071c != Mw.I;
    }

    public final int b() {
        Mw mw = Mw.I;
        int i6 = this.f14070b;
        Mw mw2 = this.f14071c;
        if (mw2 == mw) {
            return i6;
        }
        if (mw2 == Mw.f10881F || mw2 == Mw.f10882G || mw2 == Mw.f10883H) {
            return i6 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1096ez)) {
            return false;
        }
        C1096ez ezVar = (C1096ez) obj;
        if (ezVar.f14069a == this.f14069a && ezVar.b() == b() && ezVar.f14071c == this.f14071c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C1096ez.class, Integer.valueOf(this.f14069a), Integer.valueOf(this.f14070b), this.f14071c});
    }

    public final String toString() {
        StringBuilder n6 = C0564w.n("AES-CMAC Parameters (variant: ", String.valueOf(this.f14071c), ", ");
        n6.append(this.f14070b);
        n6.append("-byte tags, and ");
        return C2477s.g(n6, this.f14069a, "-byte key)");
    }
}

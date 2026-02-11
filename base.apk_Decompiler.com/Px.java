package com.google.android.gms.internal.ads;

import A.d;
import java.util.Objects;

public final class Px extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final C1576px f11447a;

    public Px(C1576px pxVar) {
        this.f11447a = pxVar;
    }

    public final boolean a() {
        return this.f11447a != C1576px.f16003A;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Px) && ((Px) obj).f11447a == this.f11447a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Px.class, this.f11447a});
    }

    public final String toString() {
        return d.k("XChaCha20Poly1305 Parameters (variant: ", this.f11447a.f16012s, ")");
    }
}

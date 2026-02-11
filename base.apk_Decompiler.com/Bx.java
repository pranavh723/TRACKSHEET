package com.google.android.gms.internal.ads;

import A.d;
import java.util.Objects;

public final class Bx extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final C1400lx f9052a;

    public Bx(C1400lx lxVar) {
        this.f9052a = lxVar;
    }

    public final boolean a() {
        return this.f9052a != C1400lx.f15143h;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Bx) && ((Bx) obj).f9052a == this.f9052a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Bx.class, this.f9052a});
    }

    public final String toString() {
        return d.k("ChaCha20Poly1305 Parameters (variant: ", this.f9052a.f15146b, ")");
    }
}

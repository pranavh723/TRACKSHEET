package com.google.android.gms.internal.ads;

import androidx.fragment.app.C0564w;
import java.security.GeneralSecurityException;
import java.util.Objects;
import n.C2477s;

public final class Mx extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final C1400lx f10893a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10894b;

    public Mx(C1400lx lxVar, int i6) {
        this.f10893a = lxVar;
        this.f10894b = i6;
    }

    public static Mx b(C1400lx lxVar, int i6) {
        if (i6 >= 8 && i6 <= 12) {
            return new Mx(lxVar, i6);
        }
        throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
    }

    public final boolean a() {
        return this.f10893a != C1400lx.j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Mx)) {
            return false;
        }
        Mx mx = (Mx) obj;
        if (mx.f10893a == this.f10893a && mx.f10894b == this.f10894b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Mx.class, this.f10893a, Integer.valueOf(this.f10894b)});
    }

    public final String toString() {
        return C2477s.g(C0564w.n("X-AES-GCM Parameters (variant: ", this.f10893a.f15146b, "salt_size_bytes: "), this.f10894b, ")");
    }
}

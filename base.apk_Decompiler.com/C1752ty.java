package com.google.android.gms.internal.ads;

import A.d;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.ty  reason: case insensitive filesystem */
public final class C1752ty extends Rw {

    /* renamed from: a  reason: collision with root package name */
    public final Uy f16827a;

    public C1752ty(Uy uy) {
        this.f16827a = uy;
    }

    public final boolean a() {
        if (this.f16827a.f12319b.z() != HA.RAW) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1752ty)) {
            return false;
        }
        Uy uy = ((C1752ty) obj).f16827a;
        Uy uy2 = this.f16827a;
        if (uy2.f12319b.z().equals(uy.f12319b.z())) {
            String B6 = uy2.f12319b.B();
            C1502oA oAVar = uy.f12319b;
            if (!B6.equals(oAVar.B()) || !uy2.f12319b.A().equals(oAVar.A())) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Uy uy = this.f16827a;
        return Objects.hash(new Object[]{uy.f12319b, uy.f12318a});
    }

    public final String toString() {
        String str;
        Uy uy = this.f16827a;
        String B6 = uy.f12319b.B();
        int ordinal = uy.f12319b.z().ordinal();
        if (ordinal == 1) {
            str = "TINK";
        } else if (ordinal == 2) {
            str = "LEGACY";
        } else if (ordinal == 3) {
            str = "RAW";
        } else if (ordinal != 4) {
            str = "UNKNOWN";
        } else {
            str = "CRUNCHY";
        }
        return d.l("(typeUrl=", B6, ", outputPrefixType=", str, ")");
    }
}

package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.kG  reason: case insensitive filesystem */
public final class C1332kG {

    /* renamed from: a  reason: collision with root package name */
    public final int f14816a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f14817b;

    public C1332kG(int i6, boolean z3) {
        this.f14816a = i6;
        this.f14817b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1332kG.class != obj.getClass()) {
            return false;
        }
        C1332kG kGVar = (C1332kG) obj;
        if (this.f14816a == kGVar.f14816a && this.f14817b == kGVar.f14817b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f14816a * 31) + (this.f14817b ? 1 : 0);
    }
}

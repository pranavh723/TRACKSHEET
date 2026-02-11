package com.google.android.gms.internal.ads;

import java.util.Objects;
import n.C2477s;

/* renamed from: com.google.android.gms.internal.ads.lz  reason: case insensitive filesystem */
public final class C1402lz extends C1534oz {

    /* renamed from: a  reason: collision with root package name */
    public final int f15149a;

    /* renamed from: b  reason: collision with root package name */
    public final int f15150b;

    /* renamed from: c  reason: collision with root package name */
    public final C1358kz f15151c;

    /* renamed from: d  reason: collision with root package name */
    public final C1314jz f15152d;

    public C1402lz(int i6, int i7, C1358kz kzVar, C1314jz jzVar) {
        this.f15149a = i6;
        this.f15150b = i7;
        this.f15151c = kzVar;
        this.f15152d = jzVar;
    }

    public final boolean a() {
        return this.f15151c != C1358kz.f14931e;
    }

    public final int b() {
        C1358kz kzVar = C1358kz.f14931e;
        int i6 = this.f15150b;
        C1358kz kzVar2 = this.f15151c;
        if (kzVar2 == kzVar) {
            return i6;
        }
        if (kzVar2 == C1358kz.f14928b || kzVar2 == C1358kz.f14929c || kzVar2 == C1358kz.f14930d) {
            return i6 + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1402lz)) {
            return false;
        }
        C1402lz lzVar = (C1402lz) obj;
        if (lzVar.f15149a == this.f15149a && lzVar.b() == b() && lzVar.f15151c == this.f15151c && lzVar.f15152d == this.f15152d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{C1402lz.class, Integer.valueOf(this.f15149a), Integer.valueOf(this.f15150b), this.f15151c, this.f15152d});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f15151c);
        String valueOf2 = String.valueOf(this.f15152d);
        StringBuilder sb = new StringBuilder("HMAC Parameters (variant: ");
        sb.append(valueOf);
        sb.append(", hashType: ");
        sb.append(valueOf2);
        sb.append(", ");
        sb.append(this.f15150b);
        sb.append("-byte tags, and ");
        return C2477s.g(sb, this.f15149a, "-byte key)");
    }
}

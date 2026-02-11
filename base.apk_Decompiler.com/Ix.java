package com.google.android.gms.internal.ads;

import java.util.Objects;

public final class Ix extends C0962bx {

    /* renamed from: a  reason: collision with root package name */
    public final C1356kx f10376a;

    /* renamed from: b  reason: collision with root package name */
    public final String f10377b;

    /* renamed from: c  reason: collision with root package name */
    public final Mw f10378c;

    /* renamed from: d  reason: collision with root package name */
    public final C0962bx f10379d;

    public Ix(C1356kx kxVar, String str, Mw mw, C0962bx bxVar) {
        this.f10376a = kxVar;
        this.f10377b = str;
        this.f10378c = mw;
        this.f10379d = bxVar;
    }

    public final boolean a() {
        return this.f10376a != C1356kx.f14914C;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Ix)) {
            return false;
        }
        Ix ix = (Ix) obj;
        if (!ix.f10378c.equals(this.f10378c) || !ix.f10379d.equals(this.f10379d) || !ix.f10377b.equals(this.f10377b) || !ix.f10376a.equals(this.f10376a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Ix.class, this.f10377b, this.f10378c, this.f10379d, this.f10376a});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f10378c);
        String valueOf2 = String.valueOf(this.f10379d);
        String valueOf3 = String.valueOf(this.f10376a);
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.f10377b + ", dekParsingStrategy: " + valueOf + ", dekParametersForNewKeys: " + valueOf2 + ", variant: " + valueOf3 + ")";
    }
}

package com.google.crypto.tink.shaded.protobuf;

import A.d;
import n.C2477s;

/* renamed from: com.google.crypto.tink.shaded.protobuf.f  reason: case insensitive filesystem */
public final class C2152f extends C2153g {

    /* renamed from: v  reason: collision with root package name */
    public final int f18716v;

    /* renamed from: w  reason: collision with root package name */
    public final int f18717w;

    public C2152f(byte[] bArr, int i6, int i7) {
        super(bArr);
        C2154h.c(i6, i6 + i7, bArr.length);
        this.f18716v = i6;
        this.f18717w = i7;
    }

    public final byte b(int i6) {
        int i7 = this.f18717w;
        if (((i7 - (i6 + 1)) | i6) >= 0) {
            return this.f18719u[this.f18716v + i6];
        } else if (i6 < 0) {
            throw new ArrayIndexOutOfBoundsException(C2477s.c(i6, "Index < 0: "));
        } else {
            throw new ArrayIndexOutOfBoundsException(d.g(i6, i7, "Index > length: ", ", "));
        }
    }

    public final void g(int i6, byte[] bArr) {
        System.arraycopy(this.f18719u, this.f18716v, bArr, 0, i6);
    }

    public final int j() {
        return this.f18716v;
    }

    public final byte k(int i6) {
        return this.f18719u[this.f18716v + i6];
    }

    public final int size() {
        return this.f18717w;
    }
}

package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.gB  reason: case insensitive filesystem */
public final class C1153gB extends C1197hB {

    /* renamed from: u  reason: collision with root package name */
    public final int f14265u;

    /* renamed from: v  reason: collision with root package name */
    public final int f14266v;

    public C1153gB(byte[] bArr, int i6, int i7) {
        super(bArr);
        C1283jB.s(i6, i6 + i7, bArr.length);
        this.f14265u = i6;
        this.f14266v = i7;
    }

    public final byte c(int i6) {
        C1283jB.x(i6, this.f14266v);
        return this.f14392t[this.f14265u + i6];
    }

    public final byte f(int i6) {
        return this.f14392t[this.f14265u + i6];
    }

    public final int h() {
        return this.f14266v;
    }

    public final void j(int i6, int i7, int i8, byte[] bArr) {
        System.arraycopy(this.f14392t, this.f14265u + i6, bArr, i7, i8);
    }

    public final int y() {
        return this.f14265u;
    }
}

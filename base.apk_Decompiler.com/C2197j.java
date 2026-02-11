package com.google.protobuf;

/* renamed from: com.google.protobuf.j  reason: case insensitive filesystem */
public final class C2197j extends C2199k {

    /* renamed from: v  reason: collision with root package name */
    public final int f19052v;

    /* renamed from: w  reason: collision with root package name */
    public final int f19053w;

    public C2197j(byte[] bArr, int i6, int i7) {
        super(bArr);
        C2201l.h(i6, i6 + i7, bArr.length);
        this.f19052v = i6;
        this.f19053w = i7;
    }

    public final int A() {
        return this.f19052v;
    }

    public final byte f(int i6) {
        C2201l.g(i6, this.f19053w);
        return this.f19058u[this.f19052v + i6];
    }

    public final void k(int i6, int i7, int i8, byte[] bArr) {
        System.arraycopy(this.f19058u, this.f19052v + i6, bArr, i7, i8);
    }

    public final byte n(int i6) {
        return this.f19058u[this.f19052v + i6];
    }

    public final int size() {
        return this.f19053w;
    }
}

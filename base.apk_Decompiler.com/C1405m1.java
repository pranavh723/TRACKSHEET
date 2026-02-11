package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.m1  reason: case insensitive filesystem */
public final class C1405m1 implements C1361l1 {

    /* renamed from: r  reason: collision with root package name */
    public final int f15156r;

    /* renamed from: s  reason: collision with root package name */
    public final int f15157s;

    /* renamed from: t  reason: collision with root package name */
    public int f15158t;

    /* renamed from: u  reason: collision with root package name */
    public int f15159u;

    /* renamed from: v  reason: collision with root package name */
    public final Object f15160v;

    public C1405m1(int i6, int i7, int i8, int i9, int i10, byte[] bArr) {
        this.f15156r = i7;
        this.f15157s = i8;
        this.f15158t = i9;
        this.f15159u = i10;
        this.f15160v = bArr;
    }

    public int a() {
        return -1;
    }

    public int e() {
        return this.f15156r;
    }

    public int j() {
        C1128fn fnVar = (C1128fn) this.f15160v;
        int i6 = this.f15157s;
        if (i6 == 8) {
            return fnVar.v();
        }
        if (i6 == 16) {
            return fnVar.z();
        }
        int i7 = this.f15158t;
        this.f15158t = i7 + 1;
        if (i7 % 2 != 0) {
            return this.f15159u & 15;
        }
        int v6 = fnVar.v();
        this.f15159u = v6;
        return (v6 & 240) >> 4;
    }

    public C1405m1(C1174gp gpVar) {
        C1128fn fnVar = gpVar.f14311c;
        this.f15160v = fnVar;
        fnVar.j(12);
        this.f15157s = fnVar.y() & 255;
        this.f15156r = fnVar.y();
    }
}

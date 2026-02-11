package com.google.android.gms.internal.ads;

import Q3.z;

/* renamed from: com.google.android.gms.internal.ads.q0  reason: case insensitive filesystem */
public final class C1580q0 {

    /* renamed from: a  reason: collision with root package name */
    public final C1930y f16019a;

    /* renamed from: b  reason: collision with root package name */
    public final C f16020b;

    /* renamed from: c  reason: collision with root package name */
    public C1974z f16021c;

    /* renamed from: d  reason: collision with root package name */
    public final int f16022d;

    public C1580q0(A a6, C c2, long j, long j5, long j6, long j7, long j8, int i6) {
        this.f16020b = c2;
        this.f16022d = i6;
        this.f16019a = new C1930y(a6, j, j5, j6, j7, j8);
    }

    public static final int c(E e4, long j, z zVar) {
        if (j == e4.f9409u) {
            return 0;
        }
        zVar.f5280a = j;
        return 1;
    }

    public static /* bridge */ /* synthetic */ int d(int i6, byte[] bArr) {
        return (bArr[i6 + 3] & 255) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6 + 2] & 255) << 8);
    }

    public final int a(E e4, z zVar) {
        long j;
        E e6 = e4;
        z zVar2 = zVar;
        while (true) {
            C1974z zVar3 = this.f16021c;
            C7.I(zVar3);
            long j5 = zVar3.f17921f;
            long j6 = zVar3.f17922g;
            j = zVar3.f17923h;
            int i6 = ((j6 - j5) > ((long) this.f16022d) ? 1 : ((j6 - j5) == ((long) this.f16022d) ? 0 : -1));
            C c2 = this.f16020b;
            if (i6 <= 0) {
                this.f16021c = null;
                c2.e();
                return c(e6, j5, zVar2);
            }
            long j7 = j - e6.f9409u;
            if (j7 >= 0 && j7 <= 262144) {
                e6.k((int) j7);
                e6.f9411w = 0;
                B c6 = c2.c(e6, zVar3.f17917b);
                int i7 = c6.f8928a;
                if (i7 != -3) {
                    long j8 = c6.f8929b;
                    long j9 = c6.f8930c;
                    if (i7 == -2) {
                        long j10 = j8;
                        long j11 = j9;
                        zVar3.f17919d = j10;
                        zVar3.f17921f = j11;
                        long j12 = zVar3.f17920e;
                        long j13 = zVar3.f17922g;
                        long j14 = zVar3.f17918c;
                        long j15 = zVar3.f17917b;
                        zVar3.f17923h = C1974z.a(j15, j10, j12, j11, j13, j14);
                    } else if (i7 != -1) {
                        long j16 = j9 - e6.f9409u;
                        if (j16 >= 0 && j16 <= 262144) {
                            e6.k((int) j16);
                        }
                        this.f16021c = null;
                        c2.e();
                        return c(e6, j9, zVar2);
                    } else {
                        zVar3.f17920e = j8;
                        zVar3.f17922g = j9;
                        long j17 = zVar3.f17919d;
                        long j18 = j17;
                        long j19 = j8;
                        zVar3.f17923h = C1974z.a(zVar3.f17917b, j18, j19, zVar3.f17921f, j9, zVar3.f17918c);
                    }
                } else {
                    this.f16021c = null;
                    c2.e();
                    return c(e6, j, zVar2);
                }
            }
        }
        return c(e6, j, zVar2);
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.z, java.lang.Object] */
    public final void b(long j) {
        long j5 = j;
        C1974z zVar = this.f16021c;
        if (zVar == null || zVar.f17916a != j5) {
            C1930y yVar = this.f16019a;
            long g6 = yVar.f17672a.g(j5);
            long j6 = yVar.f17676e;
            long j7 = yVar.f17677f;
            long j8 = yVar.f17674c;
            long j9 = yVar.f17675d;
            ? obj = new Object();
            obj.f17916a = j5;
            obj.f17917b = g6;
            obj.f17919d = 0;
            obj.f17920e = j8;
            obj.f17921f = j9;
            obj.f17922g = j6;
            obj.f17918c = j7;
            obj.f17923h = C1974z.a(g6, 0, j8, j9, j6, j7);
            this.f16021c = obj;
        }
    }
}

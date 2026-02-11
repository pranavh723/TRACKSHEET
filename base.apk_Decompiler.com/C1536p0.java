package com.google.android.gms.internal.ads;

import Q3.z;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.p0  reason: case insensitive filesystem */
public final class C1536p0 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15738a;

    /* renamed from: b  reason: collision with root package name */
    public final I f15739b;

    public C1536p0(int i6) {
        this.f15738a = i6;
        switch (i6) {
            case 1:
                this.f15739b = new Y(35152, "image/png", 2);
                return;
            case 2:
                this.f15739b = new C1931y0();
                return;
            default:
                this.f15739b = new Y(16973, "image/bmp", 2);
                return;
        }
    }

    public final boolean c(J j) {
        switch (this.f15738a) {
            case 0:
                return ((Y) this.f15739b).c(j);
            case 1:
                return ((Y) this.f15739b).c(j);
            default:
                return ((C1931y0) this.f15739b).c(j);
        }
    }

    public final void e(long j, long j5) {
        switch (this.f15738a) {
            case 0:
                ((Y) this.f15739b).e(j, j5);
                return;
            case 1:
                ((Y) this.f15739b).e(j, j5);
                return;
            default:
                ((C1931y0) this.f15739b).e(j, j5);
                return;
        }
    }

    public final void f(K k5) {
        switch (this.f15738a) {
            case 0:
                ((Y) this.f15739b).f(k5);
                return;
            case 1:
                ((Y) this.f15739b).f(k5);
                return;
            default:
                ((C1931y0) this.f15739b).f17679b = (C1376lG) k5;
                return;
        }
    }

    public final List h() {
        switch (this.f15738a) {
            case 0:
                Ku ku = Mu.f10874s;
                return C0960bv.f13573v;
            case 1:
                Ku ku2 = Mu.f10874s;
                return C0960bv.f13573v;
            default:
                Ku ku3 = Mu.f10874s;
                return C0960bv.f13573v;
        }
    }

    public final int i(J j, z zVar) {
        switch (this.f15738a) {
            case 0:
                return ((Y) this.f15739b).i(j, zVar);
            case 1:
                return ((Y) this.f15739b).i(j, zVar);
            default:
                return ((C1931y0) this.f15739b).i(j, zVar);
        }
    }
}

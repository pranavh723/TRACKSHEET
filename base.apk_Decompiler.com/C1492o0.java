package com.google.android.gms.internal.ads;

import Q3.z;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.o0  reason: case insensitive filesystem */
public final class C1492o0 implements I {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15488a;

    /* renamed from: b  reason: collision with root package name */
    public final C1128fn f15489b;

    /* renamed from: c  reason: collision with root package name */
    public final Y f15490c;

    public C1492o0(int i6) {
        this.f15488a = i6;
        switch (i6) {
            case 1:
                this.f15489b = new C1128fn(4);
                this.f15490c = new Y(-1, "image/heif", -1);
                return;
            case 2:
                this.f15489b = new C1128fn(4);
                this.f15490c = new Y(-1, "image/webp", -1);
                return;
            default:
                this.f15489b = new C1128fn(4);
                this.f15490c = new Y(-1, "image/avif", -1);
                return;
        }
    }

    public final boolean c(J j) {
        switch (this.f15488a) {
            case 0:
                ((E) j).g(4, false);
                E e4 = (E) j;
                C1128fn fnVar = this.f15489b;
                fnVar.g(4);
                e4.B(fnVar.f14189a, 0, 4, false);
                if (fnVar.D() != ((long) 1718909296)) {
                    return false;
                }
                fnVar.g(4);
                e4.B(fnVar.f14189a, 0, 4, false);
                if (fnVar.D() == ((long) 1635150182)) {
                    return true;
                }
                return false;
            case 1:
                ((E) j).g(4, false);
                E e6 = (E) j;
                C1128fn fnVar2 = this.f15489b;
                fnVar2.g(4);
                e6.B(fnVar2.f14189a, 0, 4, false);
                if (fnVar2.D() != ((long) 1718909296)) {
                    return false;
                }
                fnVar2.g(4);
                e6.B(fnVar2.f14189a, 0, 4, false);
                if (fnVar2.D() == ((long) 1751476579)) {
                    return true;
                }
                return false;
            default:
                C1128fn fnVar3 = this.f15489b;
                fnVar3.g(4);
                E e7 = (E) j;
                e7.B(fnVar3.f14189a, 0, 4, false);
                if (fnVar3.D() != 1380533830) {
                    return false;
                }
                e7.g(4, false);
                fnVar3.g(4);
                e7.B(fnVar3.f14189a, 0, 4, false);
                if (fnVar3.D() == 1464156752) {
                    return true;
                }
                return false;
        }
    }

    public final void e(long j, long j5) {
        switch (this.f15488a) {
            case 0:
                this.f15490c.e(j, j5);
                return;
            case 1:
                this.f15490c.e(j, j5);
                return;
            default:
                this.f15490c.e(j, j5);
                return;
        }
    }

    public final void f(K k5) {
        switch (this.f15488a) {
            case 0:
                this.f15490c.f(k5);
                return;
            case 1:
                this.f15490c.f(k5);
                return;
            default:
                this.f15490c.f(k5);
                return;
        }
    }

    public final List h() {
        switch (this.f15488a) {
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
        switch (this.f15488a) {
            case 0:
                return this.f15490c.i(j, zVar);
            case 1:
                return this.f15490c.i(j, zVar);
            default:
                return this.f15490c.i(j, zVar);
        }
    }
}

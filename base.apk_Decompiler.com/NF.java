package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;

public final class NF implements Xu {

    /* renamed from: r  reason: collision with root package name */
    public final Xu f11114r;

    /* renamed from: s  reason: collision with root package name */
    public final int f11115s;

    /* renamed from: t  reason: collision with root package name */
    public final C1246iG f11116t;

    /* renamed from: u  reason: collision with root package name */
    public final byte[] f11117u;

    /* renamed from: v  reason: collision with root package name */
    public int f11118v;

    public NF(Xu xu, int i6, C1246iG iGVar) {
        boolean z3;
        if (i6 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C7.V(z3);
        this.f11114r = xu;
        this.f11115s = i6;
        this.f11116t = iGVar;
        this.f11117u = new byte[1];
        this.f11118v = i6;
    }

    public final long a(Dw dw) {
        throw new UnsupportedOperationException();
    }

    public final Map b() {
        return this.f11114r.b();
    }

    public final void d(C1810vB vBVar) {
        vBVar.getClass();
        this.f11114r.d(vBVar);
    }

    public final int e(byte[] bArr, int i6, int i7) {
        long max;
        int i8 = this.f11118v;
        Xu xu = this.f11114r;
        if (i8 == 0) {
            byte[] bArr2 = this.f11117u;
            int i9 = 0;
            if (xu.e(bArr2, 0, 1) != -1) {
                int i10 = (bArr2[0] & 255) << 4;
                if (i10 != 0) {
                    byte[] bArr3 = new byte[i10];
                    int i11 = i10;
                    while (i11 > 0) {
                        int e4 = xu.e(bArr3, i9, i11);
                        if (e4 != -1) {
                            i9 += e4;
                            i11 -= e4;
                        }
                    }
                    while (i10 > 0) {
                        int i12 = i10 - 1;
                        if (bArr3[i12] != 0) {
                            break;
                        }
                        i10 = i12;
                    }
                    if (i10 > 0) {
                        C1128fn fnVar = new C1128fn(i10, bArr3);
                        C1246iG iGVar = this.f11116t;
                        if (!iGVar.f14559l) {
                            max = iGVar.f14557i;
                        } else {
                            max = Math.max(iGVar.f14560m.p(true), iGVar.f14557i);
                        }
                        long j = max;
                        int o6 = fnVar.o();
                        C0965c0 c0Var = iGVar.f14558k;
                        c0Var.getClass();
                        c0Var.d(o6, fnVar);
                        c0Var.e(j, 1, o6, 0, (C0921b0) null);
                        iGVar.f14559l = true;
                    }
                }
                i8 = this.f11115s;
                this.f11118v = i8;
            }
            return -1;
        }
        int e6 = xu.e(bArr, i6, Math.min(i8, i7));
        if (e6 != -1) {
            this.f11118v -= e6;
        }
        return e6;
    }

    public final void h() {
        throw new UnsupportedOperationException();
    }

    public final Uri j() {
        return this.f11114r.j();
    }
}

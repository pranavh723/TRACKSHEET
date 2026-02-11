package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.lB  reason: case insensitive filesystem */
public final class C1371lB implements Xu {

    /* renamed from: r  reason: collision with root package name */
    public final Xu f14986r;

    /* renamed from: s  reason: collision with root package name */
    public Uri f14987s = Uri.EMPTY;

    public C1371lB(Xu xu) {
        this.f14986r = xu;
        Map map = Collections.EMPTY_MAP;
    }

    public final long a(Dw dw) {
        Xu xu = this.f14986r;
        this.f14987s = dw.f9395a;
        Map map = Collections.EMPTY_MAP;
        try {
            long a6 = xu.a(dw);
            Uri j = xu.j();
            if (j != null) {
                this.f14987s = j;
            }
            xu.b();
            return a6;
        } catch (Throwable th) {
            Uri j5 = xu.j();
            if (j5 != null) {
                this.f14987s = j5;
            }
            xu.b();
            throw th;
        }
    }

    public final Map b() {
        return this.f14986r.b();
    }

    public final void d(C1810vB vBVar) {
        vBVar.getClass();
        this.f14986r.d(vBVar);
    }

    public final int e(byte[] bArr, int i6, int i7) {
        return this.f14986r.e(bArr, i6, i7);
    }

    public final void h() {
        this.f14986r.h();
    }

    public final Uri j() {
        return this.f14986r.j();
    }
}

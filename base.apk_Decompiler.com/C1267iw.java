package com.google.android.gms.internal.ads;

import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.google.android.gms.internal.ads.iw  reason: case insensitive filesystem */
public final class C1267iw extends Zv {

    /* renamed from: G  reason: collision with root package name */
    public C1225hw f14613G;

    public final void j() {
        C1225hw hwVar = this.f14613G;
        if (hwVar != null) {
            hwVar.g();
        }
    }

    public final void u(int i6, Object obj) {
    }

    public final void v() {
        C1225hw hwVar = this.f14613G;
        if (hwVar != null) {
            try {
                hwVar.f14469t.execute(hwVar);
            } catch (RejectedExecutionException e4) {
                hwVar.f14470u.g(e4);
            }
        }
    }

    public final void x(int i6) {
        this.f13121C = null;
        if (i6 == 1) {
            this.f14613G = null;
        }
    }
}

package com.google.android.gms.internal.ads;

import Q1.j;
import android.content.Context;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.Tf  reason: case insensitive filesystem */
public final class C0831Tf implements Eh {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f11979r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f11980s;

    public /* synthetic */ C0831Tf(int i6, Object obj) {
        this.f11979r = i6;
        this.f11980s = obj;
    }

    public final void e(Context context) {
        switch (this.f11979r) {
            case 0:
                try {
                    ((Lq) this.f11980s).f10740a.a();
                    return;
                } catch (Fq e4) {
                    j.j("Cannot invoke onDestroy for the mediation adapter.", e4);
                    return;
                } catch (Throwable th) {
                    throw new Exception(th);
                }
            default:
                C0767Ke ke = (C0767Ke) this.f11980s;
                if (ke != null) {
                    ke.destroy();
                    return;
                }
                return;
        }
    }

    public final void k(Context context) {
        switch (this.f11979r) {
            case 0:
                C0770La la = ((Lq) this.f11980s).f10740a;
                try {
                    la.L();
                    if (context != null) {
                        la.N0(new C2574b(context));
                        return;
                    }
                    return;
                } catch (Fq e4) {
                    j.j("Cannot invoke onResume for the mediation adapter.", e4);
                    return;
                } catch (Throwable th) {
                    throw new Exception(th);
                }
            default:
                C0767Ke ke = (C0767Ke) this.f11980s;
                if (ke != null) {
                    ke.onResume();
                    return;
                }
                return;
        }
    }

    public final void t(Context context) {
        switch (this.f11979r) {
            case 0:
                try {
                    ((Lq) this.f11980s).f10740a.x1();
                    return;
                } catch (Fq e4) {
                    j.j("Cannot invoke onPause for the mediation adapter.", e4);
                    return;
                } catch (Throwable th) {
                    throw new Exception(th);
                }
            default:
                C0767Ke ke = (C0767Ke) this.f11980s;
                if (ke != null) {
                    ke.onPause();
                    return;
                }
                return;
        }
    }
}

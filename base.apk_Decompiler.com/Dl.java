package com.google.android.gms.internal.ads;

import A.j;
import B2.B;
import M1.C0127a;
import M1.C0148k0;
import M1.C0171w0;
import M1.r;
import O1.c;
import O1.m;
import P1.F;
import Q1.a;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

public final class Dl implements m, C0899af {

    /* renamed from: r  reason: collision with root package name */
    public final Context f9355r;

    /* renamed from: s  reason: collision with root package name */
    public final a f9356s;

    /* renamed from: t  reason: collision with root package name */
    public Cl f9357t;

    /* renamed from: u  reason: collision with root package name */
    public C0767Ke f9358u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f9359v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f9360w;

    /* renamed from: x  reason: collision with root package name */
    public long f9361x;

    /* renamed from: y  reason: collision with root package name */
    public C0148k0 f9362y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f9363z;

    public Dl(Context context, a aVar) {
        this.f9355r = context;
        this.f9356s = aVar;
    }

    public final void F3() {
    }

    public final void L1() {
    }

    public final synchronized void R(int i6) {
        this.f9358u.destroy();
        if (!this.f9363z) {
            F.m("Inspector closed.");
            C0148k0 k0Var = this.f9362y;
            if (k0Var != null) {
                try {
                    k0Var.v3((C0171w0) null);
                } catch (RemoteException unused) {
                }
            }
        }
        this.f9360w = false;
        this.f9359v = false;
        this.f9361x = 0;
        this.f9363z = false;
        this.f9362y = null;
    }

    public final synchronized void a(C0148k0 k0Var, C1896x9 x9Var, C1457n9 n9Var, C1896x9 x9Var2) {
        C0148k0 k0Var2 = k0Var;
        synchronized (this) {
            if (c(k0Var)) {
                try {
                    L1.m mVar = L1.m.f2706B;
                    C1509oa oaVar = mVar.f2711d;
                    C0767Ke f6 = C1509oa.f((j) null, this.f9356s, this.f9355r, new C0920b(0, 0, 0), (T4) null, new C1937y6(), (W7) null, (Yk) null, (Em) null, (C1700sq) null, (C1788uq) null, (Eq) null, (C1747tt) null, "", false, false);
                    this.f9358u = f6;
                    C0865Ye I = f6.I();
                    if (I == null) {
                        Q1.j.i("Failed to obtain a web view for the ad inspector");
                        try {
                            mVar.f2714g.h("InspectorUi.openInspector 2", new NullPointerException("Failed to obtain a web view for the ad inspector"));
                            k0Var2.v3(I7.K(17, "Failed to obtain a web view for the ad inspector", (C0171w0) null));
                        } catch (RemoteException e4) {
                            L1.m.f2706B.f2714g.h("InspectorUi.openInspector 3", e4);
                        }
                    } else {
                        this.f9362y = k0Var2;
                        I.k((C0127a) null, (C1501o9) null, (m) null, (C1545p9) null, (c) null, false, (C1940y9) null, (L1.a) null, (X4) null, (C0849Wc) null, (C2004zm) null, (Qr) null, (Yk) null, x9Var, (Ci) null, new C1457n9(5, this.f9355r), n9Var, x9Var2, (C0852Wf) null);
                        I.f12918x = this;
                        this.f9358u.loadUrl((String) r.f3035d.f3038c.a(H7.H8));
                        B.j(this.f9355r, new AdOverlayInfoParcel(this, this.f9358u, this.f9356s), true, (Yk) null);
                        mVar.j.getClass();
                        this.f9361x = System.currentTimeMillis();
                    }
                } catch (C0802Pe e6) {
                    Q1.j.j("Failed to obtain a web view for the ad inspector", e6);
                    try {
                        L1.m.f2706B.f2714g.h("InspectorUi.openInspector 0", e6);
                        k0Var2.v3(I7.K(17, "Failed to obtain a web view for the ad inspector", (C0171w0) null));
                    } catch (RemoteException e7) {
                        L1.m.f2706B.f2714g.h("InspectorUi.openInspector 1", e7);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void b(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f9359v     // Catch:{ all -> 0x0018 }
            if (r0 == 0) goto L_0x001a
            boolean r0 = r3.f9360w     // Catch:{ all -> 0x0018 }
            if (r0 != 0) goto L_0x000a
            goto L_0x001a
        L_0x000a:
            com.google.android.gms.internal.ads.Cd r0 = com.google.android.gms.internal.ads.C0724Ed.f9486f     // Catch:{ all -> 0x0018 }
            com.google.android.gms.internal.ads.pw r1 = new com.google.android.gms.internal.ads.pw     // Catch:{ all -> 0x0018 }
            r2 = 26
            r1.<init>(r2, r3, r4)     // Catch:{ all -> 0x0018 }
            r0.execute(r1)     // Catch:{ all -> 0x0018 }
            monitor-exit(r3)
            return
        L_0x0018:
            r4 = move-exception
            goto L_0x001c
        L_0x001a:
            monitor-exit(r3)
            return
        L_0x001c:
            monitor-exit(r3)     // Catch:{ all -> 0x0018 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.Dl.b(java.lang.String):void");
    }

    public final synchronized boolean c(C0148k0 k0Var) {
        D7 d7 = H7.G8;
        r rVar = r.f3035d;
        if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            Q1.j.i("Ad inspector had an internal error.");
            try {
                k0Var.v3(I7.K(16, (String) null, (C0171w0) null));
            } catch (RemoteException unused) {
            }
        } else if (this.f9357t == null) {
            Q1.j.i("Ad inspector had an internal error.");
            try {
                L1.m.f2706B.f2714g.h("InspectorUi.shouldOpenUi", new NullPointerException("InspectorManager null"));
                k0Var.v3(I7.K(16, (String) null, (C0171w0) null));
            } catch (RemoteException unused2) {
            }
        } else {
            if (!this.f9359v && !this.f9360w) {
                L1.m.f2706B.j.getClass();
                if (System.currentTimeMillis() >= this.f9361x + ((long) ((Integer) rVar.f3038c.a(H7.J8)).intValue())) {
                    return true;
                }
            }
            Q1.j.i("Ad inspector cannot be opened because it is already open.");
            try {
                k0Var.v3(I7.K(19, (String) null, (C0171w0) null));
            } catch (RemoteException unused3) {
            }
        }
        return false;
        return false;
        return false;
    }

    public final void j2() {
    }

    public final synchronized void m(String str, int i6, String str2, boolean z3) {
        if (z3) {
            F.m("Ad inspector loaded.");
            this.f9359v = true;
            b("");
            return;
        }
        Q1.j.i("Ad inspector failed to load.");
        try {
            C1907xd xdVar = L1.m.f2706B.f2714g;
            xdVar.h("InspectorUi.onAdWebViewFinishedLoading 0", new Exception("Failed to load UI. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
            C0148k0 k0Var = this.f9362y;
            if (k0Var != null) {
                k0Var.v3(I7.K(17, (String) null, (C0171w0) null));
            }
        } catch (RemoteException e4) {
            L1.m.f2706B.f2714g.h("InspectorUi.onAdWebViewFinishedLoading 1", e4);
        }
        this.f9363z = true;
        this.f9358u.destroy();
    }

    public final synchronized void p3() {
        this.f9360w = true;
        b("");
    }

    public final void q1() {
    }
}

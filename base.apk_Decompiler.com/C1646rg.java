package com.google.android.gms.internal.ads;

import M1.C0156o0;
import M1.C0165t0;
import M1.K;
import M1.r;
import Q1.j;
import android.app.Activity;
import android.os.RemoteException;
import i2.y;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.rg  reason: case insensitive filesystem */
public final class C1646rg extends E5 implements C1148g6 {

    /* renamed from: r  reason: collision with root package name */
    public final C1603qg f16258r;

    /* renamed from: s  reason: collision with root package name */
    public final K f16259s;

    /* renamed from: t  reason: collision with root package name */
    public final Lp f16260t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f16261u = ((Boolean) r.f3035d.f3038c.a(H7.f9894L0)).booleanValue();

    /* renamed from: v  reason: collision with root package name */
    public final Yk f16262v;

    public C1646rg(C1603qg qgVar, K k5, Lp lp, Yk yk) {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
        this.f16258r = qgVar;
        this.f16259s = k5;
        this.f16260t = lp;
        this.f16262v = yk;
    }

    public final void J2(C0156o0 o0Var) {
        y.d("setOnPaidEventListener must be called on the main UI thread.");
        Lp lp = this.f16260t;
        if (lp != null) {
            try {
                if (!o0Var.c()) {
                    this.f16262v.b();
                }
            } catch (RemoteException e4) {
                j.e("Error in making CSI ping for reporting paid event callback", e4);
            }
            lp.f10738x.set(o0Var);
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [android.os.IInterface] */
    /* JADX WARNING: type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.D5] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b4(int r5, android.os.Parcel r6, android.os.Parcel r7) {
        /*
            r4 = this;
            switch(r5) {
                case 2: goto L_0x0071;
                case 3: goto L_0x005e;
                case 4: goto L_0x002f;
                case 5: goto L_0x0024;
                case 6: goto L_0x0017;
                case 7: goto L_0x0005;
                default: goto L_0x0003;
            }
        L_0x0003:
            r5 = 0
            return r5
        L_0x0005:
            android.os.IBinder r5 = r6.readStrongBinder()
            M1.o0 r5 = M1.U0.c4(r5)
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.J2(r5)
            r7.writeNoException()
            goto L_0x0079
        L_0x0017:
            boolean r5 = com.google.android.gms.internal.ads.F5.f(r6)
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.f16261u = r5
            r7.writeNoException()
            goto L_0x0079
        L_0x0024:
            M1.t0 r5 = r4.c()
            r7.writeNoException()
            com.google.android.gms.internal.ads.F5.e(r7, r5)
            goto L_0x0079
        L_0x002f:
            android.os.IBinder r5 = r6.readStrongBinder()
            p2.a r5 = p2.C2574b.L1(r5)
            android.os.IBinder r0 = r6.readStrongBinder()
            if (r0 != 0) goto L_0x003f
            r0 = 0
            goto L_0x0054
        L_0x003f:
            java.lang.String r1 = "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback"
            android.os.IInterface r2 = r0.queryLocalInterface(r1)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.C1366l6
            if (r3 == 0) goto L_0x004d
            r0 = r2
            com.google.android.gms.internal.ads.l6 r0 = (com.google.android.gms.internal.ads.C1366l6) r0
            goto L_0x0054
        L_0x004d:
            com.google.android.gms.internal.ads.k6 r2 = new com.google.android.gms.internal.ads.k6
            r3 = 0
            r2.<init>(r0, r1, r3)
            r0 = r2
        L_0x0054:
            com.google.android.gms.internal.ads.F5.b(r6)
            r4.k3(r5, r0)
            r7.writeNoException()
            goto L_0x0079
        L_0x005e:
            android.os.IBinder r5 = r6.readStrongBinder()
            if (r5 != 0) goto L_0x0065
            goto L_0x006a
        L_0x0065:
            java.lang.String r0 = "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback"
            r5.queryLocalInterface(r0)
        L_0x006a:
            com.google.android.gms.internal.ads.F5.b(r6)
            r7.writeNoException()
            goto L_0x0079
        L_0x0071:
            r7.writeNoException()
            M1.K r5 = r4.f16259s
            com.google.android.gms.internal.ads.F5.e(r7, r5)
        L_0x0079:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1646rg.b4(int, android.os.Parcel, android.os.Parcel):boolean");
    }

    public final C0165t0 c() {
        if (!((Boolean) r.f3035d.f3038c.a(H7.v6)).booleanValue()) {
            return null;
        }
        return this.f16258r.f10699f;
    }

    public final void f0(boolean z3) {
        this.f16261u = z3;
    }

    public final void k3(C2573a aVar, C1366l6 l6Var) {
        try {
            this.f16260t.f10735u.set(l6Var);
            this.f16258r.c((Activity) C2574b.j2(aVar), this.f16261u);
        } catch (RemoteException e4) {
            j.k("#007 Could not call remote method.", e4);
        }
    }
}

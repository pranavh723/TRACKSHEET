package com.google.android.gms.internal.ads;

import C3.f;
import M1.r;
import android.content.Context;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.ads.vk  reason: case insensitive filesystem */
public final class C1826vk extends C0776Lg {
    public final Context j;

    /* renamed from: k  reason: collision with root package name */
    public final WeakReference f17258k;

    /* renamed from: l  reason: collision with root package name */
    public final Ri f17259l;

    /* renamed from: m  reason: collision with root package name */
    public final C1394lr f17260m;

    /* renamed from: n  reason: collision with root package name */
    public final Ah f17261n;

    /* renamed from: o  reason: collision with root package name */
    public final Oh f17262o;

    /* renamed from: p  reason: collision with root package name */
    public final C0832Tg f17263p;

    /* renamed from: q  reason: collision with root package name */
    public final C0814Rc f17264q;

    /* renamed from: r  reason: collision with root package name */
    public final Ks f17265r;

    /* renamed from: s  reason: collision with root package name */
    public final Aq f17266s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f17267t = false;

    public C1826vk(f fVar, Context context, C0767Ke ke, Ri ri, C1394lr lrVar, Ah ah, Oh oh, C0832Tg tg, C1700sq sqVar, Ks ks, Aq aq) {
        super(fVar);
        String str;
        int i6;
        this.j = context;
        this.f17259l = ri;
        this.f17258k = new WeakReference(ke);
        this.f17260m = lrVar;
        this.f17261n = ah;
        this.f17262o = oh;
        this.f17263p = tg;
        this.f17265r = ks;
        C0695Ac ac = sqVar.f16615l;
        if (ac != null) {
            str = ac.f8765r;
        } else {
            str = "";
        }
        if (ac != null) {
            i6 = ac.f8766s;
        } else {
            i6 = 1;
        }
        this.f17264q = new C0814Rc(str, i6);
        this.f17266s = aq;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.content.Context} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: android.app.Activity} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: android.app.Activity} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.app.Activity r5, boolean r6) {
        /*
            r4 = this;
            com.google.android.gms.internal.ads.D7 r0 = com.google.android.gms.internal.ads.H7.f9863G0
            M1.r r1 = M1.r.f3035d
            com.google.android.gms.internal.ads.F7 r2 = r1.f3038c
            java.lang.Object r0 = r2.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            android.content.Context r2 = r4.j
            com.google.android.gms.internal.ads.Ah r3 = r4.f17261n
            if (r0 == 0) goto L_0x0048
            L1.m r0 = L1.m.f2706B
            P1.K r0 = r0.f2710c
            boolean r0 = P1.K.f(r2)
            if (r0 == 0) goto L_0x0048
            java.lang.String r5 = "Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies"
            Q1.j.i(r5)
            r3.r()
            com.google.android.gms.internal.ads.D7 r5 = com.google.android.gms.internal.ads.H7.f9870H0
            com.google.android.gms.internal.ads.F7 r6 = r1.f3038c
            java.lang.Object r5 = r6.a(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0047
            com.google.android.gms.internal.ads.yq r5 = r4.f10694a
            com.google.android.gms.internal.ads.cd r5 = r5.f17901b
            java.lang.Object r5 = r5.f13672t
            com.google.android.gms.internal.ads.uq r5 = (com.google.android.gms.internal.ads.C1788uq) r5
            java.lang.String r5 = r5.f17077b
            com.google.android.gms.internal.ads.Ks r6 = r4.f17265r
            r6.a(r5)
        L_0x0047:
            return
        L_0x0048:
            boolean r0 = r4.f17267t
            if (r0 == 0) goto L_0x005c
            java.lang.String r5 = "The rewarded ad have been showed."
            Q1.j.i(r5)
            r5 = 10
            r6 = 0
            M1.w0 r5 = com.google.android.gms.internal.ads.I7.K(r5, r6, r6)
            r3.j(r5)
            return
        L_0x005c:
            r0 = 1
            r4.f17267t = r0
            com.google.android.gms.internal.ads.Gh r0 = new com.google.android.gms.internal.ads.Gh
            r1 = 21
            r0.<init>(r1)
            com.google.android.gms.internal.ads.lr r1 = r4.f17260m
            r1.l1(r0)
            if (r5 != 0) goto L_0x006e
            r5 = r2
        L_0x006e:
            com.google.android.gms.internal.ads.Ri r0 = r4.f17259l     // Catch:{ Qi -> 0x007e }
            r0.C(r6, r5, r3)     // Catch:{ Qi -> 0x007e }
            com.google.android.gms.internal.ads.Gh r5 = new com.google.android.gms.internal.ads.Gh     // Catch:{ Qi -> 0x007e }
            r6 = 22
            r5.<init>(r6)     // Catch:{ Qi -> 0x007e }
            r1.l1(r5)     // Catch:{ Qi -> 0x007e }
            return
        L_0x007e:
            r5 = move-exception
            r3.c0(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1826vk.b(android.app.Activity, boolean):void");
    }

    public final void finalize() {
        try {
            C0767Ke ke = (C0767Ke) this.f17258k.get();
            if (((Boolean) r.f3035d.f3038c.a(H7.t6)).booleanValue()) {
                if (!this.f17267t && ke != null) {
                    C0724Ed.f9486f.execute(new C0713Cg(ke, 4));
                }
            } else if (ke != null) {
                ke.destroy();
            }
        } finally {
            super.finalize();
        }
    }
}

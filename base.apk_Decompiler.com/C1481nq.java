package com.google.android.gms.internal.ads;

import L1.m;
import M1.C0152m0;
import M1.C0156o0;
import M1.C0165t0;
import M1.C0171w0;
import M1.b1;
import M1.r;
import P1.K;
import Q1.a;
import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import i2.y;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.nq  reason: case insensitive filesystem */
public final class C1481nq extends C0723Ec {

    /* renamed from: A  reason: collision with root package name */
    public C1826vk f15451A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f15452B = ((Boolean) r.f3035d.f3038c.a(H7.f9875I0)).booleanValue();

    /* renamed from: s  reason: collision with root package name */
    public final C1349kq f15453s;

    /* renamed from: t  reason: collision with root package name */
    public final C1175gq f15454t;

    /* renamed from: u  reason: collision with root package name */
    public final String f15455u;

    /* renamed from: v  reason: collision with root package name */
    public final C2008zq f15456v;

    /* renamed from: w  reason: collision with root package name */
    public final Context f15457w;

    /* renamed from: x  reason: collision with root package name */
    public final a f15458x;

    /* renamed from: y  reason: collision with root package name */
    public final T4 f15459y;

    /* renamed from: z  reason: collision with root package name */
    public final Yk f15460z;

    public C1481nq(String str, C1349kq kqVar, Context context, C1175gq gqVar, C2008zq zqVar, a aVar, T4 t4, Yk yk) {
        this.f15455u = str;
        this.f15453s = kqVar;
        this.f15454t = gqVar;
        this.f15456v = zqVar;
        this.f15457w = context;
        this.f15458x = aVar;
        this.f15459y = t4;
        this.f15460z = yk;
    }

    public final synchronized void D1(C0807Qc qc) {
        y.d("#008 Must be called on the main UI thread.");
        C2008zq zqVar = this.f15456v;
        zqVar.f18082a = qc.f11499r;
        zqVar.f18083b = qc.f11500s;
    }

    public final synchronized void G0(boolean z3) {
        y.d("setImmersiveMode must be called on the main UI thread.");
        this.f15452B = z3;
    }

    public final void H1(C0751Ic ic) {
        y.d("#008 Must be called on the main UI thread.");
        this.f15454t.f14315u.set(ic);
    }

    public final synchronized void L2(C2573a aVar, boolean z3) {
        y.d("#008 Must be called on the main UI thread.");
        if (this.f15451A == null) {
            j.i("Rewarded can not be shown before loaded");
            this.f15454t.h(I7.K(9, (String) null, (C0171w0) null));
            return;
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.f9923P2)).booleanValue()) {
            this.f15459y.f11951b.d(new Throwable().getStackTrace());
        }
        this.f15451A.b((Activity) C2574b.j2(aVar), z3);
    }

    public final void M3(C0786Nc nc) {
        y.d("#008 Must be called on the main UI thread.");
        this.f15454t.f14317w.set(nc);
    }

    public final void R0(C0152m0 m0Var) {
        C1175gq gqVar = this.f15454t;
        if (m0Var == null) {
            gqVar.f14313s.set((Object) null);
            return;
        }
        gqVar.f14313s.set(new C1393lq(this, m0Var, 0));
    }

    public final synchronized void V3(b1 b1Var, C0779Mc mc) {
        c4(b1Var, mc, 2);
    }

    public final synchronized void X2(b1 b1Var, C0779Mc mc) {
        c4(b1Var, mc, 3);
    }

    public final boolean a() {
        y.d("#008 Must be called on the main UI thread.");
        C1826vk vkVar = this.f15451A;
        if (vkVar == null || vkVar.f17267t) {
            return false;
        }
        return true;
    }

    public final void a1(C0156o0 o0Var) {
        y.d("setOnPaidEventListener must be called on the main UI thread.");
        try {
            if (!o0Var.c()) {
                this.f15460z.b();
            }
        } catch (RemoteException e4) {
            j.e("Error in making CSI ping for reporting paid event callback", e4);
        }
        this.f15454t.f14319y.set(o0Var);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String b() {
        /*
            r1 = this;
            monitor-enter(r1)
            com.google.android.gms.internal.ads.vk r0 = r1.f15451A     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x000d
            com.google.android.gms.internal.ads.rh r0 = r0.f10699f     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = r0.f16264r     // Catch:{ all -> 0x0010 }
            monitor-exit(r1)
            return r0
        L_0x000d:
            monitor-exit(r1)
            r0 = 0
            return r0
        L_0x0010:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0010 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C1481nq.b():java.lang.String");
    }

    /* JADX WARNING: type inference failed for: r6v6, types: [java.lang.Object, com.google.android.gms.internal.ads.I7] */
    public final synchronized void c4(b1 b1Var, C0779Mc mc, int i6) {
        try {
            boolean z3 = false;
            if (!b1Var.f2948t.getBoolean("is_sdk_preload", false)) {
                if (((Boolean) C1194h8.f14391k.p()).booleanValue()) {
                    if (((Boolean) r.f3035d.f3038c.a(H7.Sa)).booleanValue()) {
                        z3 = true;
                    }
                }
                if (this.f15458x.f5013t < ((Integer) r.f3035d.f3038c.a(H7.Ta)).intValue() || !z3) {
                    y.d("#008 Must be called on the main UI thread.");
                }
            }
            this.f15454t.f14314t.set(mc);
            K k5 = m.f2706B.f2710c;
            if (K.g(this.f15457w)) {
                if (b1Var.f2938J == null) {
                    j.f("Failed to load the ad because app ID is missing.");
                    this.f15454t.O(I7.K(4, (String) null, (C0171w0) null));
                    return;
                }
            }
            if (this.f15451A == null) {
                ? obj = new Object();
                C1349kq kqVar = this.f15453s;
                kqVar.f14872h.f9027o.f1671s = i6;
                kqVar.a(b1Var, this.f15455u, obj, new C1437mq(0, (Object) this));
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final Bundle e() {
        Bundle bundle;
        y.d("#008 Must be called on the main UI thread.");
        C1826vk vkVar = this.f15451A;
        if (vkVar == null) {
            return new Bundle();
        }
        Oh oh = vkVar.f17262o;
        synchronized (oh) {
            bundle = new Bundle(oh.f11233t);
        }
        return bundle;
    }

    public final C0709Cc h() {
        y.d("#008 Must be called on the main UI thread.");
        C1826vk vkVar = this.f15451A;
        if (vkVar != null) {
            return vkVar.f17264q;
        }
        return null;
    }

    public final synchronized void h2(C2573a aVar) {
        L2(aVar, this.f15452B);
    }

    public final C0165t0 j() {
        C1826vk vkVar;
        if (((Boolean) r.f3035d.f3038c.a(H7.v6)).booleanValue() && (vkVar = this.f15451A) != null) {
            return vkVar.f10699f;
        }
        return null;
    }
}

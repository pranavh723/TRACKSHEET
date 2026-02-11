package com.google.android.gms.internal.ads;

import B2.B;
import L1.f;
import L1.m;
import M1.h1;
import Q1.a;
import Q1.j;
import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

public final class Ym implements Ri {

    /* renamed from: r  reason: collision with root package name */
    public final a f12938r;

    /* renamed from: s  reason: collision with root package name */
    public final C0731Fd f12939s;

    /* renamed from: t  reason: collision with root package name */
    public final C1700sq f12940t;

    /* renamed from: u  reason: collision with root package name */
    public final C0767Ke f12941u;

    /* renamed from: v  reason: collision with root package name */
    public final Dq f12942v;

    /* renamed from: w  reason: collision with root package name */
    public final C1940y9 f12943w;

    /* renamed from: x  reason: collision with root package name */
    public final boolean f12944x;

    /* renamed from: y  reason: collision with root package name */
    public final Em f12945y;

    /* renamed from: z  reason: collision with root package name */
    public final Yk f12946z;

    public Ym(a aVar, C0731Fd fd, C1700sq sqVar, C0767Ke ke, Dq dq, boolean z3, C1940y9 y9Var, Em em, Yk yk) {
        this.f12938r = aVar;
        this.f12939s = fd;
        this.f12940t = sqVar;
        this.f12941u = ke;
        this.f12942v = dq;
        this.f12944x = z3;
        this.f12943w = y9Var;
        this.f12945y = em;
        this.f12946z = yk;
    }

    public final void C(boolean z3, Context context, Ah ah) {
        boolean z6;
        boolean z7;
        float f6;
        Em em;
        C1602qf qfVar = (C1602qf) C7.H0(this.f12939s);
        C0767Ke ke = this.f12941u;
        ke.p0(true);
        C1940y9 y9Var = this.f12943w;
        boolean z8 = this.f12944x;
        if (z8) {
            z6 = y9Var.a(true);
        } else {
            z6 = true;
        }
        if (z8) {
            synchronized (y9Var) {
                z7 = y9Var.f17712b;
            }
        } else {
            z7 = false;
        }
        if (z8) {
            synchronized (y9Var) {
                f6 = y9Var.f17713c;
            }
        } else {
            f6 = 0.0f;
        }
        C1700sq sqVar = this.f12940t;
        f fVar = new f(z6, true, z7, f6, z3, sqVar.f16584O, false);
        if (ah != null) {
            ah.c();
        }
        B b6 = m.f2706B.f2709b;
        f fVar2 = fVar;
        Pi pi = (Pi) qfVar.f16119y.e();
        int i6 = sqVar.f16586Q;
        Dq dq = this.f12942v;
        if (i6 == -1) {
            h1 h1Var = dq.j;
            if (h1Var != null) {
                int i7 = h1Var.f3001r;
                if (i7 == 1) {
                    i6 = 7;
                } else if (i7 == 2) {
                    i6 = 6;
                }
            }
            j.d("Error setting app open orientation; no targeting orientation available.");
            i6 = sqVar.f16586Q;
        }
        int i8 = i6;
        String str = sqVar.f16573B;
        C1876wq wqVar = sqVar.f16628s;
        String str2 = wqVar.f17435b;
        if (sqVar.b()) {
            em = this.f12945y;
        } else {
            em = null;
        }
        Em em2 = em;
        B.j(context, new AdOverlayInfoParcel(pi, this.f12941u, i8, this.f12938r, str, fVar2, str2, wqVar.f17434a, dq.f9376f, ah, em2, ke.v()), true, this.f12946z);
    }
}

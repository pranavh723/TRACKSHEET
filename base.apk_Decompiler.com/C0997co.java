package com.google.android.gms.internal.ads;

import L1.m;
import M1.A;
import M1.C0156o0;
import M1.C0165t0;
import M1.C0166u;
import M1.C0172x;
import M1.C0173x0;
import M1.J;
import M1.Q;
import M1.U;
import M1.W;
import M1.Y0;
import M1.b1;
import M1.e1;
import M1.h1;
import M1.r;
import P1.K;
import Q1.j;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import i2.y;
import java.util.Collections;
import p2.C2573a;
import p2.C2574b;

/* renamed from: com.google.android.gms.internal.ads.co  reason: case insensitive filesystem */
public final class C0997co extends J {

    /* renamed from: r  reason: collision with root package name */
    public final Context f13725r;

    /* renamed from: s  reason: collision with root package name */
    public final C0172x f13726s;

    /* renamed from: t  reason: collision with root package name */
    public final Dq f13727t;

    /* renamed from: u  reason: collision with root package name */
    public final C1690sg f13728u;

    /* renamed from: v  reason: collision with root package name */
    public final FrameLayout f13729v;

    /* renamed from: w  reason: collision with root package name */
    public final Yk f13730w;

    public C0997co(Context context, C0172x xVar, Dq dq, C1690sg sgVar, Yk yk) {
        this.f13725r = context;
        this.f13726s = xVar;
        this.f13727t = dq;
        this.f13728u = sgVar;
        this.f13730w = yk;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.removeAllViews();
        K k5 = m.f2706B.f2710c;
        frameLayout.addView(sgVar.f16541k, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setMinimumHeight(f().f2970t);
        frameLayout.setMinimumWidth(f().f2973w);
        this.f13729v = frameLayout;
    }

    public final String B() {
        C1647rh rhVar = this.f13728u.f10699f;
        if (rhVar != null) {
            return rhVar.f16264r;
        }
        return null;
    }

    public final void D() {
        y.d("destroy must be called on the main UI thread.");
        Fh fh = this.f13728u.f10696c;
        fh.getClass();
        fh.l1(new G7((Context) null, 1));
    }

    public final void D0(C0172x xVar) {
        j.h("setAdListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    public final void M2(C1278j6 j6Var) {
    }

    public final void N1(U u6) {
        j.h("setCorrelationIdProvider is not supported in Ad Manager AdView returned by AdLoader.");
    }

    public final void O1() {
    }

    public final boolean P2() {
        C1690sg sgVar = this.f13728u;
        if (sgVar == null || !sgVar.f10695b.f16625q0) {
            return false;
        }
        return true;
    }

    public final void Q() {
        y.d("destroy must be called on the main UI thread.");
        Fh fh = this.f13728u.f10696c;
        fh.getClass();
        fh.l1(new B7((Context) null, false));
    }

    public final boolean S2(b1 b1Var) {
        j.h("loadAd is not supported for an Ad Manager AdView returned from AdLoader.");
        return false;
    }

    public final void W3(boolean z3) {
        j.h("setManualImpressionsEnabled is not supported in Ad Manager AdView returned by AdLoader.");
    }

    public final boolean a0() {
        return false;
    }

    public final void c2(Y0 y02) {
        j.h("setVideoOptions is not supported in Ad Manager AdView returned by AdLoader.");
    }

    public final C0172x d() {
        return this.f13726s;
    }

    public final e1 f() {
        y.d("getAdSize must be called on the main UI thread.");
        return I7.d(this.f13725r, Collections.singletonList(this.f13728u.c()));
    }

    public final void g0() {
        j.h("setAdMetadataListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    public final Bundle h() {
        j.h("getAdMetadata is not supported in Ad Manager AdView returned by AdLoader.");
        return new Bundle();
    }

    public final Q i() {
        return this.f13727t.f9383n;
    }

    public final void j0() {
        this.f13728u.f16546p.a();
    }

    public final void j3(C0156o0 o0Var) {
        if (((Boolean) r.f3035d.f3038c.a(H7.lb)).booleanValue()) {
            C1217ho hoVar = this.f13727t.f9373c;
            if (hoVar != null) {
                try {
                    if (!o0Var.c()) {
                        this.f13730w.b();
                    }
                } catch (RemoteException e4) {
                    j.e("Error in making CSI ping for reporting paid event callback", e4);
                }
                hoVar.f14443t.set(o0Var);
                return;
            }
            return;
        }
        j.h("setOnPaidEventListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    public final C0165t0 k() {
        return this.f13728u.f10699f;
    }

    public final C0173x0 l() {
        C1690sg sgVar = this.f13728u;
        sgVar.getClass();
        try {
            return sgVar.f16544n.a();
        } catch (Fq unused) {
            return null;
        }
    }

    public final C2573a n() {
        return new C2574b(this.f13729v);
    }

    public final void s0(C0166u uVar) {
        j.h("setAdClickListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    public final void s2(boolean z3) {
    }

    public final String t() {
        C1647rh rhVar = this.f13728u.f10699f;
        if (rhVar != null) {
            return rhVar.f16264r;
        }
        return null;
    }

    public final void t0(P7 p7) {
        j.h("setOnCustomRenderedAdLoadedListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    public final String v() {
        return this.f13727t.f9376f;
    }

    public final void w0(e1 e1Var) {
        FrameLayout frameLayout;
        C0767Ke ke;
        y.d("setAdSize must be called on the main UI thread.");
        C1690sg sgVar = this.f13728u;
        if (sgVar != null && (frameLayout = this.f13729v) != null && (ke = sgVar.f16542l) != null) {
            ke.S0(C0920b.a(e1Var));
            frameLayout.setMinimumHeight(e1Var.f2970t);
            frameLayout.setMinimumWidth(e1Var.f2973w);
            sgVar.f16549s = e1Var;
        }
    }

    public final void x() {
        y.d("destroy must be called on the main UI thread.");
        Fh fh = this.f13728u.f10696c;
        fh.getClass();
        fh.l1(new C1895x8((Context) null));
    }

    public final boolean y3() {
        return false;
    }

    public final void z1(Q q6) {
        C1217ho hoVar = this.f13727t.f9373c;
        if (hoVar != null) {
            hoVar.k(q6);
        }
    }

    public final void G() {
    }

    public final void S() {
    }

    public final void U() {
    }

    public final void b0() {
    }

    public final void i0() {
    }

    public final void O3(h1 h1Var) {
    }

    public final void b3(C2573a aVar) {
    }

    public final void q2(W w6) {
    }

    public final void u0(C1818vc vcVar) {
    }

    public final void A3(b1 b1Var, A a6) {
    }
}

package com.google.android.gms.internal.ads;

import A.j;
import L1.m;
import M1.C0153n;
import M1.r;
import N2.c;
import O1.d;
import O1.e;
import P1.G;
import P1.K;
import Q1.a;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.stoopidideas.attendex.R;
import i2.y;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Re  reason: case insensitive filesystem */
public final class C0816Re extends FrameLayout implements C0767Ke {

    /* renamed from: r  reason: collision with root package name */
    public final C0837Ue f11636r;

    /* renamed from: s  reason: collision with root package name */
    public final C0153n f11637s;

    /* renamed from: t  reason: collision with root package name */
    public final AtomicBoolean f11638t = new AtomicBoolean();

    public C0816Re(C0837Ue ue, Yk yk) {
        super(ue.getContext());
        this.f11636r = ue;
        this.f11637s = new C0153n(ue.f12246r.f13693c, this, this, yk);
        addView(ue);
    }

    public final void A() {
        C0837Ue ue = this.f11636r;
        if (ue != null) {
            ue.A();
        }
    }

    public final void A0(int i6) {
        this.f11636r.A0(i6);
    }

    public final void B() {
        this.f11636r.B();
    }

    public final boolean B0() {
        return this.f11636r.B0();
    }

    public final void C0() {
        this.f11636r.f12249s0 = true;
    }

    public final void D(boolean z3) {
        this.f11636r.D(z3);
    }

    public final C1700sq D0() {
        return this.f11636r.f12211A;
    }

    public final void F() {
        this.f11636r.F();
    }

    public final boolean F0() {
        return this.f11638t.get();
    }

    public final d G() {
        return this.f11636r.G();
    }

    public final String G0() {
        return this.f11636r.G0();
    }

    public final void H0(int i6) {
        this.f11636r.H0(i6);
    }

    public final C0865Ye I() {
        return this.f11636r.E;
    }

    public final void I0(String str, Sn sn) {
        this.f11636r.I0(str, sn);
    }

    public final void J(int i6, boolean z3, boolean z6) {
        this.f11636r.J(i6, z3, z6);
    }

    public final void J0(boolean z3) {
        this.f11636r.J0(z3);
    }

    public final void K(int i6) {
        this.f11636r.K(i6);
    }

    public final void K0(Lm lm) {
        this.f11636r.K0(lm);
    }

    public final View L() {
        return this;
    }

    public final void M0(String str, String str2) {
        this.f11636r.M0(str, str2);
    }

    public final void N(C0851We we) {
        this.f11636r.N(we);
    }

    public final void O0() {
        this.f11636r.O0();
    }

    public final C0920b P() {
        return this.f11636r.P();
    }

    public final void P0() {
        this.f11636r.P0();
    }

    public final boolean Q() {
        return this.f11636r.Q();
    }

    public final ArrayList Q0() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != this.f11636r) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    public final void R0(boolean z3) {
        this.f11636r.R0(z3);
    }

    public final C8 S() {
        return this.f11636r.S();
    }

    public final void S0(C0920b bVar) {
        this.f11636r.S0(bVar);
    }

    public final void T(boolean z3, int i6, String str, boolean z6, boolean z7) {
        this.f11636r.T(z3, i6, str, z6, z7);
    }

    public final void T0(String str, C1852w9 w9Var) {
        this.f11636r.T0(str, w9Var);
    }

    public final c U() {
        return this.f11636r.U();
    }

    public final void U0(String str, String str2) {
        this.f11636r.U0(str, str2);
    }

    public final void V(boolean z3) {
        this.f11636r.E.U = z3;
    }

    public final boolean V0() {
        return this.f11636r.V0();
    }

    public final Eq W() {
        return this.f11636r.f12250t;
    }

    public final Lm X() {
        return this.f11636r.X();
    }

    public final d Y() {
        return this.f11636r.Y();
    }

    public final void Z(d dVar) {
        this.f11636r.Z(dVar);
    }

    public final void a(String str, Map map) {
        this.f11636r.a(str, map);
    }

    public final void a0() {
        this.f11636r.a0();
    }

    public final Mm b0() {
        return this.f11636r.b0();
    }

    public final int c() {
        return this.f11636r.c();
    }

    public final boolean canGoBack() {
        return this.f11636r.canGoBack();
    }

    public final Activity d() {
        return this.f11636r.f12246r.f13691a;
    }

    public final T4 d0() {
        return this.f11636r.f12248s;
    }

    public final void destroy() {
        Lm X5;
        C0837Ue ue = this.f11636r;
        Mm b02 = ue.b0();
        if (b02 != null) {
            G g6 = K.f4520l;
            g6.post(new O4(18, (Object) b02));
            g6.postDelayed(new C0809Qe(ue, 0), (long) ((Integer) r.f3035d.f3038c.a(H7.f9989Z4)).intValue());
            return;
        }
        if (!((Boolean) r.f3035d.f3038c.a(H7.f10003b5)).booleanValue() || (X5 = ue.X()) == null) {
            ue.destroy();
        } else {
            K.f4520l.post(new C1575pw(14, this, X5));
        }
    }

    public final void e(String str) {
        this.f11636r.O(str);
    }

    public final void e0() {
        setBackgroundColor(0);
        this.f11636r.setBackgroundColor(0);
    }

    public final int f() {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9945S3)).booleanValue()) {
            return this.f11636r.getMeasuredHeight();
        }
        return getMeasuredHeight();
    }

    public final void f0(long j, boolean z3) {
        this.f11636r.f0(j, z3);
    }

    public final int g() {
        if (((Boolean) r.f3035d.f3038c.a(H7.f9945S3)).booleanValue()) {
            return this.f11636r.getMeasuredWidth();
        }
        return getMeasuredWidth();
    }

    public final Context g0() {
        return this.f11636r.f12246r.f13693c;
    }

    public final void goBack() {
        this.f11636r.goBack();
    }

    public final void h(String str, String str2) {
        this.f11636r.h("window.inspectorInfo", str2);
    }

    public final void h0(Context context) {
        this.f11636r.h0(context);
    }

    public final j i() {
        return this.f11636r.f12254x;
    }

    public final C1788uq i0() {
        return this.f11636r.f12212B;
    }

    public final void j(String str, JSONObject jSONObject) {
        this.f11636r.j(str, jSONObject);
    }

    public final void k(String str, JSONObject jSONObject) {
        this.f11636r.h(str, jSONObject.toString());
    }

    public final boolean k0() {
        return this.f11636r.k0();
    }

    public final Xi l() {
        return this.f11636r.f12236f0;
    }

    public final void l0(String str, C1852w9 w9Var) {
        this.f11636r.l0(str, w9Var);
    }

    public final void loadData(String str, String str2, String str3) {
        this.f11636r.loadData(str, "text/html", str3);
    }

    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.f11636r.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", (String) null);
    }

    public final void loadUrl(String str) {
        this.f11636r.loadUrl(str);
    }

    public final a m() {
        return this.f11636r.f12252v;
    }

    public final void m0(K5 k5) {
        this.f11636r.m0(k5);
    }

    public final C0153n n() {
        return this.f11637s;
    }

    public final C0851We o() {
        return this.f11636r.o();
    }

    public final void onAdClicked() {
        C0837Ue ue = this.f11636r;
        if (ue != null) {
            ue.onAdClicked();
        }
    }

    public final void onPause() {
        C0787Nd nd;
        C0153n nVar = this.f11637s;
        nVar.getClass();
        y.d("onPause must be called from the UI thread.");
        C0808Qd qd = (C0808Qd) nVar.f3026w;
        if (!(qd == null || (nd = qd.f11514x) == null)) {
            nd.s();
        }
        this.f11636r.onPause();
    }

    public final void onResume() {
        this.f11636r.onResume();
    }

    public final void p0(boolean z3) {
        this.f11636r.p0(z3);
    }

    public final WebView q() {
        return this.f11636r;
    }

    public final void q0(C1038dk dkVar) {
        this.f11636r.q0(dkVar);
    }

    public final void r() {
        this.f11636r.r();
    }

    public final boolean r0() {
        return this.f11636r.r0();
    }

    public final void s(C1700sq sqVar, C1788uq uqVar) {
        C0837Ue ue = this.f11636r;
        ue.f12211A = sqVar;
        ue.f12212B = uqVar;
    }

    public final void s0() {
        String str;
        Mm b02;
        Lm X5;
        TextView textView = new TextView(getContext());
        m mVar = m.f2706B;
        K k5 = mVar.f2710c;
        Resources b6 = mVar.f2714g.b();
        if (b6 != null) {
            str = b6.getString(R.string.s7);
        } else {
            str = "Test Ad";
        }
        textView.setText(str);
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        textView.setBackground(gradientDrawable);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
        D7 d7 = H7.f10003b5;
        r rVar = r.f3035d;
        boolean booleanValue = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
        C0837Ue ue = this.f11636r;
        if (!booleanValue || (X5 = ue.X()) == null) {
            if (((Boolean) rVar.f3038c.a(H7.f9996a5)).booleanValue() && (b02 = ue.b0()) != null && ((C1089es) b02.f10850b.f13627x) == C1089es.HTML) {
                Fi fi = mVar.f2729w;
                C1133fs fsVar = b02.f10849a;
                fi.getClass();
                Fi.u(new Fm(fsVar, textView, 0));
                return;
            }
            return;
        }
        synchronized (X5) {
            C0153n nVar = X5.f10721f;
            if (nVar != null) {
                mVar.f2729w.getClass();
                Fi.u(new Km(0, nVar, textView));
            }
        }
    }

    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f11636r.setOnClickListener(onClickListener);
    }

    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f11636r.setOnTouchListener(onTouchListener);
    }

    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f11636r.setWebChromeClient(webChromeClient);
    }

    public final void setWebViewClient(WebViewClient webViewClient) {
        this.f11636r.setWebViewClient(webViewClient);
    }

    public final void t() {
        C0153n nVar = this.f11637s;
        nVar.getClass();
        y.d("onDestroy must be called from the UI thread.");
        C0808Qd qd = (C0808Qd) nVar.f3026w;
        if (qd != null) {
            qd.f11512v.a();
            C0787Nd nd = qd.f11514x;
            if (nd != null) {
                nd.x();
            }
            qd.b();
            ((C0816Re) nVar.f3024u).removeView((C0808Qd) nVar.f3026w);
            nVar.f3026w = null;
        }
        this.f11636r.t();
    }

    public final void t0(e eVar, boolean z3, boolean z6, String str) {
        this.f11636r.t0(eVar, z3, z6, str);
    }

    public final void u() {
        C0837Ue ue = this.f11636r;
        if (ue != null) {
            ue.u();
        }
    }

    public final String v() {
        return this.f11636r.v();
    }

    public final void v0(Mm mm) {
        this.f11636r.v0(mm);
    }

    public final void w(int i6) {
        C0808Qd qd = (C0808Qd) this.f11637s.f3026w;
        if (qd != null) {
            if (((Boolean) r.f3035d.f3038c.a(H7.f9893L)).booleanValue()) {
                qd.f11509s.setBackgroundColor(i6);
                qd.f11510t.setBackgroundColor(i6);
            }
        }
    }

    public final void w0(String str, C1513oe oeVar) {
        this.f11636r.w0(str, oeVar);
    }

    public final void x(boolean z3) {
        this.f11636r.x(z3);
    }

    public final void x0(boolean z3, int i6, String str, String str2, boolean z6) {
        this.f11636r.x0(z3, i6, str, str2, z6);
    }

    public final C0927b6 y() {
        return this.f11636r.y();
    }

    public final void y0(d dVar) {
        this.f11636r.y0(dVar);
    }

    public final void z(C8 c8) {
        this.f11636r.z(c8);
    }

    public final void z0(C0927b6 b6Var) {
        this.f11636r.z0(b6Var);
    }
}

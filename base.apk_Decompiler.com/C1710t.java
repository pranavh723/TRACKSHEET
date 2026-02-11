package com.google.android.gms.internal.ads;

import B2.C0044k0;
import N0.h;
import Q1.m;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Pair;
import android.webkit.ValueCallback;
import android.webkit.WebView;

/* renamed from: com.google.android.gms.internal.ads.t  reason: case insensitive filesystem */
public final /* synthetic */ class C1710t implements Runnable {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f16670r;

    /* renamed from: s  reason: collision with root package name */
    public final Object f16671s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f16672t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f16673u;

    public C1710t(C0780Md md, String str, String str2) {
        this.f16670r = 3;
        this.f16671s = str;
        this.f16672t = str2;
        this.f16673u = md;
    }

    public final void run() {
        E3 e32;
        switch (this.f16670r) {
            case 0:
                int i6 = So.f11890a;
                AE ae = ((MD) ((C0841Vb) this.f16671s).f12406t).f10801r.I;
                C1813vE l5 = ae.l();
                ae.i(l5, 1017, new C1901xE(l5, (WG) this.f16672t, (C1944yD) this.f16673u));
                return;
            case 1:
                synchronized (((C3) this.f16671s).f9085v) {
                }
                C0044k0 k0Var = (C0044k0) this.f16672t;
                F3 f32 = (F3) k0Var.f1200v;
                if (f32 == null) {
                    ((C3) this.f16671s).e(k0Var.f1197s);
                } else {
                    C3 c32 = (C3) this.f16671s;
                    synchronized (c32.f9085v) {
                        e32 = c32.f9086w;
                    }
                    e32.f(f32);
                }
                if (((C0044k0) this.f16672t).f1198t) {
                    ((C3) this.f16671s).d("intermediate-response");
                } else {
                    ((C3) this.f16671s).f("done");
                }
                C1575pw pwVar = (C1575pw) this.f16673u;
                if (pwVar != null) {
                    pwVar.run();
                    return;
                }
                return;
            case 2:
                U5 u52 = (U5) this.f16671s;
                WebView webView = (WebView) this.f16672t;
                if (webView.getSettings().getJavaScriptEnabled()) {
                    try {
                        webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", u52);
                        return;
                    } catch (Throwable unused) {
                        u52.onReceiveValue("");
                        return;
                    }
                } else {
                    return;
                }
            case 3:
                C0808Qd qd = ((C0780Md) this.f16673u).f10822H;
                if (qd != null) {
                    qd.c("error", "what", (String) this.f16671s, "extra", (String) this.f16672t);
                    return;
                }
                return;
            case 4:
                C1710t.super.evaluateJavascript((String) this.f16672t, (ValueCallback) this.f16673u);
                return;
            case 5:
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_state", 1);
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f16671s;
                sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{(String) this.f16672t});
                C2004zm.f(sQLiteDatabase, (m) this.f16673u);
                return;
            case 6:
                Ht ht = (Ht) this.f16671s;
                String str = ht.f10226b;
                C2011zt ztVar = (C2011zt) this.f16672t;
                h hVar = (h) this.f16673u;
                try {
                    C0862Yb yb = ht.f10225a;
                    if (yb != null) {
                        C1967yt ytVar = (C1967yt) yb.f12871A;
                        if (ytVar != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("callerPackage", str);
                            Ht.b(ztVar.f18086a, new Et(6, bundle));
                            Ht.b(ztVar.f18087b, new Et(7, bundle));
                            Gt gt = new Gt(ht, hVar);
                            C1879wt wtVar = (C1879wt) ytVar;
                            Parcel R6 = wtVar.R();
                            F5.c(R6, bundle);
                            F5.e(R6, gt);
                            wtVar.p3(R6, 2);
                            return;
                        }
                        return;
                    }
                    throw null;
                } catch (RemoteException e4) {
                    Ht.f10223c.c(e4, "dismiss overlay display from: %s", str);
                    return;
                }
            case 7:
                Ht ht2 = (Ht) this.f16671s;
                String str2 = ht2.f10226b;
                Bt bt = (Bt) this.f16672t;
                h hVar2 = (h) this.f16673u;
                try {
                    C0862Yb yb2 = ht2.f10225a;
                    if (yb2 != null) {
                        C1967yt ytVar2 = (C1967yt) yb2.f12871A;
                        if (ytVar2 != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("callerPackage", str2);
                            bundle2.putBinder("windowToken", bt.f9044a);
                            Ht.b(bt.f9049f, new Et(8, bundle2));
                            bundle2.putInt("layoutGravity", bt.f9046c);
                            bundle2.putFloat("layoutVerticalMargin", bt.f9047d);
                            bundle2.putInt("displayMode", 0);
                            bundle2.putInt("triggerMode", 0);
                            bundle2.putInt("windowWidthPx", bt.f9048e);
                            Ht.b((String) null, new Et(1, bundle2));
                            Ht.b((String) null, new Et(2, bundle2));
                            Ht.b(bt.f9045b, new Et(3, bundle2));
                            Ht.b((String) null, new Et(4, bundle2));
                            bundle2.putBoolean("stableSessionToken", true);
                            Gt gt2 = new Gt(ht2, hVar2);
                            C1879wt wtVar2 = (C1879wt) ytVar2;
                            Parcel R7 = wtVar2.R();
                            R7.writeString(str2);
                            F5.c(R7, bundle2);
                            F5.e(R7, gt2);
                            wtVar2.p3(R7, 1);
                            return;
                        }
                        return;
                    }
                    throw null;
                } catch (RemoteException e6) {
                    Ht.f10223c.c(e6, "show overlay display from: %s", str2);
                    return;
                }
            case 8:
                AE ae2 = ((C0979cE) this.f16671s).f13645c;
                C0960bv f6 = ((Ju) this.f16672t).f();
                C1725tE tEVar = ae2.f8742g;
                tEVar.getClass();
                C1498o6 o6Var = ae2.f8739d;
                o6Var.getClass();
                o6Var.f15507s = Mu.p(f6);
                if (!f6.isEmpty()) {
                    o6Var.f15510v = (WF) f6.get(0);
                    WF wf = (WF) this.f16673u;
                    wf.getClass();
                    o6Var.f15511w = wf;
                }
                if (((WF) o6Var.f15509u) == null) {
                    o6Var.f15509u = C1498o6.u(tEVar, (Mu) o6Var.f15507s, (WF) o6Var.f15510v, (Q9) o6Var.f15506r);
                }
                o6Var.x(tEVar.j1());
                return;
            case 9:
                Pair pair = (Pair) this.f16672t;
                ((AE) ((C1200hE) this.f16671s).f14403b.f6514z).c(((Integer) pair.first).intValue(), (WF) pair.second, (TF) this.f16673u);
                return;
            default:
                int i7 = So.f11890a;
                AE ae3 = ((MD) ((C0956br) this.f16671s).f13569t).f10801r.I;
                C1813vE l6 = ae3.l();
                ae3.i(l6, 1009, new C1437mq(l6, (WG) this.f16672t, (C1944yD) this.f16673u));
                return;
        }
    }

    public /* synthetic */ C1710t(Object obj, Object obj2, Object obj3, int i6) {
        this.f16670r = i6;
        this.f16671s = obj;
        this.f16672t = obj2;
        this.f16673u = obj3;
    }

    public C1710t(V5 v52, R5 r52, WebView webView, boolean z3) {
        this.f16670r = 2;
        this.f16672t = webView;
        this.f16673u = v52;
        this.f16671s = new U5(this, r52, webView, z3);
    }
}

package com.google.android.gms.internal.ads;

import A.j;
import L1.m;
import M1.C0159q;
import P1.F;
import P1.K;
import Q1.a;
import Q1.e;
import android.content.Context;
import android.os.Looper;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.ha  reason: case insensitive filesystem */
public final class C1203ha implements C1028da, C1684sa {

    /* renamed from: r  reason: collision with root package name */
    public final C0767Ke f14405r;

    public C1203ha(Context context, a aVar) {
        C1509oa oaVar = m.f2706B.f2711d;
        a aVar2 = aVar;
        C0767Ke f6 = C1509oa.f((j) null, aVar2, context, new C0920b(0, 0, 0), (T4) null, new C1937y6(), (W7) null, (Yk) null, (Em) null, (C1700sq) null, (C1788uq) null, (Eq) null, (C1747tt) null, "", false, false);
        this.f14405r = f6;
        f6.L().setWillNotDraw(true);
    }

    public static final void t(Runnable runnable) {
        e eVar = C0159q.f3029f.f3030a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            F.m("runOnUiThread > the UI thread is the main thread, the runnable will be run now");
            runnable.run();
            return;
        }
        F.m("runOnUiThread > the UI thread is not the main thread, the runnable will be added to the message queue");
        if (!K.f4520l.post(runnable)) {
            Q1.j.i("runOnUiThread > the runnable could not be placed to the message queue");
        }
    }

    public final void a(String str, Map map) {
        try {
            j("openIntentAsync", C0159q.f3029f.f3030a.j((HashMap) map));
        } catch (JSONException unused) {
            Q1.j.i("Could not convert parameters to JSON.");
        }
    }

    public final void b(String str, C1852w9 w9Var) {
        this.f14405r.l0(str, new C1159ga(this, w9Var));
    }

    public final void e(String str) {
        F.m("invokeJavascript on adWebView from js");
        t(new C1071ea(this, str, 1));
    }

    public final void h(String str, String str2) {
        e(str + "(" + str2 + ");");
    }

    public final /* synthetic */ void j(String str, JSONObject jSONObject) {
        J7.D(this, jSONObject);
    }

    public final void k(String str, JSONObject jSONObject) {
        h(str, jSONObject.toString());
    }

    public final void p(String str, C1852w9 w9Var) {
        this.f14405r.I0(str, new Sn(7, w9Var));
    }

    public final void r() {
        this.f14405r.destroy();
    }
}

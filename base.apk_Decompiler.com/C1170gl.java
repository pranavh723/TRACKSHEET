package com.google.android.gms.internal.ads;

import G1.f;
import L1.m;
import M1.C0127a;
import M1.C0171w0;
import P1.F;
import Q1.j;
import android.content.Context;
import android.os.SystemClock;
import android.util.JsonWriter;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.gl  reason: case insensitive filesystem */
public final class C1170gl implements f, Yh, C0127a, C1779uh, Dh, Eh, Lh, C1911xh, C1482nr {

    /* renamed from: r  reason: collision with root package name */
    public final List f14295r;

    /* renamed from: s  reason: collision with root package name */
    public final C1082el f14296s;

    /* renamed from: t  reason: collision with root package name */
    public long f14297t;

    public C1170gl(C1082el elVar, C1558pf pfVar) {
        this.f14296s = elVar;
        this.f14295r = Collections.singletonList(pfVar);
    }

    public final void A(C1350kr krVar, String str) {
        C(C1394lr.class, "onTaskStarted", str);
    }

    public final void B(C1642rc rcVar, String str, String str2) {
        C(C1779uh.class, "onRewarded", rcVar, str, str2);
    }

    public final void C(Class cls, String str, Object... objArr) {
        String str2;
        String simpleName = cls.getSimpleName();
        List<Object> list = this.f14295r;
        String concat = "Event-".concat(simpleName);
        C1082el elVar = this.f14296s;
        elVar.getClass();
        if (((Boolean) C1368l8.f14984a.p()).booleanValue()) {
            elVar.f14035a.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                jsonWriter.beginObject();
                jsonWriter.name(Constants.TIMESTAMP).value(currentTimeMillis);
                jsonWriter.name("source").value(concat);
                jsonWriter.name("event").value(str);
                jsonWriter.name("components").beginArray();
                for (Object obj : list) {
                    jsonWriter.value(obj.toString());
                }
                jsonWriter.endArray();
                jsonWriter.name("params").beginArray();
                for (Object obj2 : objArr) {
                    if (obj2 != null) {
                        str2 = obj2.toString();
                    } else {
                        str2 = null;
                    }
                    jsonWriter.value(str2);
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
                jsonWriter.flush();
                jsonWriter.close();
            } catch (IOException e4) {
                j.g("unable to log", e4);
            }
            j.h("AD-DBG ".concat(String.valueOf(stringWriter.toString())));
        }
    }

    public final void E(C1964yq yqVar) {
    }

    public final void E0(C1423mc mcVar) {
        m.f2706B.j.getClass();
        this.f14297t = SystemClock.elapsedRealtime();
        C(Yh.class, "onAdRequest", new Object[0]);
    }

    public final void O(C0171w0 w0Var) {
        C(C1911xh.class, "onAdFailedToLoad", Integer.valueOf(w0Var.f3040r), w0Var.f3041s, w0Var.f3042t);
    }

    public final void a() {
        C(C1779uh.class, "onAdClosed", new Object[0]);
    }

    public final void b() {
        C(C1779uh.class, "onRewardedVideoCompleted", new Object[0]);
    }

    public final void c() {
        C(C1779uh.class, "onRewardedVideoStarted", new Object[0]);
    }

    public final void e(Context context) {
        C(Eh.class, "onDestroy", context);
    }

    public final void h(C1350kr krVar, String str) {
        C(C1394lr.class, "onTaskSucceeded", str);
    }

    public final void j(C1350kr krVar, String str, Throwable th) {
        C(C1394lr.class, "onTaskFailed", str, th.getClass().getSimpleName());
    }

    public final void j0() {
        m.f2706B.j.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f14297t;
        F.m("Ad Request Latency : " + elapsedRealtime);
        C(Lh.class, "onAdLoaded", new Object[0]);
    }

    public final void k(Context context) {
        C(Eh.class, "onResume", context);
    }

    public final void onAdClicked() {
        C(C0127a.class, "onAdClicked", new Object[0]);
    }

    public final void onAppEvent(String str, String str2) {
        C(f.class, "onAppEvent", str, str2);
    }

    public final void p() {
        C(C1779uh.class, "onAdOpened", new Object[0]);
    }

    public final void r() {
        C(C1779uh.class, "onAdLeftApplication", new Object[0]);
    }

    public final void t(Context context) {
        C(Eh.class, "onPause", context);
    }

    public final void u(String str) {
        C(C1394lr.class, "onTaskCreated", str);
    }

    public final void v() {
        C(Dh.class, "onAdImpression", new Object[0]);
    }
}

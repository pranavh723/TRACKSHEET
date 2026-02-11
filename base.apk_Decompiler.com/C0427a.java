package W1;

import B2.A0;
import B2.C0062q0;
import B2.D0;
import F1.C0116a;
import F1.h;
import F1.i;
import L1.m;
import M1.r;
import N2.b;
import P1.K;
import Q1.j;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.C0710Cd;
import com.google.android.gms.internal.ads.C0724Ed;
import com.google.android.gms.internal.ads.C0950bl;
import com.google.android.gms.internal.ads.C1500o8;
import com.google.android.gms.internal.ads.D7;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.H7;
import com.google.android.gms.internal.ads.Qr;
import com.google.android.gms.internal.ads.T4;
import com.google.android.gms.internal.measurement.E1;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: W1.a  reason: case insensitive filesystem */
public final class C0427a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f6269a;

    /* renamed from: b  reason: collision with root package name */
    public final WebView f6270b;

    /* renamed from: c  reason: collision with root package name */
    public final T4 f6271c;

    /* renamed from: d  reason: collision with root package name */
    public final Eq f6272d;

    /* renamed from: e  reason: collision with root package name */
    public final int f6273e;

    /* renamed from: f  reason: collision with root package name */
    public final C0950bl f6274f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f6275g;

    /* renamed from: h  reason: collision with root package name */
    public final C0710Cd f6276h = C0724Ed.f9486f;

    /* renamed from: i  reason: collision with root package name */
    public final Qr f6277i;
    public final D j;

    /* renamed from: k  reason: collision with root package name */
    public final z f6278k;

    /* renamed from: l  reason: collision with root package name */
    public final C f6279l;

    public C0427a(WebView webView, T4 t4, C0950bl blVar, Qr qr, Eq eq, D d6, z zVar, C c2) {
        this.f6270b = webView;
        Context context = webView.getContext();
        this.f6269a = context;
        this.f6271c = t4;
        this.f6274f = blVar;
        H7.a(context);
        D7 d7 = H7.o9;
        r rVar = r.f3035d;
        this.f6273e = ((Integer) rVar.f3038c.a(d7)).intValue();
        this.f6275g = ((Boolean) rVar.f3038c.a(H7.p9)).booleanValue();
        this.f6277i = qr;
        this.f6272d = eq;
        this.j = d6;
        this.f6278k = zVar;
        this.f6279l = c2;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        try {
            m mVar = m.f2706B;
            mVar.j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            String g6 = this.f6271c.f11951b.g(this.f6269a, str, this.f6270b);
            if (!this.f6275g) {
                return g6;
            }
            mVar.j.getClass();
            E1.W(this.f6274f, "csg", new Pair("clat", String.valueOf(System.currentTimeMillis() - currentTimeMillis)));
            return g6;
        } catch (RuntimeException e4) {
            j.g("Exception getting click signals. ", e4);
            m.f2706B.f2714g.h("TaggingLibraryJsInterface.getClickSignals", e4);
            return "";
        }
    }

    @JavascriptInterface
    public String getClickSignalsWithTimeout(String str, int i6) {
        if (i6 <= 0) {
            j.f("Invalid timeout for getting click signals. Timeout=" + i6);
            return "";
        }
        int min = Math.min(i6, this.f6273e);
        try {
            return (String) C0724Ed.f9481a.b(new A0(this, str)).get((long) min, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            j.g("Exception getting click signals with timeout. ", e4);
            m.f2706B.f2714g.h("TaggingLibraryJsInterface.getClickSignalsWithTimeout", e4);
            if (e4 instanceof TimeoutException) {
                return "17";
            }
            return "";
        }
    }

    @JavascriptInterface
    public String getQueryInfo() {
        K k5 = m.f2706B.f2710c;
        String uuid = UUID.randomUUID().toString();
        Bundle bundle = new Bundle();
        bundle.putString("query_info_type", "requester_type_6");
        w wVar = new w(0, this, uuid);
        if (((Boolean) C1500o8.f15515d.p()).booleanValue()) {
            this.j.b(this.f6270b, wVar);
            return uuid;
        }
        if (((Boolean) r.f3035d.f3038c.a(H7.r9)).booleanValue()) {
            this.f6276h.execute(new D0((Object) this, (Object) bundle, (Object) wVar, 19));
            return uuid;
        }
        l.o(this.f6269a, new i((h) new C0116a().a(bundle, AdMobAdapter.class)), wVar);
        return uuid;
    }

    @JavascriptInterface
    public String getViewSignals() {
        try {
            m mVar = m.f2706B;
            mVar.j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            String e4 = this.f6271c.f11951b.e(this.f6269a, this.f6270b, (Activity) null);
            if (!this.f6275g) {
                return e4;
            }
            mVar.j.getClass();
            E1.W(this.f6274f, "vsg", new Pair("vlat", String.valueOf(System.currentTimeMillis() - currentTimeMillis)));
            return e4;
        } catch (RuntimeException e6) {
            j.g("Exception getting view signals. ", e6);
            m.f2706B.f2714g.h("TaggingLibraryJsInterface.getViewSignals", e6);
            return "";
        }
    }

    @JavascriptInterface
    public String getViewSignalsWithTimeout(int i6) {
        if (i6 <= 0) {
            j.f("Invalid timeout for getting view signals. Timeout=" + i6);
            return "";
        }
        int min = Math.min(i6, this.f6273e);
        try {
            return (String) C0724Ed.f9481a.b(new C0062q0(4, this)).get((long) min, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e4) {
            j.g("Exception getting view signals with timeout. ", e4);
            m.f2706B.f2714g.h("TaggingLibraryJsInterface.getViewSignalsWithTimeout", e4);
            if (e4 instanceof TimeoutException) {
                return "17";
            }
            return "";
        }
    }

    @JavascriptInterface
    public void recordClick(String str) {
        if (((Boolean) r.f3035d.f3038c.a(H7.t9)).booleanValue() && !TextUtils.isEmpty(str)) {
            C0724Ed.f9481a.execute(new b(7, this, str));
        }
    }

    @JavascriptInterface
    public void reportTouchEvent(String str) {
        int i6;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i7 = jSONObject.getInt("x");
            int i8 = jSONObject.getInt("y");
            int i9 = jSONObject.getInt("duration_ms");
            float f6 = (float) jSONObject.getDouble("force");
            int i10 = jSONObject.getInt("type");
            if (i10 != 0) {
                i6 = 1;
                if (i10 != 1) {
                    i6 = 2;
                    if (i10 != 2) {
                        i6 = 3;
                        if (i10 != 3) {
                            i6 = -1;
                        }
                    }
                }
            } else {
                i6 = 0;
            }
            try {
                this.f6271c.f11951b.a(MotionEvent.obtain(0, (long) i9, i6, (float) i7, (float) i8, f6, 1.0f, 0, 1.0f, 1.0f, 0, 0));
            } catch (RuntimeException | JSONException e4) {
                e = e4;
                j.g("Failed to parse the touch string. ", e);
                m.f2706B.f2714g.h("TaggingLibraryJsInterface.reportTouchEvent", e);
            }
        } catch (RuntimeException | JSONException e6) {
            e = e6;
            j.g("Failed to parse the touch string. ", e);
            m.f2706B.f2714g.h("TaggingLibraryJsInterface.reportTouchEvent", e);
        }
    }
}

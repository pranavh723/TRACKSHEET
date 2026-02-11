package com.google.android.gms.internal.ads;

import A.j;
import M1.K0;
import M1.e1;
import N2.c;
import P1.t;
import P1.u;
import Q1.a;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class Tj {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11990a;

    /* renamed from: b  reason: collision with root package name */
    public final Nj f11991b;

    /* renamed from: c  reason: collision with root package name */
    public final T4 f11992c;

    /* renamed from: d  reason: collision with root package name */
    public final a f11993d;

    /* renamed from: e  reason: collision with root package name */
    public final j f11994e;

    /* renamed from: f  reason: collision with root package name */
    public final C1937y6 f11995f;

    /* renamed from: g  reason: collision with root package name */
    public final C1838vw f11996g;

    /* renamed from: h  reason: collision with root package name */
    public final D8 f11997h;

    /* renamed from: i  reason: collision with root package name */
    public final C0949bk f11998i;
    public final Dk j;

    /* renamed from: k  reason: collision with root package name */
    public final ScheduledExecutorService f11999k;

    /* renamed from: l  reason: collision with root package name */
    public final C1694sk f12000l;

    /* renamed from: m  reason: collision with root package name */
    public final Yk f12001m;

    /* renamed from: n  reason: collision with root package name */
    public final Qr f12002n;

    /* renamed from: o  reason: collision with root package name */
    public final C2004zm f12003o;

    /* renamed from: p  reason: collision with root package name */
    public final Em f12004p;

    /* renamed from: q  reason: collision with root package name */
    public final Eq f12005q;

    public Tj(Context context, Nj nj, T4 t4, a aVar, j jVar, C1937y6 y6Var, C1838vw vwVar, Dq dq, C0949bk bkVar, Dk dk, ScheduledExecutorService scheduledExecutorService, Yk yk, Qr qr, C2004zm zmVar, C1694sk skVar, Em em, Eq eq) {
        this.f11990a = context;
        this.f11991b = nj;
        this.f11992c = t4;
        this.f11993d = aVar;
        this.f11994e = jVar;
        this.f11995f = y6Var;
        this.f11996g = vwVar;
        this.f11997h = dq.f9379i;
        this.f11998i = bkVar;
        this.j = dk;
        this.f11999k = scheduledExecutorService;
        this.f12001m = yk;
        this.f12002n = qr;
        this.f12003o = zmVar;
        this.f12000l = skVar;
        this.f12004p = em;
        this.f12005q = eq;
    }

    public static Integer d(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final K0 e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString(Constants.REASON);
        String optString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
            return null;
        }
        return new K0(optString, optString2);
    }

    public final c a(JSONObject jSONObject, boolean z3) {
        if (jSONObject == null) {
            return C1662rw.f16339s;
        }
        String optString = jSONObject.optString("url");
        if (TextUtils.isEmpty(optString)) {
            return C1662rw.f16339s;
        }
        double optDouble = jSONObject.optDouble("scale", 1.0d);
        boolean optBoolean = jSONObject.optBoolean("is_transparent", true);
        int optInt = jSONObject.optInt("width", -1);
        int optInt2 = jSONObject.optInt("height", -1);
        if (z3) {
            return C7.t0(new B8((Drawable) null, Uri.parse(optString), optDouble, optInt, optInt2));
        }
        Nj nj = this.f11991b;
        nj.f11129a.getClass();
        C0731Fd fd = new C0731Fd();
        u.f4593a.a(new t(optString, fd));
        Xv C02 = C7.C0(C7.C0(fd, new Mj(nj, optDouble, optBoolean), nj.f11131c), new Pj(optString, optDouble, optInt, optInt2), this.f11996g);
        if (jSONObject.optBoolean("require")) {
            return C7.E0(C02, new M9(5, (Object) C02), C0724Ed.f9487g);
        }
        return C7.j0(C02, Exception.class, new C0789Nf(1), C0724Ed.f9487g);
    }

    public final c b(JSONArray jSONArray, boolean z3, boolean z6) {
        int i6;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return C7.t0(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        if (z6) {
            i6 = jSONArray.length();
        } else {
            i6 = 1;
        }
        for (int i7 = 0; i7 < i6; i7++) {
            arrayList.add(a(jSONArray.optJSONObject(i7), z3));
        }
        return C7.C0(new C1137fw(Mu.p(arrayList), true), new C1537p1(7), this.f11996g);
    }

    public final Wv c(JSONObject jSONObject, C1700sq sqVar, C1788uq uqVar) {
        e1 e1Var;
        String optString = jSONObject.optString("base_url");
        String optString2 = jSONObject.optString("html");
        int i6 = 0;
        int optInt = jSONObject.optInt("width", 0);
        int optInt2 = jSONObject.optInt("height", 0);
        if (optInt != 0) {
            i6 = optInt;
        } else if (optInt2 == 0) {
            e1Var = e1.c();
            C0949bk bkVar = this.f11998i;
            bkVar.getClass();
            Wv E02 = C7.E0(C1662rw.f16339s, new Sj(bkVar, e1Var, sqVar, uqVar, optString, optString2, 1), bkVar.f13538b);
            return C7.E0(E02, new Qj(E02, 0), C0724Ed.f9487g);
        }
        e1Var = new e1(this.f11990a, new F1.j(i6, optInt2));
        C0949bk bkVar2 = this.f11998i;
        bkVar2.getClass();
        Wv E022 = C7.E0(C1662rw.f16339s, new Sj(bkVar2, e1Var, sqVar, uqVar, optString, optString2, 1), bkVar2.f13538b);
        return C7.E0(E022, new Qj(E022, 0), C0724Ed.f9487g);
    }
}

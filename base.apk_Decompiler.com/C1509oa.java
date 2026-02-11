package com.google.android.gms.internal.ads;

import A.j;
import M1.C0127a;
import M1.C0171w0;
import P1.F;
import Q1.a;
import S1.b;
import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import io.flutter.Build;
import java.io.ByteArrayInputStream;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.oa  reason: case insensitive filesystem */
public final class C1509oa implements C0745Hd, C1772ua, C1816va, b, U1.b, C0869Zb, C0738Gd, L, C1531ow, C1385li {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15544r;

    public /* synthetic */ C1509oa(int i6) {
        this.f15544r = i6;
    }

    public static final C0767Ke f(j jVar, a aVar, Context context, C0920b bVar, T4 t4, C1937y6 y6Var, W7 w7, Yk yk, Em em, C1700sq sqVar, C1788uq uqVar, Eq eq, C1747tt ttVar, String str, boolean z3, boolean z6) {
        StrictMode.ThreadPolicy threadPolicy;
        H7.a(context);
        try {
            C0795Oe oe = new C0795Oe(jVar, aVar, context, bVar, t4, y6Var, w7, yk, em, sqVar, uqVar, eq, ttVar, str, z3, z6);
            threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            Object a6 = oe.a();
            StrictMode.setThreadPolicy(threadPolicy);
            return (C0767Ke) a6;
        } catch (Throwable th) {
            throw new Exception("Webview initialization failed.", th);
        }
    }

    public static final void g(String str, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList(optJSONArray.length());
            for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                arrayList.add(optJSONArray.getString(i6));
            }
            Collections.unmodifiableList(arrayList);
        }
    }

    public Object d(JSONObject jSONObject) {
        switch (this.f15544r) {
            case 2:
                return new ByteArrayInputStream(jSONObject.toString().getBytes(C1860wa.f17354a));
            default:
                return jSONObject;
        }
    }

    public I[] e(Uri uri, Map map) {
        switch (this.f15544r) {
            case 19:
                AtomicInteger atomicInteger = C0697Ae.f8767L;
                return new I[]{new C1800v1(), new C0922b1()};
            default:
                AtomicInteger atomicInteger2 = C0697Ae.f8767L;
                return new I[]{new C1800v1(), new C0922b1(), new C1668s1(Q1.f11464e, 32, C0960bv.f13573v)};
        }
    }

    public void k(Object obj) {
        switch (this.f15544r) {
            case 0:
                F.m("Ending javascript session.");
                C1728ta taVar = (C1728ta) ((C1684sa) obj);
                HashSet hashSet = taVar.f16716s;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    AbstractMap.SimpleEntry simpleEntry = (AbstractMap.SimpleEntry) it.next();
                    F.m("Unregistering eventhandler: ".concat(String.valueOf(((C1852w9) simpleEntry.getValue()).toString())));
                    taVar.f16715r.p((String) simpleEntry.getKey(), (C1852w9) simpleEntry.getValue());
                }
                hashSet.clear();
                return;
            case 1:
                C0724Ed.f9486f.execute(new C1289ja((C1203ha) obj, 2));
                return;
            case 24:
                ((C0127a) obj).onAdClicked();
                return;
            case Build.API_LEVELS.API_25 /*25*/:
                ((C1955yh) obj).r();
                return;
            case Build.API_LEVELS.API_26 /*26*/:
                ((Bh) obj).h(I7.K(11, (String) null, (C0171w0) null));
                return;
            case Build.API_LEVELS.API_27 /*27*/:
                ((Dh) obj).v();
                return;
            case Build.API_LEVELS.API_28 /*28*/:
                ((C1779uh) obj).a();
                return;
            default:
                ((C1779uh) obj).r();
                return;
        }
    }

    public void a() {
    }

    public void t(Throwable th) {
    }

    public void b(String str, Throwable th) {
    }

    public void c(Throwable th, String str, float f6) {
    }
}

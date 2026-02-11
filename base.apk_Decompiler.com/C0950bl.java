package com.google.android.gms.internal.ads;

import J2.d;
import M1.r;
import P1.F;
import P1.K;
import Q1.j;
import Q1.m;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.M1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import s2.e;

/* renamed from: com.google.android.gms.internal.ads.bl  reason: case insensitive filesystem */
public final class C0950bl {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f13545a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f13546b;

    /* renamed from: c  reason: collision with root package name */
    public final C1838vw f13547c;

    /* renamed from: d  reason: collision with root package name */
    public final m f13548d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f13549e;

    /* renamed from: f  reason: collision with root package name */
    public final d f13550f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f13551g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f13552h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicBoolean f13553i = new AtomicBoolean();
    public final AtomicReference j = new AtomicReference(new Bundle());

    public C0950bl(C1838vw vwVar, m mVar, e eVar, d dVar, Context context) {
        String str;
        String str2 = (String) C1554pb.f15805n.p();
        HashMap hashMap = new HashMap();
        this.f13545a = hashMap;
        this.f13547c = vwVar;
        this.f13548d = mVar;
        D7 d7 = H7.f9986Z1;
        r rVar = r.f3035d;
        this.f13549e = ((Boolean) rVar.f3038c.a(d7)).booleanValue();
        this.f13550f = dVar;
        D7 d72 = H7.f10013d2;
        F7 f7 = rVar.f3038c;
        this.f13551g = ((Boolean) f7.a(d72)).booleanValue();
        this.f13552h = ((Boolean) f7.a(H7.G6)).booleanValue();
        this.f13546b = context;
        hashMap.put("s", "gmob_sdk");
        hashMap.put("v", "3");
        hashMap.put("os", Build.VERSION.RELEASE);
        hashMap.put("api_v", Build.VERSION.SDK);
        L1.m mVar2 = L1.m.f2706B;
        K k5 = mVar2.f2710c;
        hashMap.put("device", K.H());
        hashMap.put("app", (String) eVar.f21361t);
        Context context2 = (Context) eVar.f21360s;
        String str3 = "1";
        if (true != K.e(context2)) {
            str = "0";
        } else {
            str = str3;
        }
        hashMap.put("is_lite_sdk", str);
        ArrayList r6 = rVar.f3036a.r();
        boolean booleanValue = ((Boolean) f7.a(H7.B6)).booleanValue();
        C1907xd xdVar = mVar2.f2714g;
        if (booleanValue) {
            r6.addAll(xdVar.d().n().f17218i);
        }
        hashMap.put("e", TextUtils.join(",", r6));
        hashMap.put("sdkVersion", (String) eVar.f21362u);
        if (((Boolean) f7.a(H7.ab)).booleanValue()) {
            hashMap.put("is_bstar", true != K.c(context2) ? "0" : str3);
        }
        if (((Boolean) f7.a(H7.g9)).booleanValue() && ((Boolean) f7.a(H7.f10081o2)).booleanValue()) {
            String str4 = xdVar.f17594g;
            hashMap.put("plugin", str4 == null ? "" : str4);
        }
    }

    public final void a(Map map) {
        Bundle bundle;
        if (map == null || map.isEmpty()) {
            j.d("Empty or null paramMap.");
            return;
        }
        boolean andSet = this.f13553i.getAndSet(true);
        AtomicReference atomicReference = this.j;
        if (!andSet) {
            String str = (String) r.f3035d.f3038c.a(H7.ka);
            C1206hd hdVar = new C1206hd(1, this, str);
            if (TextUtils.isEmpty(str)) {
                bundle = Bundle.EMPTY;
            } else {
                Context context = this.f13546b;
                PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(hdVar);
                bundle = M1.r(context, str);
            }
            atomicReference.set(bundle);
        }
        Bundle bundle2 = (Bundle) atomicReference.get();
        for (String next : bundle2.keySet()) {
            map.put(next, String.valueOf(bundle2.get(next)));
        }
    }

    public final void b(Map map, boolean z3) {
        if (map.isEmpty()) {
            j.d("Empty paramMap.");
            return;
        }
        a(map);
        String a6 = this.f13550f.a(map);
        F.m(a6);
        boolean parseBoolean = Boolean.parseBoolean((String) map.get("scar"));
        if (!this.f13549e) {
            return;
        }
        if (z3 && !this.f13551g) {
            return;
        }
        if (!parseBoolean || this.f13552h) {
            this.f13547c.execute(new C0994cl(this, a6, 0));
        }
    }
}

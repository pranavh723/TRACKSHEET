package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.E1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* renamed from: com.google.android.gms.internal.ads.lp  reason: case insensitive filesystem */
public final class C1392lp implements C1655rp {

    /* renamed from: k  reason: collision with root package name */
    public static final Vo f15113k = new Vo(1, new JSONArray().toString(), new Bundle());

    /* renamed from: a  reason: collision with root package name */
    public final C0710Cd f15114a;

    /* renamed from: b  reason: collision with root package name */
    public final ScheduledExecutorService f15115b;

    /* renamed from: c  reason: collision with root package name */
    public final Xn f15116c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f15117d;

    /* renamed from: e  reason: collision with root package name */
    public final Dq f15118e;

    /* renamed from: f  reason: collision with root package name */
    public final Vn f15119f;

    /* renamed from: g  reason: collision with root package name */
    public final Kk f15120g;

    /* renamed from: h  reason: collision with root package name */
    public final C1695sl f15121h;

    /* renamed from: i  reason: collision with root package name */
    public final int f15122i;
    public final String j;

    public C1392lp(C0710Cd cd, ScheduledExecutorService scheduledExecutorService, String str, Xn xn, Context context, Dq dq, Vn vn, Kk kk, C1695sl slVar, int i6) {
        this.f15114a = cd;
        this.f15115b = scheduledExecutorService;
        this.j = str;
        this.f15116c = xn;
        this.f15117d = context;
        this.f15118e = dq;
        this.f15119f = vn;
        this.f15120g = kk;
        this.f15121h = slVar;
        this.f15122i = i6;
    }

    public final int a() {
        return 32;
    }

    public final C1443mw b(String str, List list, Bundle bundle, boolean z3, boolean z6) {
        String str2 = str;
        C1348kp kpVar = new C1348kp(this, str2, list, bundle, z3, z6);
        C0710Cd cd = this.f15114a;
        C1443mw r6 = C1443mw.r(C7.z0(kpVar, cd));
        D7 d7 = H7.f9831B1;
        r rVar = r.f3035d;
        if (!((Boolean) rVar.f3038c.a(d7)).booleanValue()) {
            r6 = (C1443mw) C7.F0(r6, ((Long) rVar.f3038c.a(H7.f10121u1)).longValue(), TimeUnit.MILLISECONDS, this.f15115b);
        }
        return C7.a0(r6, Throwable.class, new C1632r9(str2, 3), cd);
    }

    public final void c(ArrayList arrayList, Map map) {
        Bundle bundle;
        for (Map.Entry value : map.entrySet()) {
            C0953bo boVar = (C0953bo) value.getValue();
            String str = boVar.f13557a;
            Bundle bundle2 = this.f15118e.f9374d.f2934D;
            if (bundle2 != null) {
                bundle = bundle2.getBundle(str);
            } else {
                bundle = null;
            }
            Bundle bundle3 = bundle;
            arrayList.add(b(str, Collections.singletonList(boVar.f13561e), bundle3, boVar.f13558b, boVar.f13559c));
        }
    }

    public final c e() {
        int i6 = this.f15122i;
        Vo vo = f15113k;
        if (i6 == 2) {
            return C7.t0(vo);
        }
        Dq dq = this.f15118e;
        if (dq.f9387r) {
            if (!Arrays.asList(((String) r.f3035d.f3038c.a(H7.f9871H1)).split(",")).contains(E1.S(E1.U(dq.f9374d)))) {
                return C7.t0(vo);
            }
        }
        return C7.z0(new Sn(26, this), this.f15114a);
    }
}

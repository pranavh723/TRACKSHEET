package com.google.android.gms.internal.ads;

import L1.m;
import M1.r;
import M4.n0;
import N2.c;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.tp  reason: case insensitive filesystem */
public final class C1743tp {

    /* renamed from: a  reason: collision with root package name */
    public final Context f16790a;

    /* renamed from: b  reason: collision with root package name */
    public final Set f16791b;

    /* renamed from: c  reason: collision with root package name */
    public final C1838vw f16792c;

    /* renamed from: d  reason: collision with root package name */
    public final C1745tr f16793d;

    /* renamed from: e  reason: collision with root package name */
    public final Yk f16794e;

    /* renamed from: f  reason: collision with root package name */
    public long f16795f = 0;

    /* renamed from: g  reason: collision with root package name */
    public int f16796g = 0;

    public C1743tp(Context context, C1838vw vwVar, Set set, C1745tr trVar, Yk yk) {
        this.f16790a = context;
        this.f16792c = vwVar;
        this.f16791b = set;
        this.f16793d = trVar;
        this.f16794e = yk;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv, N2.c] */
    public final C1267iw a(Object obj, Bundle bundle, boolean z3) {
        Bundle bundle2 = bundle;
        C1570pr e4 = J7.e(this.f16790a, 8);
        e4.d();
        Set<C1655rp> set = this.f16791b;
        ArrayList arrayList = new ArrayList(set.size());
        List arrayList2 = new ArrayList();
        D7 d7 = H7.ub;
        r rVar = r.f3035d;
        boolean isEmpty = ((String) rVar.f3038c.a(d7)).isEmpty();
        F7 f7 = rVar.f3038c;
        if (!isEmpty) {
            arrayList2 = Arrays.asList(((String) f7.a(d7)).split(","));
        }
        List list = arrayList2;
        m mVar = m.f2706B;
        mVar.j.getClass();
        this.f16795f = SystemClock.elapsedRealtime();
        Bundle bundle3 = new Bundle();
        if (((Boolean) f7.a(H7.f10026f2)).booleanValue() && bundle2 != null) {
            mVar.j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (obj instanceof C1384lh) {
                bundle.putLong("client-signals-start", currentTimeMillis);
            } else {
                bundle.putLong("gms-signals-start", currentTimeMillis);
            }
        }
        for (C1655rp rpVar : set) {
            if (!list.contains(String.valueOf(rpVar.a()))) {
                m.f2706B.j.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                c e6 = rpVar.e();
                e6.a(new n0(this, elapsedRealtime, rpVar, bundle3), C0724Ed.f9487g);
                arrayList.add(e6);
            }
        }
        Mu p6 = Mu.p(arrayList);
        C1699sp spVar = new C1699sp(arrayList, obj, z3, bundle2, bundle3);
        ? zv = new Zv(p6, true, false);
        zv.f14613G = new C1225hw(zv, spVar, this.f16792c);
        zv.w();
        if (C1789ur.a()) {
            C7.p0(zv, this.f16793d, e4, false);
        }
        return zv;
    }
}

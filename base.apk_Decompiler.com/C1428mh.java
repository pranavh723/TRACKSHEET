package com.google.android.gms.internal.ads;

import M1.r;
import N2.c;
import P1.H;
import Q1.a;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.mh  reason: case insensitive filesystem */
public final class C1428mh {

    /* renamed from: a  reason: collision with root package name */
    public final C1438mr f15229a;

    /* renamed from: b  reason: collision with root package name */
    public final a f15230b;

    /* renamed from: c  reason: collision with root package name */
    public final ApplicationInfo f15231c;

    /* renamed from: d  reason: collision with root package name */
    public final String f15232d;

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f15233e;

    /* renamed from: f  reason: collision with root package name */
    public final PackageInfo f15234f;

    /* renamed from: g  reason: collision with root package name */
    public final C1329kD f15235g;

    /* renamed from: h  reason: collision with root package name */
    public final String f15236h;

    /* renamed from: i  reason: collision with root package name */
    public final C1743tp f15237i;
    public final H j;

    /* renamed from: k  reason: collision with root package name */
    public final Dq f15238k;

    /* renamed from: l  reason: collision with root package name */
    public final int f15239l;

    /* renamed from: m  reason: collision with root package name */
    public final C1297ji f15240m;

    public C1428mh(C1438mr mrVar, a aVar, ApplicationInfo applicationInfo, String str, ArrayList arrayList, PackageInfo packageInfo, C1329kD kDVar, H h6, String str2, C1743tp tpVar, Dq dq, C1297ji jiVar, int i6) {
        this.f15229a = mrVar;
        this.f15230b = aVar;
        this.f15231c = applicationInfo;
        this.f15232d = str;
        this.f15233e = arrayList;
        this.f15234f = packageInfo;
        this.f15235g = kDVar;
        this.f15236h = str2;
        this.f15237i = tpVar;
        this.j = h6;
        this.f15238k = dq;
        this.f15240m = jiVar;
        this.f15239l = i6;
    }

    public final C1306jr a(Bundle bundle) {
        boolean z3;
        this.f15240m.a();
        C1350kr krVar = C1350kr.SIGNALS;
        C1384lh lhVar = new C1384lh(new Bundle(), new Bundle());
        if (this.f15239l == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        C1267iw a6 = this.f15237i.a(lhVar, bundle, z3);
        return new C1498o6(this.f15229a, krVar, (String) null, C1438mr.f15306d, Collections.EMPTY_LIST, a6).a();
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv, N2.c] */
    /* JADX WARNING: type inference failed for: r10v1, types: [com.google.android.gms.internal.ads.iw, com.google.android.gms.internal.ads.Zv, N2.c] */
    public final C1306jr b() {
        Bundle bundle = new Bundle();
        if (((Boolean) r.f3035d.f3038c.a(H7.f10026f2)).booleanValue()) {
            Bundle bundle2 = this.f15238k.f9388s;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean("ls", false);
        }
        c a6 = a(bundle);
        C1350kr krVar = C1350kr.REQUEST_PARCEL;
        c[] cVarArr = {a6, (c) this.f15235g.e()};
        C1438mr mrVar = this.f15229a;
        mrVar.getClass();
        List asList = Arrays.asList(cVarArr);
        C1340kh khVar = new C1340kh(this, a6, bundle, 0);
        Ku ku = Mu.f10874s;
        asList.getClass();
        Mu p6 = Mu.p(asList);
        A7 a7 = new A7(6);
        C0710Cd cd = C0724Ed.f9487g;
        ? zv = new Zv(p6, true, false);
        zv.f14613G = new C1225hw(zv, a7, cd);
        zv.w();
        ? zv2 = new Zv(p6, true, false);
        zv2.f14613G = new C1225hw(zv2, khVar, mrVar.f15307a);
        zv2.w();
        return new C1498o6(mrVar, krVar, (String) null, zv, asList, zv2).a();
    }
}

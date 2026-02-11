package com.google.android.gms.internal.ads;

import C3.c;
import I1.a;
import I1.d;
import M1.N;
import M1.Q;
import M1.U;
import M1.X0;
import M1.Y0;
import M1.b1;
import M1.e1;
import M1.h1;
import M1.r;
import P1.K;
import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public final class Dq {

    /* renamed from: a  reason: collision with root package name */
    public final Y0 f9371a;

    /* renamed from: b  reason: collision with root package name */
    public final W9 f9372b;

    /* renamed from: c  reason: collision with root package name */
    public final C1217ho f9373c;

    /* renamed from: d  reason: collision with root package name */
    public final b1 f9374d;

    /* renamed from: e  reason: collision with root package name */
    public final e1 f9375e;

    /* renamed from: f  reason: collision with root package name */
    public final String f9376f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f9377g;

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f9378h;

    /* renamed from: i  reason: collision with root package name */
    public final D8 f9379i;
    public final h1 j;

    /* renamed from: k  reason: collision with root package name */
    public final int f9380k;

    /* renamed from: l  reason: collision with root package name */
    public final a f9381l;

    /* renamed from: m  reason: collision with root package name */
    public final d f9382m;

    /* renamed from: n  reason: collision with root package name */
    public final Q f9383n;

    /* renamed from: o  reason: collision with root package name */
    public final c f9384o;

    /* renamed from: p  reason: collision with root package name */
    public final boolean f9385p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f9386q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f9387r;

    /* renamed from: s  reason: collision with root package name */
    public final Bundle f9388s;

    /* renamed from: t  reason: collision with root package name */
    public final U f9389t;

    public Dq(Bq bq) {
        Bq bq2 = bq;
        this.f9375e = bq2.f9015b;
        this.f9376f = bq2.f9016c;
        this.f9389t = bq2.f9033u;
        b1 b1Var = bq2.f9014a;
        int i6 = b1Var.f2946r;
        boolean z3 = true;
        if (!b1Var.f2953y && !bq2.f9018e) {
            z3 = false;
        }
        boolean z6 = z3;
        int t4 = K.t(b1Var.f2942N);
        b1 b1Var2 = bq2.f9014a;
        String str = b1Var2.f2943O;
        long j5 = b1Var2.f2945Q;
        long j6 = b1Var.f2947s;
        long j7 = j5;
        Bundle bundle = b1Var.f2948t;
        int i7 = b1Var.f2949u;
        long j8 = j6;
        List list = b1Var.f2950v;
        long j9 = j8;
        boolean z7 = b1Var.f2951w;
        int i8 = b1Var.f2952x;
        long j10 = j9;
        String str2 = b1Var.f2954z;
        long j11 = j10;
        X0 x02 = b1Var.f2931A;
        long j12 = j11;
        Location location = b1Var.f2932B;
        String str3 = b1Var.f2933C;
        Bundle bundle2 = b1Var.f2934D;
        Bundle bundle3 = b1Var.E;
        List list2 = b1Var.f2935F;
        String str4 = b1Var.f2936G;
        String str5 = b1Var.f2937H;
        boolean z8 = b1Var.I;
        N n6 = b1Var.f2938J;
        int i9 = b1Var.f2939K;
        String str6 = b1Var.f2940L;
        List list3 = b1Var.f2941M;
        int i10 = b1Var2.f2944P;
        long j13 = j12;
        String str7 = str3;
        Bundle bundle4 = bundle2;
        List list4 = list2;
        String str8 = str4;
        boolean z9 = z8;
        N n7 = n6;
        this.f9374d = new b1(i6, j13, bundle, i7, list, z7, i8, z6, str2, x02, location, str7, bundle4, bundle3, list4, str8, str5, z9, n7, i9, str6, list3, t4, str, i10, j7);
        Y0 y02 = bq2.f9017d;
        D8 d8 = null;
        if (y02 == null) {
            D8 d82 = bq2.f9021h;
            if (d82 != null) {
                y02 = d82.f9308w;
            } else {
                y02 = null;
            }
        }
        this.f9371a = y02;
        ArrayList arrayList = bq2.f9019f;
        this.f9377g = arrayList;
        this.f9378h = bq2.f9020g;
        if (arrayList != null && (d8 = bq2.f9021h) == null) {
            d8 = new D8(new I1.c(new I1.c()));
        }
        this.f9379i = d8;
        this.j = bq2.f9022i;
        this.f9380k = bq2.f9025m;
        this.f9381l = bq2.j;
        this.f9382m = bq2.f9023k;
        this.f9383n = bq2.f9024l;
        this.f9372b = bq2.f9026n;
        this.f9384o = new c(bq2.f9027o);
        this.f9385p = bq2.f9028p;
        this.f9386q = bq2.f9029q;
        this.f9373c = bq2.f9030r;
        this.f9387r = bq2.f9031s;
        this.f9388s = bq2.f9032t;
    }

    public final boolean a() {
        D7 d7 = H7.f10054j3;
        return this.f9376f.matches((String) r.f3035d.f3038c.a(d7));
    }
}

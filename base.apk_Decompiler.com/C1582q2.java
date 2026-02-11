package com.google.android.gms.internal.ads;

import android.text.Layout;

/* renamed from: com.google.android.gms.internal.ads.q2  reason: case insensitive filesystem */
public final class C1582q2 {

    /* renamed from: a  reason: collision with root package name */
    public String f16026a;

    /* renamed from: b  reason: collision with root package name */
    public int f16027b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f16028c;

    /* renamed from: d  reason: collision with root package name */
    public int f16029d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f16030e;

    /* renamed from: f  reason: collision with root package name */
    public int f16031f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f16032g = -1;

    /* renamed from: h  reason: collision with root package name */
    public int f16033h = -1;

    /* renamed from: i  reason: collision with root package name */
    public int f16034i = -1;
    public int j = -1;

    /* renamed from: k  reason: collision with root package name */
    public float f16035k;

    /* renamed from: l  reason: collision with root package name */
    public String f16036l;

    /* renamed from: m  reason: collision with root package name */
    public int f16037m = -1;

    /* renamed from: n  reason: collision with root package name */
    public int f16038n = -1;

    /* renamed from: o  reason: collision with root package name */
    public Layout.Alignment f16039o;

    /* renamed from: p  reason: collision with root package name */
    public Layout.Alignment f16040p;

    /* renamed from: q  reason: collision with root package name */
    public int f16041q = -1;

    /* renamed from: r  reason: collision with root package name */
    public C1362l2 f16042r;

    /* renamed from: s  reason: collision with root package name */
    public float f16043s = Float.MAX_VALUE;

    /* renamed from: t  reason: collision with root package name */
    public String f16044t;

    /* renamed from: u  reason: collision with root package name */
    public String f16045u;

    public final String a() {
        return this.f16045u;
    }

    public final String b() {
        return this.f16036l;
    }

    public final String c() {
        return this.f16044t;
    }

    public final void d(C1582q2 q2Var) {
        int i6;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (q2Var != null) {
            if (!this.f16028c && q2Var.f16028c) {
                this.f16027b = q2Var.f16027b;
                this.f16028c = true;
            }
            if (this.f16033h == -1) {
                this.f16033h = q2Var.f16033h;
            }
            if (this.f16034i == -1) {
                this.f16034i = q2Var.f16034i;
            }
            if (this.f16026a == null && (str = q2Var.f16026a) != null) {
                this.f16026a = str;
            }
            if (this.f16031f == -1) {
                this.f16031f = q2Var.f16031f;
            }
            if (this.f16032g == -1) {
                this.f16032g = q2Var.f16032g;
            }
            if (this.f16038n == -1) {
                this.f16038n = q2Var.f16038n;
            }
            if (this.f16039o == null && (alignment2 = q2Var.f16039o) != null) {
                this.f16039o = alignment2;
            }
            if (this.f16040p == null && (alignment = q2Var.f16040p) != null) {
                this.f16040p = alignment;
            }
            if (this.f16041q == -1) {
                this.f16041q = q2Var.f16041q;
            }
            if (this.j == -1) {
                this.j = q2Var.j;
                this.f16035k = q2Var.f16035k;
            }
            if (this.f16042r == null) {
                this.f16042r = q2Var.f16042r;
            }
            if (this.f16043s == Float.MAX_VALUE) {
                this.f16043s = q2Var.f16043s;
            }
            if (this.f16044t == null) {
                this.f16044t = q2Var.f16044t;
            }
            if (this.f16045u == null) {
                this.f16045u = q2Var.f16045u;
            }
            if (!this.f16030e && q2Var.f16030e) {
                this.f16029d = q2Var.f16029d;
                this.f16030e = true;
            }
            if (this.f16037m == -1 && (i6 = q2Var.f16037m) != -1) {
                this.f16037m = i6;
            }
        }
    }
}

package com.google.android.gms.internal.ads;

import C3.c;
import I1.a;
import I1.d;
import M1.Q;
import M1.U;
import M1.Y0;
import M1.b1;
import M1.e1;
import M1.h1;
import android.os.Bundle;
import i2.y;
import java.util.ArrayList;

public final class Bq {

    /* renamed from: a  reason: collision with root package name */
    public b1 f9014a;

    /* renamed from: b  reason: collision with root package name */
    public e1 f9015b;

    /* renamed from: c  reason: collision with root package name */
    public String f9016c;

    /* renamed from: d  reason: collision with root package name */
    public Y0 f9017d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9018e;

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f9019f;

    /* renamed from: g  reason: collision with root package name */
    public ArrayList f9020g;

    /* renamed from: h  reason: collision with root package name */
    public D8 f9021h;

    /* renamed from: i  reason: collision with root package name */
    public h1 f9022i;
    public a j;

    /* renamed from: k  reason: collision with root package name */
    public d f9023k;

    /* renamed from: l  reason: collision with root package name */
    public Q f9024l;

    /* renamed from: m  reason: collision with root package name */
    public int f9025m = 1;

    /* renamed from: n  reason: collision with root package name */
    public W9 f9026n;

    /* renamed from: o  reason: collision with root package name */
    public final c f9027o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f9028p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f9029q;

    /* renamed from: r  reason: collision with root package name */
    public C1217ho f9030r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f9031s;

    /* renamed from: t  reason: collision with root package name */
    public Bundle f9032t;

    /* renamed from: u  reason: collision with root package name */
    public U f9033u;

    public Bq() {
        c cVar = new c(6);
        cVar.f1671s = 2;
        this.f9027o = cVar;
        this.f9028p = false;
        this.f9029q = false;
        this.f9031s = false;
    }

    public final Dq a() {
        y.i("ad unit must not be null", this.f9016c);
        y.i("ad size must not be null", this.f9015b);
        y.i("ad request must not be null", this.f9014a);
        return new Dq(this);
    }
}

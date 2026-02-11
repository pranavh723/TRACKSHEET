package com.google.android.gms.internal.ads;

import M1.C0169v0;
import M1.C0173x0;
import M1.K0;
import N2.c;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import java.util.Collections;
import java.util.List;
import p2.C2573a;
import p2.C2574b;
import s.j;

/* renamed from: com.google.android.gms.internal.ads.pj  reason: case insensitive filesystem */
public final class C1562pj {

    /* renamed from: a  reason: collision with root package name */
    public int f15931a;

    /* renamed from: b  reason: collision with root package name */
    public C0169v0 f15932b;

    /* renamed from: c  reason: collision with root package name */
    public H8 f15933c;

    /* renamed from: d  reason: collision with root package name */
    public View f15934d;

    /* renamed from: e  reason: collision with root package name */
    public List f15935e;

    /* renamed from: f  reason: collision with root package name */
    public List f15936f = Collections.EMPTY_LIST;

    /* renamed from: g  reason: collision with root package name */
    public K0 f15937g;

    /* renamed from: h  reason: collision with root package name */
    public Bundle f15938h;

    /* renamed from: i  reason: collision with root package name */
    public C0767Ke f15939i;
    public C0767Ke j;

    /* renamed from: k  reason: collision with root package name */
    public C0767Ke f15940k;

    /* renamed from: l  reason: collision with root package name */
    public Mm f15941l;

    /* renamed from: m  reason: collision with root package name */
    public c f15942m;

    /* renamed from: n  reason: collision with root package name */
    public C0731Fd f15943n;

    /* renamed from: o  reason: collision with root package name */
    public View f15944o;

    /* renamed from: p  reason: collision with root package name */
    public View f15945p;

    /* renamed from: q  reason: collision with root package name */
    public C2573a f15946q;

    /* renamed from: r  reason: collision with root package name */
    public double f15947r;

    /* renamed from: s  reason: collision with root package name */
    public L8 f15948s;

    /* renamed from: t  reason: collision with root package name */
    public L8 f15949t;

    /* renamed from: u  reason: collision with root package name */
    public String f15950u;

    /* renamed from: v  reason: collision with root package name */
    public final j f15951v = new j(0);

    /* renamed from: w  reason: collision with root package name */
    public final j f15952w = new j(0);

    /* renamed from: x  reason: collision with root package name */
    public float f15953x;

    /* renamed from: y  reason: collision with root package name */
    public String f15954y;

    public static C1562pj e(C1518oj ojVar, H8 h8, View view, String str, List list, String str2, Bundle bundle, String str3, View view2, C2573a aVar, String str4, String str5, double d6, L8 l8, String str6, float f6) {
        C1562pj pjVar = new C1562pj();
        pjVar.f15931a = 6;
        pjVar.f15932b = ojVar;
        pjVar.f15933c = h8;
        pjVar.f15934d = view;
        pjVar.d("headline", str);
        pjVar.f15935e = list;
        pjVar.d("body", str2);
        pjVar.f15938h = bundle;
        pjVar.d("call_to_action", str3);
        pjVar.f15944o = view2;
        pjVar.f15946q = aVar;
        pjVar.d("store", str4);
        pjVar.d("price", str5);
        pjVar.f15947r = d6;
        pjVar.f15948s = l8;
        pjVar.d("advertiser", str6);
        synchronized (pjVar) {
            try {
                pjVar.f15953x = f6;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return pjVar;
    }

    public static Object f(C2573a aVar) {
        if (aVar == null) {
            return null;
        }
        return C2574b.j2(aVar);
    }

    public static C1562pj n(C0826Ta ta) {
        C0826Ta ta2;
        C1518oj ojVar;
        try {
            C0173x0 i6 = ta.i();
            if (i6 == null) {
                ta2 = ta;
                ojVar = null;
            } else {
                ta2 = ta;
                ojVar = new C1518oj(i6, ta2);
            }
            return e(ojVar, ta2.k(), (View) f(ta2.m()), ta2.B(), ta2.z(), ta2.o(), ta2.d(), ta2.v(), (View) f(ta2.n()), ta2.a(), ta2.u(), ta2.t(), ta2.b(), ta2.l(), ta2.s(), ta2.c());
        } catch (RemoteException e4) {
            Q1.j.j("Failed to get native ad assets from unified ad mapper", e4);
            return null;
        }
    }

    public final synchronized String a() {
        return this.f15950u;
    }

    public final synchronized String b() {
        return c("headline");
    }

    public final synchronized String c(String str) {
        return (String) this.f15952w.get(str);
    }

    public final synchronized void d(String str, String str2) {
        if (str2 == null) {
            this.f15952w.remove(str);
        } else {
            this.f15952w.put(str, str2);
        }
    }

    public final synchronized int g() {
        return this.f15931a;
    }

    public final synchronized Bundle h() {
        try {
            if (this.f15938h == null) {
                this.f15938h = new Bundle();
            }
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
        return this.f15938h;
    }

    public final synchronized C0173x0 i() {
        return this.f15932b;
    }

    public final synchronized H8 j() {
        return this.f15933c;
    }

    public final L8 k() {
        List list = this.f15935e;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Object obj = this.f15935e.get(0);
        if (obj instanceof IBinder) {
            return B8.c4((IBinder) obj);
        }
        return null;
    }

    public final synchronized C0767Ke l() {
        return this.f15940k;
    }

    public final synchronized C0767Ke m() {
        return this.f15939i;
    }

    public final synchronized Mm o() {
        return this.f15941l;
    }

    public final synchronized String p() {
        return c("advertiser");
    }

    public final synchronized String q() {
        return c("body");
    }

    public final synchronized String r() {
        return c("call_to_action");
    }
}

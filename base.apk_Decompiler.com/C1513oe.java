package com.google.android.gms.internal.ads;

import B2.G0;
import L1.m;
import Q1.e;
import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.oe  reason: case insensitive filesystem */
public abstract class C1513oe {

    /* renamed from: r  reason: collision with root package name */
    public final Context f15558r;

    /* renamed from: s  reason: collision with root package name */
    public final String f15559s;

    /* renamed from: t  reason: collision with root package name */
    public final WeakReference f15560t;

    public C1513oe(C0767Ke ke) {
        Context context = ke.getContext();
        this.f15558r = context;
        this.f15559s = m.f2706B.f2710c.x(context, ke.m().f5011r);
        this.f15560t = new WeakReference(ke);
    }

    public static /* bridge */ /* synthetic */ void i(C1513oe oeVar, HashMap hashMap) {
        C0767Ke ke = (C0767Ke) oeVar.f15560t.get();
        if (ke != null) {
            ke.a("onPrecacheEvent", hashMap);
        }
    }

    public void h() {
    }

    public abstract void k();

    public final void l(String str, String str2, String str3, String str4) {
        e.f5021b.post(new G0((Object) this, str, str2, (Object) str3, (Object) str4, 4));
    }

    public void m(int i6) {
    }

    public void n(int i6) {
    }

    public void o(int i6) {
    }

    public void p(int i6) {
    }

    public abstract boolean q(String str);

    public boolean r(String str, String[] strArr) {
        return q(str);
    }

    public boolean s(String str, String[] strArr, C1251ie ieVar) {
        return q(str);
    }
}

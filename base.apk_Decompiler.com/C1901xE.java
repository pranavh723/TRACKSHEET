package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.xE  reason: case insensitive filesystem */
public final /* synthetic */ class C1901xE implements C1343kk, BF {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ WG f17494r;

    public /* synthetic */ C1901xE(C1813vE vEVar, WG wg, C1944yD yDVar) {
        this.f17494r = wg;
    }

    public int k(Object obj) {
        C1770uF uFVar = (C1770uF) obj;
        HashMap hashMap = CF.f9109a;
        uFVar.getClass();
        WG wg = this.f17494r;
        String str = wg.f12553m;
        String str2 = uFVar.f16910b;
        return (!(str2.equals(str) || str2.equals(CF.a(wg))) || !uFVar.i(wg, false)) ? 0 : 1;
    }

    public /* synthetic */ C1901xE(WG wg) {
        this.f17494r = wg;
    }

    /* renamed from: k  reason: collision with other method in class */
    public void m37k(Object obj) {
        ((C1857wE) obj).h(this.f17494r);
    }
}

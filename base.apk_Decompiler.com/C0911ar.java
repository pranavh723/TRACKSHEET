package com.google.android.gms.internal.ads;

import M1.r;
import android.content.Context;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.ar  reason: case insensitive filesystem */
public final class C0911ar {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f13317a = new HashMap();

    public final Zq a(Sq sq, Context context, Oq oq, Sn sn) {
        Tq tq;
        HashMap hashMap = this.f13317a;
        Zq zq = (Zq) hashMap.get(sq);
        if (zq != null) {
            return zq;
        }
        if (sq == Sq.f11900r) {
            D7 d7 = H7.b6;
            r rVar = r.f3035d;
            int intValue = ((Integer) rVar.f3038c.a(d7)).intValue();
            D7 d72 = H7.h6;
            F7 f7 = rVar.f3038c;
            int i6 = intValue;
            Context context2 = context;
            tq = new Tq(context2, sq, i6, ((Integer) f7.a(d72)).intValue(), ((Integer) f7.a(H7.j6)).intValue(), (String) f7.a(H7.l6), (String) f7.a(H7.d6), (String) f7.a(H7.f6));
        } else if (sq == Sq.f11901s) {
            D7 d73 = H7.c6;
            r rVar2 = r.f3035d;
            int intValue2 = ((Integer) rVar2.f3038c.a(d73)).intValue();
            D7 d74 = H7.i6;
            F7 f72 = rVar2.f3038c;
            int i7 = intValue2;
            Context context3 = context;
            tq = new Tq(context3, sq, i7, ((Integer) f72.a(d74)).intValue(), ((Integer) f72.a(H7.k6)).intValue(), (String) f72.a(H7.m6), (String) f72.a(H7.e6), (String) f72.a(H7.g6));
        } else if (sq == Sq.f11902t) {
            D7 d75 = H7.p6;
            r rVar3 = r.f3035d;
            int intValue3 = ((Integer) rVar3.f3038c.a(d75)).intValue();
            D7 d76 = H7.r6;
            F7 f73 = rVar3.f3038c;
            int i8 = intValue3;
            Context context4 = context;
            tq = new Tq(context4, sq, i8, ((Integer) f73.a(d76)).intValue(), ((Integer) f73.a(H7.s6)).intValue(), (String) f73.a(H7.n6), (String) f73.a(H7.o6), (String) f73.a(H7.q6));
        } else {
            tq = null;
        }
        Kq kq = new Kq(tq);
        Sn sn2 = sn;
        Zq zq2 = new Zq(kq, new PG(kq, oq, sn));
        hashMap.put(sq, zq2);
        return zq2;
    }
}

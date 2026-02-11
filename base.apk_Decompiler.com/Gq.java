package com.google.android.gms.internal.ads;

import K.h;
import L1.m;
import M1.C0159q;
import M1.r;
import N2.c;
import java.util.ArrayList;
import java.util.Iterator;

public final class Gq {

    /* renamed from: a  reason: collision with root package name */
    public final C1700sq f9793a;

    /* renamed from: b  reason: collision with root package name */
    public final C1788uq f9794b;

    /* renamed from: c  reason: collision with root package name */
    public final Qr f9795c;

    /* renamed from: d  reason: collision with root package name */
    public final Nr f9796d;

    /* renamed from: e  reason: collision with root package name */
    public final C1745tr f9797e;

    /* renamed from: f  reason: collision with root package name */
    public final C0852Wf f9798f;

    public Gq(Qr qr, Nr nr, C1700sq sqVar, C1788uq uqVar, C0852Wf wf, C1745tr trVar) {
        this.f9793a = sqVar;
        this.f9794b = uqVar;
        this.f9795c = qr;
        this.f9796d = nr;
        this.f9798f = wf;
        this.f9797e = trVar;
    }

    public final void a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            C1700sq sqVar = this.f9793a;
            if (!sqVar.f16612i0) {
                this.f9795c.b(str, sqVar.f16639x0, this.f9797e);
            } else {
                String str2 = this.f9794b.f17077b;
                Nr nr = this.f9796d;
                nr.getClass();
                m.f2706B.j.getClass();
                N3 n32 = new N3(2, System.currentTimeMillis(), str2, str);
                C2004zm zmVar = nr.f11161a;
                zmVar.getClass();
                zmVar.b(new Xi(25, (Object) zmVar, (Object) n32));
            }
        }
    }

    public final void b(int i6, ArrayList arrayList) {
        c cVar;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!((Boolean) r.f3035d.f3038c.a(H7.L9)).booleanValue() || !C0852Wf.b(str)) {
                cVar = C7.t0(str);
            } else {
                cVar = this.f9798f.a(str, C0159q.f3029f.f3034e);
            }
            h hVar = new h((Object) this, i6, 8);
            cVar.a(new C1575pw(0, cVar, hVar), C0724Ed.f9481a);
        }
    }
}

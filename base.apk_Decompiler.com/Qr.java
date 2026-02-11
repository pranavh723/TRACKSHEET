package com.google.android.gms.internal.ads;

import N2.c;
import Q1.i;
import Q1.l;
import Q1.m;
import android.content.Context;
import com.google.firebase.messaging.u;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import y0.C2940c;

public final class Qr {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11558a;

    /* renamed from: b  reason: collision with root package name */
    public final C1838vw f11559b;

    /* renamed from: c  reason: collision with root package name */
    public final C1882ww f11560c;

    /* renamed from: d  reason: collision with root package name */
    public final m f11561d;

    /* renamed from: e  reason: collision with root package name */
    public final Nr f11562e;

    /* renamed from: f  reason: collision with root package name */
    public final C1789ur f11563f;

    public Qr(Context context, C1838vw vwVar, C1882ww wwVar, m mVar, Nr nr, C1789ur urVar) {
        this.f11558a = context;
        this.f11559b = vwVar;
        this.f11560c = wwVar;
        this.f11561d = mVar;
        this.f11562e = nr;
        this.f11563f = urVar;
    }

    public final c a(String str, C2940c cVar) {
        C1882ww wwVar = this.f11560c;
        if (cVar != null) {
            try {
                return new u((Object) (i) cVar.f23118r, (Object) this.f11561d, (Object) wwVar, (Object) this.f11562e, 24).O(1, str, 0);
            } catch (NullPointerException | RejectedExecutionException unused) {
                return C7.t0(l.f5043s);
            }
        } else {
            return ((C0710Cd) wwVar).b(new E4(10, this, str));
        }
    }

    public final void b(String str, C2940c cVar, C1745tr trVar) {
        boolean a6 = C1789ur.a();
        C1838vw vwVar = this.f11559b;
        if (!a6 || !((Boolean) C1062e8.f13995d.p()).booleanValue()) {
            vwVar.execute(new C0845Vf(this, str, cVar, 1));
            return;
        }
        C1570pr e4 = J7.e(this.f11558a, 14);
        e4.d();
        c a7 = a(str, cVar);
        a7.a(new C1575pw(0, a7, new Kq((Object) this, (Object) e4, (Object) trVar, 25)), vwVar);
    }

    public final void c(List list, C2940c cVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b((String) it.next(), cVar, (C1745tr) null);
        }
    }
}

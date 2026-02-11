package com.google.android.gms.internal.ads;

import N2.c;
import Q1.j;
import com.google.firebase.messaging.u;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.ok  reason: case insensitive filesystem */
public final class C1519ok implements C1852w9 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ int f15701r = 1;

    /* renamed from: s  reason: collision with root package name */
    public final Object f15702s;

    /* renamed from: t  reason: collision with root package name */
    public final Object f15703t;

    /* renamed from: u  reason: collision with root package name */
    public final Object f15704u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ Object f15705v;

    public /* synthetic */ C1519ok(Ci ci, C0852Wf wf, Qr qr, C2004zm zmVar) {
        this.f15702s = ci;
        this.f15703t = wf;
        this.f15704u = qr;
        this.f15705v = zmVar;
    }

    public final void b(Object obj, Map map) {
        switch (this.f15701r) {
            case 0:
                Object obj2 = ((WeakReference) this.f15702s).get();
                if (obj2 == null) {
                    ((C1563pk) this.f15705v).d((String) this.f15703t, this);
                    return;
                } else {
                    ((C1852w9) this.f15704u).b(obj2, map);
                    return;
                }
            default:
                C0767Ke ke = (C0767Ke) obj;
                C1808v9.b(map, (Ci) this.f15702s);
                String str = (String) map.get("u");
                if (str == null) {
                    j.i("URL missing from click GMSG.");
                    return;
                }
                c a6 = C1808v9.a(ke, str);
                u uVar = new u((Object) ke, (Object) (C0852Wf) this.f15703t, (Object) (Qr) this.f15704u, (Object) (C2004zm) this.f15705v, 23);
                a6.a(new C1575pw(0, a6, uVar), C0724Ed.f9481a);
                return;
        }
    }

    public /* synthetic */ C1519ok(C1563pk pkVar, WeakReference weakReference, String str, C1852w9 w9Var) {
        this.f15705v = pkVar;
        this.f15702s = weakReference;
        this.f15703t = str;
        this.f15704u = w9Var;
    }
}

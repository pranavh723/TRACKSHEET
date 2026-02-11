package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.m  reason: case insensitive filesystem */
public final class C2078m extends C2053h {

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f18479t;

    /* renamed from: u  reason: collision with root package name */
    public final ArrayList f18480u;

    /* renamed from: v  reason: collision with root package name */
    public final D0 f18481v;

    public C2078m(C2078m mVar) {
        super(mVar.f18447r);
        ArrayList arrayList = new ArrayList(mVar.f18479t.size());
        this.f18479t = arrayList;
        arrayList.addAll(mVar.f18479t);
        ArrayList arrayList2 = new ArrayList(mVar.f18480u.size());
        this.f18480u = arrayList2;
        arrayList2.addAll(mVar.f18480u);
        this.f18481v = mVar.f18481v;
    }

    public final C2083n a(D0 d02, List list) {
        r rVar;
        D0 i6 = this.f18481v.i();
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f18479t;
            int size = arrayList.size();
            rVar = C2083n.f18489f;
            if (i7 >= size) {
                break;
            }
            if (i7 < list.size()) {
                i6.l((String) arrayList.get(i7), ((C2112t) d02.f18113s).c(d02, (C2083n) list.get(i7)));
            } else {
                i6.l((String) arrayList.get(i7), rVar);
            }
            i7++;
        }
        Iterator it = this.f18480u.iterator();
        while (it.hasNext()) {
            C2083n nVar = (C2083n) it.next();
            C2112t tVar = (C2112t) i6.f18113s;
            C2083n c2 = tVar.c(i6, nVar);
            if (c2 instanceof C2088o) {
                c2 = tVar.c(i6, nVar);
            }
            if (c2 instanceof C2043f) {
                return ((C2043f) c2).f18426r;
            }
        }
        return rVar;
    }

    public final C2083n t() {
        return new C2078m(this);
    }

    public C2078m(String str, ArrayList arrayList, List list, D0 d02) {
        super(str);
        this.f18479t = new ArrayList();
        this.f18481v = d02;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f18479t.add(((C2083n) it.next()).j());
            }
        }
        this.f18480u = new ArrayList(list);
    }
}

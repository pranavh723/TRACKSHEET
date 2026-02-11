package androidx.work.impl;

import X.g;
import Y4.j;
import Z0.C0481c;
import Z0.r;
import Z0.s;
import Z0.t;
import g1.C2297d;
import g1.C2299f;
import g1.m;
import g1.o;
import g1.w;
import g1.y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import n5.C2497d;
import n5.q;
import v0.C2741k;

public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: k  reason: collision with root package name */
    public final j f8393k = new j(new s(this, 0));

    /* renamed from: l  reason: collision with root package name */
    public final j f8394l = new j(new s(this, 1));

    /* renamed from: m  reason: collision with root package name */
    public final j f8395m = new j(new s(this, 2));

    /* renamed from: n  reason: collision with root package name */
    public final j f8396n = new j(new s(this, 3));

    /* renamed from: o  reason: collision with root package name */
    public final j f8397o = new j(new s(this, 4));

    /* renamed from: p  reason: collision with root package name */
    public final j f8398p = new j(new s(this, 5));

    /* renamed from: q  reason: collision with root package name */
    public final j f8399q = new j(new s(this, 6));

    public final List c(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0481c(13, 14, 10));
        arrayList.add(new r(0));
        arrayList.add(new C0481c(16, 17, 11));
        arrayList.add(new C0481c(17, 18, 12));
        arrayList.add(new C0481c(18, 19, 13));
        arrayList.add(new r(1));
        arrayList.add(new C0481c(20, 21, 14));
        arrayList.add(new C0481c(22, 23, 15));
        arrayList.add(new C0481c(23, 24, 16));
        return arrayList;
    }

    public final C2741k d() {
        return new C2741k(this, new LinkedHashMap(), new LinkedHashMap(), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    public final g e() {
        return new t(this);
    }

    public final Set i() {
        return new LinkedHashSet();
    }

    public final LinkedHashMap j() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2497d a6 = q.a(w.class);
        Z4.t tVar = Z4.t.f7150r;
        linkedHashMap.put(a6, tVar);
        linkedHashMap.put(q.a(C2297d.class), tVar);
        linkedHashMap.put(q.a(y.class), tVar);
        linkedHashMap.put(q.a(g1.j.class), tVar);
        linkedHashMap.put(q.a(m.class), tVar);
        linkedHashMap.put(q.a(o.class), tVar);
        linkedHashMap.put(q.a(C2299f.class), tVar);
        linkedHashMap.put(q.a(g1.g.class), tVar);
        return linkedHashMap;
    }

    public final C2297d r() {
        return (C2297d) this.f8394l.getValue();
    }

    public final C2299f s() {
        return (C2299f) this.f8399q.getValue();
    }

    public final g1.j t() {
        return (g1.j) this.f8396n.getValue();
    }

    public final m u() {
        return (m) this.f8397o.getValue();
    }

    public final o v() {
        return (o) this.f8398p.getValue();
    }

    public final w w() {
        return (w) this.f8393k.getValue();
    }

    public final y x() {
        return (y) this.f8395m.getValue();
    }
}

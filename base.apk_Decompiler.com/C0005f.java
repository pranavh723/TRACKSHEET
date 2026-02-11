package A5;

import B5.c;
import Y4.l;
import c5.C0686c;
import d5.a;
import n5.p;

/* renamed from: A5.f  reason: case insensitive filesystem */
public final class C0005f implements C0006g {

    /* renamed from: r  reason: collision with root package name */
    public final C0006g f378r;

    public C0005f(C0006g gVar) {
        this.f378r = gVar;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, n5.p] */
    public final Object collect(C0007h hVar, C0686c cVar) {
        ? obj = new Object();
        obj.f20840r = c.f1458b;
        Object collect = this.f378r.collect(new C0004e(this, (p) obj, hVar), cVar);
        if (collect == a.f19221r) {
            return collect;
        }
        return l.f6971a;
    }
}

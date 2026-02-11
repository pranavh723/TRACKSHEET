package c5;

import m5.p;
import o2.C2502a;

/* renamed from: c5.a  reason: case insensitive filesystem */
public abstract class C0684a implements C0689f {

    /* renamed from: r  reason: collision with root package name */
    public final C0690g f8565r;

    public C0684a(C0690g gVar) {
        this.f8565r = gVar;
    }

    public C0689f B(C0690g gVar) {
        return C2502a.f(this, gVar);
    }

    public C0691h P(C0690g gVar) {
        return C2502a.j(this, gVar);
    }

    public final C0690g getKey() {
        return this.f8565r;
    }

    public final Object p(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }

    public final C0691h r(C0691h hVar) {
        return C2502a.n(this, hVar);
    }
}

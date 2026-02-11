package c5;

import B5.t;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.Serializable;
import m5.p;
import n5.h;

/* renamed from: c5.b  reason: case insensitive filesystem */
public final class C0685b implements C0691h, Serializable {

    /* renamed from: r  reason: collision with root package name */
    public final C0691h f8566r;

    /* renamed from: s  reason: collision with root package name */
    public final C0689f f8567s;

    public C0685b(C0689f fVar, C0691h hVar) {
        h.e("left", hVar);
        h.e("element", fVar);
        this.f8566r = hVar;
        this.f8567s = fVar;
    }

    public final C0689f B(C0690g gVar) {
        h.e(Constants.KEY, gVar);
        C0685b bVar = this;
        while (true) {
            C0689f B6 = bVar.f8567s.B(gVar);
            if (B6 != null) {
                return B6;
            }
            C0691h hVar = bVar.f8566r;
            if (!(hVar instanceof C0685b)) {
                return hVar.B(gVar);
            }
            bVar = (C0685b) hVar;
        }
    }

    public final C0691h P(C0690g gVar) {
        h.e(Constants.KEY, gVar);
        C0689f fVar = this.f8567s;
        C0689f B6 = fVar.B(gVar);
        C0691h hVar = this.f8566r;
        if (B6 != null) {
            return hVar;
        }
        C0691h P6 = hVar.P(gVar);
        if (P6 == hVar) {
            return this;
        }
        if (P6 == C0692i.f8569r) {
            return fVar;
        }
        return new C0685b(fVar, P6);
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0685b) {
            C0685b bVar = (C0685b) obj;
            bVar.getClass();
            int i6 = 2;
            C0685b bVar2 = bVar;
            int i7 = 2;
            while (true) {
                C0691h hVar = bVar2.f8566r;
                if (hVar instanceof C0685b) {
                    bVar2 = (C0685b) hVar;
                } else {
                    bVar2 = null;
                }
                if (bVar2 == null) {
                    break;
                }
                i7++;
            }
            C0685b bVar3 = this;
            while (true) {
                C0691h hVar2 = bVar3.f8566r;
                if (hVar2 instanceof C0685b) {
                    bVar3 = (C0685b) hVar2;
                } else {
                    bVar3 = null;
                }
                if (bVar3 == null) {
                    break;
                }
                i6++;
            }
            if (i7 == i6) {
                C0685b bVar4 = this;
                while (true) {
                    C0689f fVar = bVar4.f8567s;
                    if (h.a(bVar.B(fVar.getKey()), fVar)) {
                        C0691h hVar3 = bVar4.f8566r;
                        if (!(hVar3 instanceof C0685b)) {
                            h.c("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element", hVar3);
                            C0689f fVar2 = (C0689f) hVar3;
                            z3 = h.a(bVar.B(fVar2.getKey()), fVar2);
                            break;
                        }
                        bVar4 = (C0685b) hVar3;
                    } else {
                        z3 = false;
                        break;
                    }
                }
                if (z3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8567s.hashCode() + this.f8566r.hashCode();
    }

    public final Object p(Object obj, p pVar) {
        return pVar.invoke(this.f8566r.p(obj, pVar), this.f8567s);
    }

    public final C0691h r(C0691h hVar) {
        h.e("context", hVar);
        if (hVar == C0692i.f8569r) {
            return this;
        }
        return (C0691h) hVar.p(this, new t(5));
    }

    public final String toString() {
        return "[" + ((String) p("", new t(4))) + ']';
    }
}

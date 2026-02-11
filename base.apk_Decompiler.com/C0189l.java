package M4;

import w4.C2801C;

/* renamed from: M4.l  reason: case insensitive filesystem */
public final class C0189l {

    /* renamed from: a  reason: collision with root package name */
    public final C0188k f3185a;

    /* renamed from: b  reason: collision with root package name */
    public final k0 f3186b;

    public C0189l(C0188k kVar, k0 k0Var) {
        this.f3185a = kVar;
        C2801C.i("status is null", k0Var);
        this.f3186b = k0Var;
    }

    public static C0189l a(C0188k kVar) {
        boolean z3;
        if (kVar != C0188k.f3166t) {
            z3 = true;
        } else {
            z3 = false;
        }
        C2801C.f("state is TRANSIENT_ERROR. Use forError() instead", z3);
        return new C0189l(kVar, k0.f3171e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0189l)) {
            return false;
        }
        C0189l lVar = (C0189l) obj;
        if (!this.f3185a.equals(lVar.f3185a) || !this.f3186b.equals(lVar.f3186b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3185a.hashCode() ^ this.f3186b.hashCode();
    }

    public final String toString() {
        k0 k0Var = this.f3186b;
        boolean e4 = k0Var.e();
        C0188k kVar = this.f3185a;
        if (e4) {
            return kVar.toString();
        }
        return kVar + "(" + k0Var + ")";
    }
}

package O4;

import B2.C0044k0;
import M4.I;
import M4.K;
import M4.k0;
import w4.C2801C;

/* renamed from: O4.i1  reason: case insensitive filesystem */
public final class C0279i1 extends K {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4145a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4146b;

    public C0279i1(I i6) {
        C2801C.i("result", i6);
        this.f4146b = i6;
    }

    public final I a(C0305r1 r1Var) {
        switch (this.f4145a) {
            case 0:
                return (I) this.f4146b;
            default:
                return I.a((k0) this.f4146b);
        }
    }

    public String toString() {
        switch (this.f4145a) {
            case 0:
                C0044k0 k0Var = new C0044k0(C0279i1.class.getSimpleName());
                k0Var.c("result", (I) this.f4146b);
                return k0Var.toString();
            default:
                return super.toString();
        }
    }

    public C0279i1(k0 k0Var) {
        this.f4146b = k0Var;
    }
}
